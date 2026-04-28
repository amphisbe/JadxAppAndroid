package com.ss.ttvideoengine.fetcher.mdlfethcer;

import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherListener;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MDLFetcherNew implements AVMDLURLFetcherInterface {
    private static final int CALLBACK_URLS_TO_MDL = 0;
    private static final int MDL_GET_URLS = 1;
    private static final String TAG = "MDLFetcherNew";
    private VideoInfoFetcher mFetcher;
    private String mFileHash;
    private AVMDLURLFetcherListener mListener;
    private WeakReference<MDLFetcherListener> mMDLFetcherListener;
    private String[] mNewUrls = null;
    private String mOldUrl;
    private String mVideoID;
    private VideoModel mVideoModel;

    public static class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
        private final WeakReference<MDLFetcherNew> mFetcherRef;

        public MyFetcherListener(MDLFetcherNew mDLFetcherNew) {
            this.mFetcherRef = new WeakReference<>(mDLFetcherNew);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) {
            TTVideoEngineLog.i(MDLFetcherNew.TAG, "onCompletion model " + videoModel + ", error " + error);
            MDLFetcherNew mDLFetcherNew = this.mFetcherRef.get();
            if (mDLFetcherNew == null) {
                TTVideoEngineLog.i(MDLFetcherNew.TAG, "onCompletion but fetcher is null");
                return;
            }
            if (error != null) {
                mDLFetcherNew.onError(error, true);
                return;
            }
            if (videoModel == null) {
                mDLFetcherNew.onError(new Error(Error.MDLRetry, Error.ResultEmpty, "fetch empty"), true);
                return;
            }
            mDLFetcherNew.mNewUrls = mDLFetcherNew.getUrlsFromVideoModelByFileHash(videoModel, mDLFetcherNew.mFileHash);
            TTVideoEngineLog.i(MDLFetcherNew.TAG, "onCompletion newUrls " + Arrays.toString(mDLFetcherNew.mNewUrls));
            if (mDLFetcherNew.mNewUrls == null || mDLFetcherNew.mNewUrls.length == 0) {
                mDLFetcherNew.onError(new Error(Error.MDLRetry, Error.FileHashInvalid, "file hash invalid"), true);
                JSONObject mediaInfo = videoModel.getMediaInfo();
                if (mediaInfo != null) {
                    e.A("new video model: ", mediaInfo.toString(), MDLFetcherNew.TAG);
                    return;
                }
                return;
            }
            if (!MDLFetcherNew.isNewUrlsValid(mDLFetcherNew.mNewUrls, mDLFetcherNew.mOldUrl)) {
                mDLFetcherNew.onError(new Error(Error.MDLRetry, Error.ResultExpired, "fetch videoModel is expired"), true);
            } else {
                mDLFetcherNew.mListener.onCompletion(0, mDLFetcherNew.mVideoID, mDLFetcherNew.mFileHash, mDLFetcherNew.mNewUrls);
                mDLFetcherNew.onCompletion(videoModel, true);
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
            MDLFetcherNew mDLFetcherNew = this.mFetcherRef.get();
            if (mDLFetcherNew == null || mDLFetcherNew.getMDLFetcherListener() == null) {
                return;
            }
            mDLFetcherNew.getMDLFetcherListener().onLog(str);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
            MDLFetcherNew mDLFetcherNew = this.mFetcherRef.get();
            if (mDLFetcherNew == null || mDLFetcherNew.getMDLFetcherListener() == null) {
                return;
            }
            mDLFetcherNew.getMDLFetcherListener().onRetry(error);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i7, String str) {
            MDLFetcherNew mDLFetcherNew = this.mFetcherRef.get();
            if (mDLFetcherNew == null) {
                TTVideoEngineLog.i(MDLFetcherNew.TAG, "onStatusException but fetcher is null");
            } else {
                mDLFetcherNew.onError(new Error(Error.MDLRetry, Error.FetchStatusException, i7, str), true);
            }
        }
    }

    public MDLFetcherNew(MDLFetcherListener mDLFetcherListener) {
        this.mMDLFetcherListener = new WeakReference<>(mDLFetcherListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MDLFetcherListener getMDLFetcherListener() {
        WeakReference<MDLFetcherListener> weakReference = this.mMDLFetcherListener;
        if (weakReference != null) {
            return weakReference.get();
        }
        TTVideoEngineLog.d(TAG, "getMDLFetcherListener is null");
        return null;
    }

    @Nullable
    private String[] getURLsFromCache(String str, String str2) {
        VideoModelCache.VideoModelCacheInfo videoModelCacheInfo = VideoModelCache.getInstance().get(this.mVideoID, str);
        if (videoModelCacheInfo == null || videoModelCacheInfo.isExpired) {
            TTVideoEngineLog.i(TAG, "getURLsFromCache cacheInfo is null or isExpired");
            return null;
        }
        VideoModel videoModel = videoModelCacheInfo.model;
        this.mVideoModel = videoModel;
        String[] urlsFromVideoModelByFileHash = getUrlsFromVideoModelByFileHash(videoModel, this.mFileHash);
        if (urlsFromVideoModelByFileHash == null || urlsFromVideoModelByFileHash.length <= 0) {
            TTVideoEngineLog.i(TAG, "getURLsFromCache temUrls is null");
            return null;
        }
        if (isNewUrlsValid(urlsFromVideoModelByFileHash, str2)) {
            e.C(new StringBuilder("getURLsFromCache "), Arrays.toString(urlsFromVideoModelByFileHash), TAG);
            return urlsFromVideoModelByFileHash;
        }
        VideoModelCache.getInstance().remove(this.mVideoID, str);
        TTVideoEngineLog.i(TAG, "getURLsFromCache urls is invalid");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public String[] getUrlsFromVideoModelByFileHash(VideoModel videoModel, String str) {
        if (videoModel == null || TextUtils.isEmpty(str)) {
            e.A("getUrlsFromVideoModelByFileHash videoModel is null or fileHash is empty ", str, TAG);
            return null;
        }
        HashMap map = new HashMap();
        map.put(15, str);
        if (str.startsWith("fileid")) {
            try {
                map.put(28, str.substring(6));
            } catch (IndexOutOfBoundsException unused) {
                TTVideoEngineLog.e(TAG, "fileid index out of bounds");
            }
        }
        VideoInfo videoInfo = videoModel.getVideoInfo(map);
        if (videoInfo == null) {
            TTVideoEngineLog.i(TAG, "getUrlsFromVideoModelByFileHash videoInfo is null");
            return null;
        }
        String[] valueStrArr = videoInfo.getValueStrArr(16);
        e.C(new StringBuilder("getUrlsFromVideoModelByFileHash "), Arrays.toString(valueStrArr), TAG);
        return valueStrArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNewUrlsValid(String[] strArr, String str) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                TTVideoEngineLog.d(TAG, "new urls is invalid");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCompletion(VideoModel videoModel, boolean z3) {
        MDLFetcherListener mDLFetcherListener = getMDLFetcherListener();
        if (mDLFetcherListener != null) {
            mDLFetcherListener.onCompletion(videoModel, z3, this.mFileHash);
        }
        close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(Error error, boolean z3) {
        VideoModel oldVideoModel;
        JSONObject mediaInfo;
        if (z3) {
            this.mListener.onCompletion(error.code, this.mVideoID, this.mFileHash, null);
        }
        MDLFetcherListener mDLFetcherListener = getMDLFetcherListener();
        if (mDLFetcherListener != null) {
            mDLFetcherListener.onError(error, this.mFileHash);
            if (error.code == -10003 && (oldVideoModel = mDLFetcherListener.getOldVideoModel()) != null && (mediaInfo = oldVideoModel.getMediaInfo()) != null) {
                e.A("old video model: ", mediaInfo.toString(), TAG);
            }
        }
        close();
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public void close() {
        VideoInfoFetcher videoInfoFetcher = this.mFetcher;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
            this.mFetcher = null;
        }
        this.mMDLFetcherListener = null;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public String[] getURLs() {
        e.C(new StringBuilder("mdl getURLs "), Arrays.toString(this.mNewUrls), TAG);
        return this.mNewUrls;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public int start(String str, String str2, String str3, AVMDLURLFetcherListener aVMDLURLFetcherListener) {
        StringBuilder sbQ = a.q("start rawKey ", str, ", fileKey ", str2, ", olderUrl ");
        sbQ.append(str3);
        sbQ.append(", listener ");
        sbQ.append(aVMDLURLFetcherListener);
        TTVideoEngineLog.i(TAG, sbQ.toString());
        this.mVideoID = str;
        this.mFileHash = str2;
        this.mListener = aVMDLURLFetcherListener;
        this.mOldUrl = str3;
        MDLFetcherListener mDLFetcherListener = getMDLFetcherListener();
        if (mDLFetcherListener == null) {
            TTVideoEngineLog.i(TAG, "start MDLFetcherListener is null return MDL_GET_URLS");
            onError(new Error(Error.MDLRetry, Error.MDLFetcherListenerEmpty, "MDLFetcherListener is empty"), false);
            return 1;
        }
        String fallbackApi = mDLFetcherListener.getFallbackApi();
        if (TextUtils.isEmpty(fallbackApi)) {
            TTVideoEngineLog.i(TAG, "start fallbackApi is empty return MDL_GET_URLS");
            onError(new Error(Error.MDLRetry, Error.FallbackApiEmpty, "fallbackApi is empty"), false);
            return 1;
        }
        String[] uRLsFromCache = getURLsFromCache(fallbackApi, str3);
        if (uRLsFromCache != null && uRLsFromCache.length > 0) {
            this.mNewUrls = uRLsFromCache;
            TTVideoEngineLog.i(TAG, "start return MDL_GET_URLS");
            onCompletion(this.mVideoModel, false);
            return 1;
        }
        Context context = mDLFetcherListener.getContext();
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(context, null);
        this.mFetcher = videoInfoFetcher;
        videoInfoFetcher.setUseVideoModelCache(context != null);
        this.mFetcher.setVideoID(str);
        this.mFetcher.setListener(new MyFetcherListener(this));
        this.mFetcher.setUseFallbakApi(Boolean.TRUE);
        this.mFetcher.fetchInfo(fallbackApi, null, 0, null);
        TTVideoEngineLog.i(TAG, "start return CALLBACK_URLS_TO_MDL");
        return 0;
    }
}
