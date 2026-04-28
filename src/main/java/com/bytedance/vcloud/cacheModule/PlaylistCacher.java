package com.bytedance.vcloud.cacheModule;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderItem;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.bytedance.vcloud.cacheModule.info.PlaylistCacheInfo;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytedance.vcloud.cacheModule.utils.UriUtils;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PlaylistCacher {
    private static final String TAG;
    private static final int WHAT_CACHE_CMD_CANCEL = 10002;
    private static final int WHAT_CACHE_CMD_START = 10000;
    private static final int WHAT_CACHE_STATUS_RESULT = 11001;
    private Map<CacheOption, Boolean> mBoolOptions;
    private Handler mCacheHandler;
    private ICacheInfoListener mCacheInfoListener;
    private HandlerThread mCacherThread;
    private volatile boolean mCanceled;
    private List<String> mChildUrls;
    private String mCustomHeaderEncoded;
    private String mId;
    private Map<CacheOption, Integer> mIntOptions;
    private String mM3u8FileKey;
    private PlaylistLoaderItem mM3u8FileLoader;
    private PlaylistLoaderItem.PlayListType mM3u8FileType;
    private String mM3u8MdlProxyUrl;
    private String mM3u8RawKey;
    private PlaylistCacher mMasterChildUrlCacher;
    private boolean mNeedInfoCallback;
    private PlaylistCacher mParentCacher;
    private Handler mStatusListenerHandler;

    public enum CacheOption {
        PlaylistTimeOutMs_Int,
        TryNextEvenIfError_Bool
    }

    public interface ICacheInfoListener {
        void onCacheInfo(PlaylistCacheInfo playlistCacheInfo);
    }

    static {
        CacheModuleLoader.loadLibrary();
        TAG = "PlaylistCacher";
    }

    public PlaylistCacher(String str) {
        this(null, str);
    }

    private PlaylistCacheInfo buildBaseCacheInfo(int i7) {
        PlaylistCacheInfo playlistCacheInfo = new PlaylistCacheInfo();
        playlistCacheInfo.id = this.mId;
        playlistCacheInfo.errorCode = i7;
        playlistCacheInfo.errorMsg = Defines.getErrorMsg(i7);
        playlistCacheInfo.playlistType = convertType(this.mM3u8FileType);
        playlistCacheInfo.playlistExpireTimeS = this.mM3u8FileLoader.getExpireTime();
        playlistCacheInfo.playlistUrlInfo = new PlaylistCacheInfo.UrlInfo();
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        String strOption = playlistLoaderItem != null ? playlistLoaderItem.getStrOption(PlaylistLoaderItem.PlaylistOption.CdnUrlStr) : null;
        PlaylistCacheInfo.UrlInfo urlInfo = playlistCacheInfo.playlistUrlInfo;
        urlInfo.cdnUrl = strOption;
        urlInfo.fileKey = this.mM3u8FileKey;
        urlInfo.rawKey = this.mM3u8RawKey;
        return playlistCacheInfo;
    }

    private PlaylistCacheInfo.UrlInfo[] buildChildUrlInfos(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        PlaylistCacheInfo.UrlInfo[] urlInfoArr = new PlaylistCacheInfo.UrlInfo[list.size()];
        int i7 = 0;
        for (String str : list) {
            PlaylistCacheInfo.UrlInfo urlInfo = new PlaylistCacheInfo.UrlInfo();
            urlInfo.cdnUrl = str;
            Map<String, String> uRLParam = UriUtils.parseURLParam(str);
            if (uRLParam.containsKey("k")) {
                urlInfo.fileKey = uRLParam.get("k");
            }
            if (uRLParam.containsKey("rk")) {
                urlInfo.rawKey = uRLParam.get("rk");
            } else {
                urlInfo.rawKey = urlInfo.fileKey;
            }
            if (uRLParam.containsKey("u0")) {
                String str2 = uRLParam.get("u0");
                urlInfo.cdnUrl = TextUtils.isEmpty(str2) ? null : URLDecoder.decode(str2);
            }
            urlInfoArr[i7] = urlInfo;
            i7++;
        }
        return urlInfoArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void cacheM3u8File(String str) {
        String str2 = TAG;
        CmLog.d(str2, "<" + this + "> preloadM3u8File : " + str);
        if (TextUtils.isEmpty(str)) {
            CmLog.e(str2, "<" + this + "> main url is empty. ");
            callbackCacheInfo(buildBaseCacheInfo(-4000));
            return;
        }
        this.mM3u8FileLoader = new PlaylistLoaderItem(str);
        Map<CacheOption, Integer> map = this.mIntOptions;
        CacheOption cacheOption = CacheOption.PlaylistTimeOutMs_Int;
        if (map.containsKey(cacheOption)) {
            this.mM3u8FileLoader.setIntOption(PlaylistLoaderItem.IntOption_TimeoutMs, this.mIntOptions.get(cacheOption).intValue());
        }
        int iPreload = this.mM3u8FileLoader.preload();
        if (iPreload < 0 && !this.mCanceled) {
            CmLog.e(str2, "<" + this + ">open main m3u8 url fail : " + iPreload);
            callbackCacheInfo(buildBaseCacheInfo(Defines.getErrorCode(iPreload)));
            return;
        }
        CmLog.v(str2, "<" + this + ">cache main m3u8 url end ");
        CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo = new CacheFileManager.HlsCacheNodeInfo();
        hlsCacheNodeInfo.version = 3;
        hlsCacheNodeInfo.fileKey = this.mM3u8FileKey;
        hlsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Cached.ordinal();
        hlsCacheNodeInfo.expireTime = this.mM3u8FileLoader.getExpireTime();
        this.mM3u8FileLoader.writeHlsNodeInfo(hlsCacheNodeInfo);
        PlaylistLoaderItem.PlayListType type = this.mM3u8FileLoader.getType();
        this.mM3u8FileType = type;
        if (type == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
            CmLog.i(str2, "<" + this + "> main url is Master ");
            this.mChildUrls = selectMasterPreloadUrls(this.mM3u8FileLoader.getMasterPlaylist());
            PlaylistCacheInfo playlistCacheInfoBuildBaseCacheInfo = buildBaseCacheInfo(0);
            playlistCacheInfoBuildBaseCacheInfo.childUrlInfos = buildChildUrlInfos(this.mChildUrls);
            callbackCacheInfo(playlistCacheInfoBuildBaseCacheInfo);
            preLoadNextUrl();
        } else {
            PlaylistCacheInfo playlistCacheInfoBuildBaseCacheInfo2 = buildBaseCacheInfo(0);
            playlistCacheInfoBuildBaseCacheInfo2.childUrlInfos = buildChildUrlInfos(this.mM3u8FileLoader.getSubUrls(this.mCustomHeaderEncoded));
            callbackCacheInfo(playlistCacheInfoBuildBaseCacheInfo2);
        }
    }

    private void callInfoListener(PlaylistCacheInfo playlistCacheInfo) {
        this.mCacheInfoListener.onCacheInfo(playlistCacheInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void callbackCacheInfo(PlaylistCacheInfo playlistCacheInfo) {
        try {
            Handler handler = this.mStatusListenerHandler;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11001);
                messageObtainMessage.obj = playlistCacheInfo;
                this.mStatusListenerHandler.sendMessage(messageObtainMessage);
            } else {
                callInfoListener(playlistCacheInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void cancelCache() {
        try {
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.cancel();
            }
            PlaylistCacher playlistCacher = this.mMasterChildUrlCacher;
            if (playlistCacher != null) {
                playlistCacher.cancel();
            }
            callbackCacheInfo(buildBaseCacheInfo(-1004));
        } catch (Throwable th) {
            throw th;
        }
    }

    private PlaylistCacheInfo.PlaylistType convertType(PlaylistLoaderItem.PlayListType playListType) {
        return playListType == PlaylistLoaderItem.PlayListType.MasterPlaylist ? PlaylistCacheInfo.PlaylistType.Master : playListType == PlaylistLoaderItem.PlayListType.Unknown ? PlaylistCacheInfo.PlaylistType.Unknown : PlaylistCacheInfo.PlaylistType.Media;
    }

    private void initPreloadCmdHandler() {
        HandlerThread handlerThread = new HandlerThread("playlistCacher");
        this.mCacherThread = handlerThread;
        handlerThread.start();
        this.mCacheHandler = new Handler(this.mCacherThread.getLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistCacher.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i7 = message.what;
                if (i7 == 10000) {
                    PlaylistCacher playlistCacher = PlaylistCacher.this;
                    playlistCacher.cacheM3u8File(playlistCacher.mM3u8MdlProxyUrl);
                } else if (i7 == 10002) {
                    PlaylistCacher.this.cancelCache();
                }
                super.handleMessage(message);
            }
        };
    }

    private void initStatusListenerHandler() {
        this.mStatusListenerHandler = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistCacher.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                CmLog.d(PlaylistCacher.TAG, "msg.what = " + message.what);
                if (PlaylistCacher.this.mCacheInfoListener != null && message.what == 11001) {
                    PlaylistCacher.this.mCacheInfoListener.onCacheInfo((PlaylistCacheInfo) message.obj);
                }
                super.handleMessage(message);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void preLoadNextUrl() {
        String str = TAG;
        CmLog.d(str, "<" + this + ">preLoadNextUrl...");
        if (this.mCanceled) {
            return;
        }
        if (this.mParentCacher != null) {
            return;
        }
        if (this.mChildUrls.isEmpty()) {
            return;
        }
        String strRemove = this.mChildUrls.remove(0);
        if (TextUtils.isEmpty(strRemove)) {
            callbackCacheInfo(buildBaseCacheInfo(-4000));
            return;
        }
        CmLog.d(str, "<" + this + "> preLoadNextUrl = " + strRemove);
        Map<String, String> uRLParam = UriUtils.parseURLParam(strRemove);
        String str2 = uRLParam.containsKey("k") ? uRLParam.get("k") : null;
        if (this.mM3u8FileLoader != null) {
            CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo = new CacheFileManager.TsCacheNodeInfo();
            tsCacheNodeInfo.version = 2;
            tsCacheNodeInfo.fileKey = str2;
            if (this.mM3u8FileType == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
                tsCacheNodeInfo.keyType = 1;
            } else {
                tsCacheNodeInfo.keyType = 2;
            }
            this.mM3u8FileLoader.writeTsNodeInfo(tsCacheNodeInfo);
        }
        if (this.mM3u8FileType == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
            PlaylistCacher playlistCacher = this.mMasterChildUrlCacher;
            if (playlistCacher != null) {
                playlistCacher.release();
            }
            PlaylistCacher playlistCacher2 = new PlaylistCacher(this.mId, strRemove, this);
            this.mMasterChildUrlCacher = playlistCacher2;
            playlistCacher2.setCacheInfoListener(new ICacheInfoListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistCacher.3
                @Override // com.bytedance.vcloud.cacheModule.PlaylistCacher.ICacheInfoListener
                public void onCacheInfo(PlaylistCacheInfo playlistCacheInfo) {
                    CmLog.d(PlaylistCacher.TAG, "<" + this + ">sub m3u8  fileKey:" + playlistCacheInfo.playlistUrlInfo.fileKey + " cache code " + playlistCacheInfo.errorCode);
                    PlaylistCacher.this.callbackCacheInfo(playlistCacheInfo);
                    Map map = PlaylistCacher.this.mBoolOptions;
                    CacheOption cacheOption = CacheOption.TryNextEvenIfError_Bool;
                    boolean zBooleanValue = map.containsKey(cacheOption) ? ((Boolean) PlaylistCacher.this.mBoolOptions.get(cacheOption)).booleanValue() : false;
                    if (playlistCacheInfo.errorCode == 0 || (zBooleanValue && !PlaylistCacher.this.mCanceled)) {
                        PlaylistCacher.this.preLoadNextUrl();
                    }
                }
            });
            CmLog.i(str, "<" + this + ">start sub m3u8  filekey = " + str2 + " , proxyUrl = " + strRemove);
            this.mMasterChildUrlCacher.start();
        }
    }

    private List<String> selectMasterPreloadUrls(MasterPlaylist masterPlaylist) {
        LinkedList linkedList = new LinkedList();
        if (masterPlaylist == null) {
            return linkedList;
        }
        MasterPlaylist.VariantStream[] variantStreamArr = masterPlaylist.mVariantStreams;
        if (variantStreamArr != null) {
            for (MasterPlaylist.VariantStream variantStream : variantStreamArr) {
                linkedList.add(variantStream.mUri);
            }
        }
        MasterPlaylist.Rendition[] renditionArr = masterPlaylist.mRenditions;
        if (renditionArr != null) {
            for (MasterPlaylist.Rendition rendition : renditionArr) {
                linkedList.add(rendition.mUri);
            }
        }
        MasterPlaylist.IFrameStream[] iFrameStreamArr = masterPlaylist.mIFrameStreams;
        if (iFrameStreamArr != null) {
            for (MasterPlaylist.IFrameStream iFrameStream : iFrameStreamArr) {
                linkedList.add(iFrameStream.mUri);
            }
        }
        MasterPlaylist.SessionData[] sessionDataArr = masterPlaylist.mSessionDatas;
        if (sessionDataArr != null) {
            for (MasterPlaylist.SessionData sessionData : sessionDataArr) {
                linkedList.add(sessionData.mUri);
            }
        }
        MasterPlaylist.SessionKey[] sessionKeyArr = masterPlaylist.mSessionKeys;
        if (sessionKeyArr != null) {
            for (MasterPlaylist.SessionKey sessionKey : sessionKeyArr) {
                linkedList.add(sessionKey.mUri);
            }
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(CacheModule.generateM3u8ProxyUrl(this.mM3u8RawKey, this.mM3u8FileKey, (String) it.next(), this.mCustomHeaderEncoded));
        }
        return linkedList2;
    }

    public synchronized void cancel() {
        try {
            if (this.mCanceled) {
                return;
            }
            this.mCanceled = true;
            Handler handler = this.mCacheHandler;
            if (handler != null) {
                this.mCacheHandler.sendMessage(handler.obtainMessage(10002));
            } else {
                cancelCache();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void release() {
        try {
            HandlerThread handlerThread = this.mCacherThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.release();
                this.mM3u8FileLoader = null;
            }
            PlaylistCacher playlistCacher = this.mMasterChildUrlCacher;
            if (playlistCacher != null) {
                playlistCacher.release();
                this.mMasterChildUrlCacher = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setBoolOption(CacheOption cacheOption, boolean z3) {
        this.mBoolOptions.put(cacheOption, Boolean.valueOf(z3));
    }

    public void setCacheInfoListener(ICacheInfoListener iCacheInfoListener) {
        this.mCacheInfoListener = iCacheInfoListener;
    }

    public void setIntOption(CacheOption cacheOption, int i7) {
        this.mIntOptions.put(cacheOption, Integer.valueOf(i7));
    }

    public void start() {
        if (this.mCanceled) {
            CmLog.w(TAG, "<" + this + ">cache has been canceled");
            return;
        }
        Handler handler = this.mCacheHandler;
        if (handler == null) {
            cacheM3u8File(this.mM3u8MdlProxyUrl);
        } else {
            this.mCacheHandler.sendMessage(handler.obtainMessage(10000));
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode());
    }

    public PlaylistCacher(String str, String str2) {
        this(str, str2, null);
    }

    private PlaylistCacher(String str, String str2, PlaylistCacher playlistCacher) {
        this.mM3u8MdlProxyUrl = null;
        this.mM3u8RawKey = null;
        this.mM3u8FileKey = null;
        this.mCustomHeaderEncoded = null;
        this.mCacherThread = null;
        this.mCacheHandler = null;
        this.mStatusListenerHandler = null;
        this.mM3u8FileLoader = null;
        this.mM3u8FileType = PlaylistLoaderItem.PlayListType.Unknown;
        this.mParentCacher = null;
        this.mChildUrls = null;
        boolean z3 = false;
        this.mCanceled = false;
        this.mCacheInfoListener = null;
        this.mMasterChildUrlCacher = null;
        this.mNeedInfoCallback = false;
        this.mIntOptions = new HashMap();
        this.mBoolOptions = new HashMap();
        CmLog.d(TAG, "<" + this + ">PlaylistCacher() parent = " + playlistCacher + ", mdlproxyurl = " + str2);
        this.mId = str;
        this.mParentCacher = playlistCacher;
        this.mM3u8MdlProxyUrl = str2;
        Map<String, String> uRLParam = UriUtils.parseURLParam(str2);
        if (uRLParam.containsKey("k")) {
            this.mM3u8FileKey = uRLParam.get("k");
        }
        if (uRLParam.containsKey("rk")) {
            this.mM3u8RawKey = uRLParam.get("rk");
        } else {
            this.mM3u8RawKey = this.mM3u8FileKey;
        }
        if (uRLParam.containsKey("h")) {
            this.mCustomHeaderEncoded = uRLParam.get("h");
        }
        if (uRLParam.containsKey("hlsproxyQuery")) {
            Map<String, String> query = UriUtils.parseQuery(URLDecoder.decode(uRLParam.get("hlsproxyQuery")));
            if (this.mId == null && query.containsKey("id")) {
                this.mId = query.get("id");
            }
            if (query.containsKey("enableInfoCallback") && "1".equals(query.get("enableInfoCallback"))) {
                z3 = true;
            }
            this.mNeedInfoCallback = z3;
        }
        PlaylistCacher playlistCacher2 = this.mParentCacher;
        if (playlistCacher2 != null) {
            this.mId = playlistCacher2.mId;
            this.mNeedInfoCallback = playlistCacher2.mNeedInfoCallback;
        }
        if (playlistCacher2 == null) {
            initStatusListenerHandler();
            initPreloadCmdHandler();
        }
    }
}
