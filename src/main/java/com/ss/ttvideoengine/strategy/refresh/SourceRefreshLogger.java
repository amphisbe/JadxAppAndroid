package com.ss.ttvideoengine.strategy.refresh;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.strategy.refresh.PlaylistFetcher;
import com.ss.ttvideoengine.strategy.refresh.SourceRefreshFetcher;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineUrlFetcher;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class SourceRefreshLogger {
    private static final int FETCHER_LOGS_MAX_COUNT = 5;
    private final List<FetcherLog> mFetcherLogs = new ArrayList();

    public static class FetcherLog {
        static final String RESULT_CANCELED = "canceled";
        static final String RESULT_ERROR = "error";
        static final String RESULT_SUCCESS = "success";
        Long endT;
        Integer errorCode;
        String errorMsg;
        Long fetchPlaylistEndT;
        Long fetchPlaylistStartT;
        Long fetchPlaylistUrlEndT;
        Long fetchPlaylistUrlStartT;
        int index;
        PlaylistFetcher.PlaylistRequest playlistRequest;
        PlaylistFetcher.PlaylistResult playlistResult;
        TTVideoEngineUrlFetcher.UrlRequest playlistUrlRequest;
        SourceRefreshFetcher.UrlResultInfo playlistUrlResult;
        String result;
        Long startT;
        TTVideoEngineUrlFetcher.UrlRequest urlRequest;
        SourceRefreshFetcher.UrlResultInfo urlResult;

        public JSONObject toJson() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(this.index));
                jSONObject.putOpt("start_t", this.startT);
                jSONObject.putOpt("end_t", this.endT);
                jSONObject.putOpt("result", this.result);
                jSONObject.putOpt(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.errorCode);
                jSONObject.putOpt("error_msg", this.errorMsg);
                TTVideoEngineUrlFetcher.UrlRequest urlRequest = this.urlRequest;
                if (urlRequest != null) {
                    jSONObject.putOpt("raw_key", urlRequest.vid);
                    jSONObject.putOpt("file_key", this.urlRequest.cacheKey);
                    jSONObject.putOpt("url", this.urlRequest.url);
                }
                SourceRefreshFetcher.UrlResultInfo urlResultInfo = this.urlResult;
                if (urlResultInfo != null && urlResultInfo.urlResult != null) {
                    jSONObject.putOpt("from_cache", Integer.valueOf(urlResultInfo.fromCache ? 1 : 0));
                    jSONObject.putOpt("new_url", this.urlResult.urlResult.url);
                    jSONObject.putOpt("new_url_expire_t", Long.valueOf(this.urlResult.urlResult.expireTimeInMS));
                }
                jSONObject.putOpt("fetch_playlist_url_start_t", this.fetchPlaylistUrlStartT);
                jSONObject.putOpt("fetch_playlist_url_end_t", this.fetchPlaylistUrlEndT);
                TTVideoEngineUrlFetcher.UrlRequest urlRequest2 = this.playlistUrlRequest;
                if (urlRequest2 != null) {
                    jSONObject.putOpt("playlist_file_key", urlRequest2.cacheKey);
                    jSONObject.putOpt("playlist_url", this.playlistUrlRequest.url);
                }
                SourceRefreshFetcher.UrlResultInfo urlResultInfo2 = this.playlistUrlResult;
                if (urlResultInfo2 != null) {
                    jSONObject.putOpt("playlist_url_from_cache", Integer.valueOf(urlResultInfo2.fromCache ? 1 : 0));
                    jSONObject.putOpt("playlist_new_url", this.playlistUrlResult.urlResult.url);
                    jSONObject.putOpt("playlist_expire_t", Long.valueOf(this.playlistUrlResult.urlResult.expireTimeInMS));
                }
                jSONObject.putOpt("fetch_playlist_start_t", this.fetchPlaylistStartT);
                jSONObject.putOpt("fetch_playlist_end_t", this.fetchPlaylistEndT);
                PlaylistFetcher.PlaylistResult playlistResult = this.playlistResult;
                if (playlistResult != null) {
                    jSONObject.putOpt("playlist_from_cache", Integer.valueOf(playlistResult.fromCache ? 1 : 0));
                }
                return jSONObject;
            } catch (JSONException e2) {
                TTVideoEngineLog.d(e2);
                return null;
            }
        }
    }

    public synchronized void recordFetchPlaylistError(FetcherLog fetcherLog, int i7, String str) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistEndT != null) {
            return;
        }
        fetcherLog.fetchPlaylistEndT = Long.valueOf(System.currentTimeMillis());
    }

    public synchronized void recordFetchPlaylistStart(FetcherLog fetcherLog, PlaylistFetcher.PlaylistRequest playlistRequest) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistEndT != null) {
            return;
        }
        fetcherLog.fetchPlaylistStartT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.playlistRequest = playlistRequest;
    }

    public synchronized void recordFetchPlaylistSuccess(FetcherLog fetcherLog, PlaylistFetcher.PlaylistResult playlistResult) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistEndT != null) {
            return;
        }
        fetcherLog.fetchPlaylistEndT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.playlistResult = playlistResult;
    }

    public synchronized void recordFetchPlaylistUrlError(FetcherLog fetcherLog, int i7, String str) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistUrlEndT != null) {
            return;
        }
        fetcherLog.fetchPlaylistUrlEndT = Long.valueOf(System.currentTimeMillis());
    }

    public synchronized void recordFetchPlaylistUrlStart(FetcherLog fetcherLog, TTVideoEngineUrlFetcher.UrlRequest urlRequest) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistUrlStartT != null) {
            return;
        }
        fetcherLog.fetchPlaylistUrlStartT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.playlistUrlRequest = urlRequest;
    }

    public synchronized void recordFetchPlaylistUrlSuccess(FetcherLog fetcherLog, SourceRefreshFetcher.UrlResultInfo urlResultInfo) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.fetchPlaylistUrlEndT != null) {
            return;
        }
        fetcherLog.fetchPlaylistUrlEndT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.playlistUrlResult = urlResultInfo;
    }

    public synchronized void recordSessionCancel(FetcherLog fetcherLog) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.result != null) {
            return;
        }
        fetcherLog.endT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.result = "canceled";
    }

    public synchronized void recordSessionError(FetcherLog fetcherLog, int i7, String str) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.result != null) {
            return;
        }
        fetcherLog.endT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.result = "error";
        fetcherLog.errorCode = Integer.valueOf(i7);
        fetcherLog.errorMsg = str;
    }

    public synchronized void recordSessionStart(FetcherLog fetcherLog, TTVideoEngineUrlFetcher.UrlRequest urlRequest) {
        if (fetcherLog == null) {
            return;
        }
        this.mFetcherLogs.add(fetcherLog);
        fetcherLog.startT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.urlRequest = urlRequest;
        fetcherLog.index = this.mFetcherLogs.size() - 1;
    }

    public synchronized void recordSessionSuccess(FetcherLog fetcherLog, SourceRefreshFetcher.UrlResultInfo urlResultInfo) {
        if (fetcherLog == null) {
            return;
        }
        if (fetcherLog.result != null) {
            return;
        }
        fetcherLog.endT = Long.valueOf(System.currentTimeMillis());
        fetcherLog.result = "success";
        fetcherLog.urlResult = urlResultInfo;
    }

    @Nullable
    public synchronized JSONObject toJson() {
        JSONArray jSONArray;
        SourceRefreshFetcher.UrlResultInfo urlResultInfo;
        PlaylistFetcher.PlaylistResult playlistResult;
        SourceRefreshFetcher.UrlResultInfo urlResultInfo2;
        try {
            if (this.mFetcherLogs.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < this.mFetcherLogs.size(); i10++) {
                FetcherLog fetcherLog = this.mFetcherLogs.get(i10);
                boolean z3 = true;
                boolean z7 = fetcherLog.playlistUrlRequest == null ? (urlResultInfo = fetcherLog.urlResult) == null || !urlResultInfo.fromCache : (urlResultInfo2 = fetcherLog.playlistUrlResult) == null || !urlResultInfo2.fromCache;
                if (z7) {
                    i7++;
                }
                if (fetcherLog.playlistRequest == null || ((playlistResult = fetcherLog.playlistResult) != null && playlistResult.fromCache)) {
                    z3 = false;
                }
                if (z3) {
                    i9++;
                }
                if (z7 || z3 || !TextUtils.equals(fetcherLog.result, "success")) {
                    arrayList.add(fetcherLog);
                }
            }
            int size = arrayList.size();
            List<FetcherLog> listSubList = arrayList;
            if (size > 5) {
                listSubList = arrayList.subList(arrayList.size() - 5, arrayList.size());
            }
            if (listSubList.isEmpty()) {
                jSONArray = null;
            } else {
                jSONArray = new JSONArray();
                for (FetcherLog fetcherLog2 : listSubList) {
                    if (fetcherLog2 != null) {
                        jSONArray.put(fetcherLog2.toJson());
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("fetcher_count", Integer.valueOf(this.mFetcherLogs.size()));
                jSONObject.putOpt("fetcher_url_network_count", Integer.valueOf(i7));
                jSONObject.putOpt("fetcher_playlist_network_count", Integer.valueOf(i9));
                jSONObject.putOpt("fetcher_logs", jSONArray);
                return jSONObject;
            } catch (JSONException e2) {
                TTVideoEngineLog.d(e2);
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
