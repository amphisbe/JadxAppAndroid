package com.ss.ttvideoengine;

import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.CacheModule;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.bytedance.vcloud.cacheModule.PlaylistDownloader;
import com.bytedance.vcloud.cacheModule.PlaylistDownloaderManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoader;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.bytedance.vcloud.cacheModule.PreConnectTaskManager;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.net.URLEncoder;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public class DataLoaderHelperAdapter {
    private static final String TAG = "DataLoaderHelperAdapter";
    private PlaylistLoaderManager mPlaylistLoaderManager = null;
    private PlaylistDownloaderManager mPlaylistDownloaderManager = null;
    private boolean hlsProxyValid = false;

    public static class HlsProxyQueryParam {
        public boolean enableInfoCallback;
        public String engineId;
        public String[] urlExpires;

        public String buildQuery() {
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = this.urlExpires;
            if (strArr != null && strArr.length > 0) {
                StringBuilder sb3 = new StringBuilder();
                int length = this.urlExpires.length;
                for (int i7 = 0; i7 < length; i7++) {
                    sb3.append(this.urlExpires[i7]);
                    if (i7 != length - 1) {
                        sb3.append(",");
                    }
                }
                sb2.append("expireTime=");
                sb2.append((CharSequence) sb3);
                sb2.append("&");
            }
            if (!TextUtils.isEmpty(this.engineId)) {
                sb2.append("id=");
                sb2.append(this.engineId);
                sb2.append("&");
            }
            if (this.enableInfoCallback) {
                sb2.append("enableInfoCallback=1&");
            }
            return sb2.length() == 0 ? "" : URLEncoder.encode(sb2.substring(0, sb2.length() - 1));
        }
    }

    private void initHlsDownloadManager() {
        PlaylistDownloaderManager playlistDownloaderManager = PlaylistDownloaderManager.getInstance();
        this.mPlaylistDownloaderManager = playlistDownloaderManager;
        playlistDownloaderManager.addLoaderListener(new PlaylistDownloader.IDownloadListener() { // from class: com.ss.ttvideoengine.DataLoaderHelperAdapter.2
            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCancel(String str, String str2) {
                TTVideoEngineLog.i(DataLoaderHelperAdapter.TAG, "download onCancel, fileKey = " + str);
                AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
                aVMDLDataLoaderNotifyInfo.what = 22;
                aVMDLDataLoaderNotifyInfo.logInfo = str;
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                StringBuilder sb2 = new StringBuilder("download onCompleted, info: what = ");
                sb2.append(aVMDLDataLoaderNotifyInfo.what);
                sb2.append(", param = ");
                sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
                sb2.append(", loginfo = ");
                com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, DataLoaderHelperAdapter.TAG);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onError, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onProgress(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onProgress, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                StringBuilder sb2 = new StringBuilder("download onStart, info: what = ");
                sb2.append(aVMDLDataLoaderNotifyInfo.what);
                sb2.append(", param = ");
                sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
                sb2.append(", loginfo = ");
                com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, DataLoaderHelperAdapter.TAG);
            }
        });
    }

    private void initHlsPreloadManager() {
        TTVideoEngineLog.i(TAG, "initHLSCacheModule()");
        PlaylistLoaderManager playlistLoaderManager = PlaylistLoaderManager.getInstance();
        this.mPlaylistLoaderManager = playlistLoaderManager;
        playlistLoaderManager.addLoaderListener(new PlaylistLoader.ILoaderListener() { // from class: com.ss.ttvideoengine.DataLoaderHelperAdapter.1
            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onCancel(String str, String str2) {
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }
        });
    }

    public void cancelAll() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            playlistLoaderManager.cancelAll();
        }
    }

    public boolean cancelDownload(String str) {
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null || !playlistDownloaderManager.isHlsDownloadKey(str)) {
            return false;
        }
        this.mPlaylistDownloaderManager.cancel(str);
        return true;
    }

    public boolean cancelPreload(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager == null || !playlistLoaderManager.isCacheKey(str)) {
            return false;
        }
        this.mPlaylistLoaderManager.cancel(str);
        return true;
    }

    public boolean convertHLSProxyUrl(StringBuffer stringBuffer) {
        if (!this.hlsProxyValid || !TTVideoEngineAdapter.isHlsProxyEnabled() || this.mPlaylistLoaderManager == null) {
            return false;
        }
        stringBuffer.append("hlsproxy://");
        return true;
    }

    public boolean downloadHlsSource(String str) {
        PlaylistDownloaderManager playlistDownloaderManager;
        if (!InfoWrapper.isHlsProxyEnable() || (playlistDownloaderManager = this.mPlaylistDownloaderManager) == null) {
            return false;
        }
        playlistDownloaderManager.downloadSource(str);
        return true;
    }

    public long getAllCacheSize() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.getAllCacheSize();
        }
        return 0L;
    }

    public long getCacheSize(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.getCacheSize(str);
        }
        return 0L;
    }

    public void initHLSCacheModule() {
        initHlsPreloadManager();
        initHlsDownloadManager();
    }

    public boolean isHlsProxyValid() {
        return this.hlsProxyValid;
    }

    public boolean onDownloadCompleted(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        com.mbridge.msdk.video.bt.component.e.w(new StringBuilder("onDownloadCompleted, logInfo:"), aVMDLDataLoaderNotifyInfo.logInfo, TAG);
        if (this.mPlaylistDownloaderManager == null || (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) == null) {
            return false;
        }
        return this.mPlaylistDownloaderManager.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Completed, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onDownloadFail(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        com.mbridge.msdk.video.bt.component.e.w(new StringBuilder("onDownloadFail, logInfo:"), aVMDLDataLoaderNotifyInfo.logInfo, TAG);
        String str = aVMDLDataLoaderNotifyInfo.logInfo;
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null) {
            return false;
        }
        return playlistDownloaderManager.onDownloadStatusChanged(str, PlaylistDownloader.DownloadStatus.Error, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onDownloadProgress(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        com.mbridge.msdk.video.bt.component.e.w(new StringBuilder("onDownloadProgress, logInfo:"), aVMDLDataLoaderNotifyInfo.logInfo, TAG);
        if (this.mPlaylistDownloaderManager == null || (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) == null) {
            return false;
        }
        return this.mPlaylistDownloaderManager.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Progress, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onLoaderCancel(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            StringBuilder sb2 = new StringBuilder("onLoaderCancel : parameter = ");
            sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
            sb2.append(", info.what");
            sb2.append(aVMDLDataLoaderNotifyInfo.what);
            sb2.append(" , log info: ");
            com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, TAG);
            if (this.mPlaylistLoaderManager != null) {
                return this.mPlaylistLoaderManager.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0], PlaylistLoader.LoadStatus.Cancel, aVMDLDataLoaderNotifyInfo);
            }
        }
        return false;
    }

    public boolean onLoaderFail(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistLoaderManager playlistLoaderManager;
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            StringBuilder sb2 = new StringBuilder("onLoaderFail : parameter = ");
            sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
            sb2.append(", info.what");
            sb2.append(aVMDLDataLoaderNotifyInfo.what);
            sb2.append(" , log info: ");
            com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, TAG);
            String str = aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0];
            long j = aVMDLDataLoaderNotifyInfo.parameter;
            if (j == 2 && (playlistLoaderManager = this.mPlaylistLoaderManager) != null) {
                return playlistLoaderManager.onPreloadStatusChanged(str, PlaylistLoader.LoadStatus.Error, aVMDLDataLoaderNotifyInfo);
            }
            if (j == 4) {
                TTVideoEngineLog.d(TAG, "onLoaderFail : AVMDLTaskTypePreconnectTask fail：" + str);
                PreConnectTaskManager.getInstance().changeCurPreConnectTsKey(str);
            }
        }
        return false;
    }

    public boolean onLoaderOpen(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            StringBuilder sb2 = new StringBuilder("onLoaderOpen : parameter = ");
            sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
            sb2.append(", info.what");
            sb2.append(aVMDLDataLoaderNotifyInfo.what);
            sb2.append(" , log info: ");
            com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, TAG);
            long j = aVMDLDataLoaderNotifyInfo.parameter;
            if (j == 2 && this.mPlaylistLoaderManager != null) {
                return this.mPlaylistLoaderManager.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0], PlaylistLoader.LoadStatus.Start, aVMDLDataLoaderNotifyInfo);
            }
            if (j == 1) {
                String str = aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0];
                PlayTaskKeyManager.getInstance().onPlayTaskOpen(str);
                PreConnectTaskManager.getInstance().changeCurPlayTsKey(str);
            }
        }
        return false;
    }

    public boolean onLoaderProgress(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        long j;
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            StringBuilder sb2 = new StringBuilder("onLoaderProgress : parameter = ");
            sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
            sb2.append(", info.what");
            sb2.append(aVMDLDataLoaderNotifyInfo.what);
            sb2.append(" , log info: ");
            com.mbridge.msdk.video.bt.component.e.w(sb2, aVMDLDataLoaderNotifyInfo.logInfo, TAG);
            String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
            String str = strArrSplit[2];
            long j9 = -1;
            try {
                j = Long.parseLong(strArrSplit[0]);
                try {
                    j9 = Long.parseLong(strArrSplit[1]);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                j = -1;
            }
            if (aVMDLDataLoaderNotifyInfo.what == 4 || (j > 0 && j == j9)) {
                long j10 = aVMDLDataLoaderNotifyInfo.parameter;
                if (j10 == 2 && this.mPlaylistLoaderManager != null) {
                    com.mbridge.msdk.video.bt.component.e.s("onLoaderProgress : AVMDLTaskTypePreloadTask completed：", str, TAG);
                    return this.mPlaylistLoaderManager.onPreloadStatusChanged(str, PlaylistLoader.LoadStatus.Completed, aVMDLDataLoaderNotifyInfo);
                }
                if (j10 == 4) {
                    TTVideoEngineLog.d(TAG, "onLoaderProgress : AVMDLTaskTypePreconnectTask completed：" + str);
                    PreConnectTaskManager.getInstance().changeCurPreConnectTsKey(str);
                }
            }
        }
        return false;
    }

    public void onMDLStartComplete() {
        long longValue = AVMDLDataLoader.getInstance().getLongValue(AVMDLDataLoader.KeyIsGetUrlGenerator);
        if (longValue == -1 || longValue == 0) {
            this.hlsProxyValid = false;
        } else {
            this.hlsProxyValid = true;
            CacheModule.setProxyUrlGenerator(longValue);
        }
        StringBuilder sbR = AbstractC3879d.r(longValue, "MediaDataLoader start complete , urlGeneratorMethod = ", " hlsProxyValid: ");
        sbR.append(this.hlsProxyValid);
        TTVideoEngineLog.i(TAG, sbR.toString());
    }

    public boolean preloadHLSSource(String str, int i7) {
        PlaylistLoaderManager playlistLoaderManager;
        if (!InfoWrapper.isHlsProxyEnable() || !this.hlsProxyValid || (playlistLoaderManager = this.mPlaylistLoaderManager) == null) {
            return false;
        }
        playlistLoaderManager.preloadSource(str, i7);
        return true;
    }

    public void removeAllHLSCache() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            playlistLoaderManager.clearAllPlaylistCache();
        }
    }

    public boolean removeCache(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.removeFileCache(str);
        }
        return false;
    }

    public boolean removeCacheFile(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager == null || !playlistLoaderManager.isCacheKey(str)) {
            return false;
        }
        this.mPlaylistLoaderManager.removeFileCache(str);
        return true;
    }

    public boolean removeDownloadFile(String str) {
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null || !playlistDownloaderManager.isHlsDownloadKey(str)) {
            return false;
        }
        this.mPlaylistDownloaderManager.removeDownloadFile(str);
        return true;
    }

    public void setEnablePreloadAllTs(int i7) {
        TTVideoEngineLog.i(TAG, "set setEnablePreloadAllTs:" + i7);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.ENABLE_PRELOAD_ALL_TS, i7 == 1 ? "1" : "0");
    }

    public void setEnablePreloadFirstTs(int i7) {
        TTVideoEngineLog.i(TAG, "set setEnablePreloadFirstTs:" + i7);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.ENABLE_PRELOAD_FIRST_TS, i7 == 1 ? "1" : "0");
    }

    public void setHLSCacheDir(String str) {
        TTVideoEngineLog.i(TAG, "set CacheDir:" + str);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.CACHE_DIR, str);
    }

    public void setHLSDownloadDir(String str) {
        TTVideoEngineLog.i(TAG, "set DownloadDir:" + str);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.DOWNLOAD_DIR, str);
    }
}
