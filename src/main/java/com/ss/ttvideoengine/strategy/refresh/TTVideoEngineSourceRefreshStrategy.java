package com.ss.ttvideoengine.strategy.refresh;

import androidx.annotation.NonNull;
import com.bytedance.vcloud.cacheModule.CacheModule;
import com.bytedance.vcloud.cacheModule.CacheModuleInfoListener;
import com.bytedance.vcloud.cacheModule.info.PlaylistCacheInfo;
import com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherBridge;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VodSettings;
import com.ss.ttvideoengine.VodSettingsKey;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.strategy.refresh.PlaylistInfoUtils;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineUrlFetcher;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineSourceRefreshStrategy {
    private static UrlCache sUrlCache;
    private static TTVideoEngineUrlFetcher.Factory sUrlFetcherFactory;
    private final String mEngineId;
    private final WeakReference<TTVideoEngine> mEngineRef;
    private final String mLogcatTag;
    private SourceRefreshLogger mLogger;
    private final List<MDLURLFetcher> mMDLURLFetchers = new ArrayList();
    private PlaylistInfoUtils.PlaylistCacheInfoHolder mPlaylistHolder;
    private volatile boolean mReleased;
    private static final Map<String, TTVideoEngineSourceRefreshStrategy> STRATEGY_MAP = new HashMap();
    private static final EngineListener ENGINE_LISTENER = new EngineListener();

    public static class EngineListener extends CacheModuleInfoListener implements AVMDLNewFetcherMakerInterface {
        private EngineListener() {
        }

        @Override // com.bytedance.vcloud.cacheModule.CacheModuleInfoListener
        public void cacheHit(String str, int i7) {
        }

        @Override // com.bytedance.vcloud.cacheModule.CacheModuleInfoListener
        public void cacheUrlInfo(PlaylistCacheInfo playlistCacheInfo) {
            TTVideoEngineSourceRefreshStrategy tTVideoEngineSourceRefreshStrategy = TTVideoEngineSourceRefreshStrategy.get(playlistCacheInfo.id);
            if (tTVideoEngineSourceRefreshStrategy == null) {
                return;
            }
            tTVideoEngineSourceRefreshStrategy.cacheUrlInfo(playlistCacheInfo);
        }

        @Override // com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface
        public AVMDLURLFetcherInterface getFetcher(String str, String str2, String str3, String str4) {
            TTVideoEngineSourceRefreshStrategy tTVideoEngineSourceRefreshStrategy = TTVideoEngineSourceRefreshStrategy.get(str4);
            if (tTVideoEngineSourceRefreshStrategy == null) {
                return null;
            }
            return tTVideoEngineSourceRefreshStrategy.createFetcher();
        }
    }

    public TTVideoEngineSourceRefreshStrategy(String str, TTVideoEngine tTVideoEngine) {
        this.mEngineId = str;
        String str2 = tTVideoEngine.logcatTag() + ".SourceRefresh";
        this.mLogcatTag = str2;
        this.mEngineRef = new WeakReference<>(tTVideoEngine);
        this.mLogger = new SourceRefreshLogger();
        this.mPlaylistHolder = new PlaylistInfoUtils.PlaylistCacheInfoHolder(str2);
        put(str, this);
    }

    private JSONObject dumpLog() {
        SourceRefreshLogger sourceRefreshLogger;
        synchronized (this) {
            sourceRefreshLogger = this.mLogger;
        }
        if (sourceRefreshLogger != null) {
            return sourceRefreshLogger.toJson();
        }
        return null;
    }

    public static synchronized TTVideoEngineSourceRefreshStrategy get(String str) {
        return STRATEGY_MAP.get(str);
    }

    public static synchronized UrlCache getUrlCache() {
        try {
            if (sUrlCache == null) {
                sUrlCache = UrlCache.DEFAULT;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sUrlCache;
    }

    public static synchronized TTVideoEngineUrlFetcher.Factory getUrlFetcherFactory() {
        return sUrlFetcherFactory;
    }

    public static boolean isEnable() {
        return VodSettings.getVodInt(VodSettingsKey.KEY_ENABLE_SOURCE_REFRESH_STRATEGY, 1) == 1;
    }

    public static boolean isEnableM3u8Opt() {
        return VodSettings.getVodInt(VodSettingsKey.KEY_ENABLE_SOURCE_REFRESH_STRATEGY_M3U8_OPT, 1) == 1;
    }

    public static synchronized void put(String str, TTVideoEngineSourceRefreshStrategy tTVideoEngineSourceRefreshStrategy) {
        STRATEGY_MAP.put(str, tTVideoEngineSourceRefreshStrategy);
    }

    public static synchronized void remove(String str) {
        STRATEGY_MAP.remove(str);
    }

    public static synchronized void setUrlCache(UrlCache urlCache) {
        sUrlCache = urlCache;
    }

    public static synchronized void setUrlFetcherFactory(TTVideoEngineUrlFetcher.Factory factory) {
        try {
            sUrlFetcherFactory = factory;
            if (factory != null) {
                EngineListener engineListener = ENGINE_LISTENER;
                AVMDLURLFetcherBridge.setNewFetcherMaker(engineListener);
                AVMDLURLFetcherBridge.setFetcherMaker(null);
                CacheModule.setCacheModuleInfoListener(engineListener);
            } else {
                AVMDLURLFetcherBridge.setNewFetcherMaker(null);
                AVMDLURLFetcherBridge.setFetcherMaker(null);
                CacheModule.setCacheModuleInfoListener(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void cacheUrlInfo(PlaylistCacheInfo playlistCacheInfo) {
        if (isEnableM3u8Opt()) {
            synchronized (this) {
                this.mPlaylistHolder.buildPlaylistHierarchy(playlistCacheInfo);
            }
        }
    }

    public void closeFetchers() {
        ArrayList arrayList;
        synchronized (this.mMDLURLFetchers) {
            try {
                if (this.mMDLURLFetchers.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.mMDLURLFetchers);
                    this.mMDLURLFetchers.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AVMDLURLFetcherInterface) it.next()).close();
        }
    }

    public MDLURLFetcher createFetcher() {
        TTVideoEngine engine = getEngine();
        if (engine == null || engine.isReleased()) {
            return null;
        }
        MDLURLFetcher mDLURLFetcher = new MDLURLFetcher(this);
        synchronized (this.mMDLURLFetchers) {
            this.mMDLURLFetchers.add(mDLURLFetcher);
        }
        return mDLURLFetcher;
    }

    public PlaylistInfoUtils.PlaylistChildUrlInfo findChildUrlInfoInPlaylistHierarchy(TTVideoEngineUrlFetcher.UrlRequest urlRequest) {
        PlaylistInfoUtils.PlaylistChildUrlInfo playlistChildUrlInfoFindChildUrlInfoInPlaylistHierarchy;
        if (!isEnableM3u8Opt()) {
            return null;
        }
        synchronized (this) {
            playlistChildUrlInfoFindChildUrlInfoInPlaylistHierarchy = this.mPlaylistHolder.findChildUrlInfoInPlaylistHierarchy(urlRequest);
        }
        return playlistChildUrlInfoFindChildUrlInfoInPlaylistHierarchy;
    }

    public TTVideoEngine getEngine() {
        return this.mEngineRef.get();
    }

    public String getEngineId() {
        return this.mEngineId;
    }

    public boolean isReleased() {
        return this.mReleased;
    }

    public String logcatTag() {
        return this.mLogcatTag;
    }

    @NonNull
    public SourceRefreshLogger logger() {
        SourceRefreshLogger sourceRefreshLogger;
        synchronized (this) {
            sourceRefreshLogger = this.mLogger;
        }
        return sourceRefreshLogger;
    }

    public void recordLog() {
        JSONObject jSONObjectDumpLog;
        closeFetchers();
        TTVideoEngine engine = getEngine();
        IVideoEventLogger logger = engine == null ? null : engine.getLogger();
        if (logger == null || (jSONObjectDumpLog = dumpLog()) == null) {
            return;
        }
        try {
            if (TTVideoEngineLog.d()) {
                TTVideoEngineLog.d(logcatTag(), jSONObjectDumpLog.toString(2));
            }
        } catch (JSONException e2) {
            TTVideoEngineLog.d(e2);
        }
        logger.setSourceRefreshLog(jSONObjectDumpLog);
    }

    public void release() {
        if (this.mReleased) {
            return;
        }
        reset();
        this.mReleased = true;
        this.mEngineRef.clear();
        remove(this.mEngineId);
    }

    public void reset() {
        closeFetchers();
        synchronized (this) {
            this.mLogger = new SourceRefreshLogger();
            this.mPlaylistHolder = new PlaylistInfoUtils.PlaylistCacheInfoHolder(this.mLogcatTag);
        }
    }
}
