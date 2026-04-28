package com.ss.ttvideoengine.download;

import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.JniUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.fetcher.FetcherApiHelper;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.FormatProvider;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadVidTask extends DownloadTask {
    private static final String TAG = "TTVideoEngine.DownloadVidTask";
    private Resolution resolution = null;
    private String codecType = "h264";
    private boolean baseDashEnable = false;
    private boolean httpsEnable = false;
    private boolean boeEnable = false;
    private VideoInfoFetcher fetcher = null;
    private VideoModel videoModel = null;
    private int apiVersion = 0;
    private Map<Integer, String> params = null;
    private HashMap<String, Resolution> resolutionMap = null;
    private Resolution currentResolution = null;
    private String apiString = null;
    private String authString = null;
    private String fallbackAPI = null;
    private String keySeed = null;
    Context mContext = null;
    private TTVNetClient netClient = null;
    private IDownloadVidTaskListener fetchListener = null;
    private int retryCount = 0;

    public class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
        private final WeakReference<DownloadVidTask> mTaskItemRef;

        public MyFetcherListener(DownloadVidTask downloadVidTask) {
            this.mTaskItemRef = new WeakReference<>(downloadVidTask);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) {
            DownloadVidTask downloadVidTask = this.mTaskItemRef.get();
            if (downloadVidTask == null) {
                return;
            }
            TTVideoEngineLog.d(DownloadVidTask.TAG, "did fetch video modeo, videoId is " + downloadVidTask.videoId);
            if (downloadVidTask.getState() == 4 || downloadVidTask.getState() == 5) {
                e.w(new StringBuilder("but state is canceled. videoId = "), downloadVidTask.videoId, DownloadVidTask.TAG);
                return;
            }
            if (videoModel == null) {
                if (error != null) {
                    downloadVidTask.receiveError(error);
                }
            } else {
                downloadVidTask.setVideoModel(videoModel);
                if (downloadVidTask.getState() == 3) {
                    e.w(new StringBuilder("but state is suspended. videoId = "), downloadVidTask.videoId, DownloadVidTask.TAG);
                } else {
                    downloadVidTask._downloadWithVideoModel(videoModel);
                }
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i7, String str) {
            DownloadVidTask downloadVidTask = this.mTaskItemRef.get();
            if (downloadVidTask == null) {
                return;
            }
            downloadVidTask.receiveError(new Error(Error.FetchingInfo, Error.ResultNotApplicable, i7, "error info: apiString = " + DownloadVidTask.this.apiString + " authString = " + DownloadVidTask.this.authString + " apiVersion = " + DownloadVidTask.this.apiVersion + " state = " + i7));
        }
    }

    private DownloadVidTask() {
    }

    private boolean _downloadUrlInfo(VideoInfo videoInfo) {
        String[] valueStrArr;
        String valueStr;
        if (videoInfo != null) {
            valueStrArr = videoInfo.getValueStrArr(16);
            valueStr = videoInfo.getValueStr(15);
        } else {
            valueStrArr = null;
            valueStr = null;
        }
        if (valueStrArr == null || valueStrArr.length < 1 || TextUtils.isEmpty(valueStr)) {
            StringBuilder sb2 = new StringBuilder("error info  urls or filehash is null: apiString = ");
            sb2.append(this.apiString);
            sb2.append(" authString = ");
            receiveError(new Error(Error.FetchingInfo, Error.ResultNotApplicable, 0, a.m(sb2, this.authString, " filehash = ", valueStr)));
            return false;
        }
        StringBuilder sb3 = new StringBuilder("[downloader] download urlinfo videoId = ");
        sb3.append(this.videoId);
        sb3.append(" ");
        sb3.append(videoInfo.getResolution().toString());
        sb3.append(" filehash = ");
        e.w(sb3, valueStr, TAG);
        this.mediaKeys.add(valueStr);
        this.usingUrls.put(valueStr, Arrays.asList(valueStrArr));
        String strDownloadUrl = DataLoaderHelper.getDataLoader().downloadUrl(valueStr, this.videoId, valueStrArr, this.encryptVersion.getVersion(), this.customDir);
        boolean zIsM3u8 = FormatProvider.FormatProviderHolder.isM3u8(valueStrArr[0]);
        this.mMediaType = zIsM3u8 ? DownloadTask.MediaType.M3u8 : DownloadTask.MediaType.Other;
        if (DataLoaderHelper.getDataLoader().startDownload(strDownloadUrl, zIsM3u8)) {
            return true;
        }
        StringBuilder sbK = e.k("resume download fail. url = ", strDownloadUrl, " dataloader state is ");
        sbK.append(DataLoaderHelper.getDataLoader().isRunning());
        receiveError(new Error(Error.Download, Error.ResultNotApplicable, 0, sbK.toString()));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _downloadWithVideoModel(VideoModel videoModel) {
        this.mediaKeys.clear();
        this.usingUrls = new HashMap<>();
        String dynamicType = videoModel.getDynamicType();
        if (TextUtils.isEmpty(dynamicType) || !dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
            VideoInfo videoInfo = videoModel.getVideoInfo(this.resolution, this.params, true);
            if (videoInfo == null || !_downloadUrlInfo(videoInfo)) {
                return;
            }
            this.currentResolution = videoInfo.getResolution();
            return;
        }
        VideoInfo videoInfo2 = videoModel.getVideoInfo(this.resolution, VideoRef.TYPE_AUDIO, this.params, true);
        if (videoInfo2 != null) {
            if (!_downloadUrlInfo(videoInfo2)) {
                return;
            } else {
                this.currentResolution = videoInfo2.getResolution();
            }
        }
        VideoInfo videoInfo3 = videoModel.getVideoInfo(this.resolution, VideoRef.TYPE_VIDEO, this.params, true);
        if (videoInfo3 == null || !_downloadUrlInfo(videoInfo3)) {
            return;
        }
        this.currentResolution = videoInfo3.getResolution();
    }

    private void _fetchVideoModel() {
        int decodeMethod;
        this.apiString = null;
        this.authString = null;
        this.fetcher = null;
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(this.mContext, this.netClient);
        this.fetcher = videoInfoFetcher;
        videoInfoFetcher.setListener(new MyFetcherListener(this));
        this.fetcher.setResolutionMap(this.resolutionMap);
        this.fetcher.setVideoID(this.videoId);
        this.fetcher.setUseVideoModelCache(true);
        if (TextUtils.isEmpty(this.fallbackAPI)) {
            this.apiVersion = 4;
            this.fetcher.fetchInfo(new FetcherApiHelper(this.authToken, this.codecType).getAPIString(), null, 4);
            return;
        }
        try {
            decodeMethod = JniUtils.getDecodeMethod();
        } catch (Exception unused) {
            decodeMethod = 0;
        }
        String str = String.format("%s&method=%d", this.fallbackAPI, Integer.valueOf(decodeMethod));
        this.apiString = str;
        if (this.boeEnable) {
            this.apiString = TTHelper.buildBoeUrl(str);
        }
        String strBuildHttpsApi = TTVideoEngineUtils.BuildHttpsApi(this.apiString);
        this.apiString = strBuildHttpsApi;
        TTVideoEngineLog.i(TAG, "[downloader] api string from fallback api:" + strBuildHttpsApi + " ,keySeed = " + this.keySeed);
        this.fetcher.setUseFallbakApi(Boolean.TRUE);
        this.fetcher.fetchInfo(this.apiString, null, 0, this.keySeed);
    }

    public static DownloadVidTask taskItem() {
        DownloadVidTask downloadVidTask = new DownloadVidTask();
        downloadVidTask.setupBaseFiled();
        return downloadVidTask;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public boolean _shouldRetry(Error error) {
        return super._shouldRetry(error) && this.retryCount < 10;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void assignWithJson(JSONObject jSONObject) {
        super.assignWithJson(jSONObject.optJSONObject("base_json"));
        this.codecType = jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_CODEC);
        this.baseDashEnable = jSONObject.optBoolean("base_dash");
        this.httpsEnable = jSONObject.optBoolean("https");
        this.boeEnable = jSONObject.optBoolean("boe");
        Resolution resolutionForString = Resolution.forString(jSONObject.optString(IVideoEventLogger.LOG_CALLBCK_RESOLUTION));
        this.resolution = resolutionForString;
        if (resolutionForString == Resolution.Undefine) {
            this.resolution = Resolution.Standard;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            this.params = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.params.put(Integer.valueOf(next), jSONObjectOptJSONObject.optString(next));
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("resolution_map");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
            this.resolutionMap = new HashMap<>();
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.resolutionMap.put(next2, Resolution.forString(jSONObjectOptJSONObject2.optString(next2)));
            }
        }
        this.apiVersion = jSONObject.optInt("api_version");
        this.currentResolution = Resolution.forString(jSONObject.optString("curr_resolution"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video_model");
        if (jSONObjectOptJSONObject3 == null || jSONObjectOptJSONObject3.length() <= 0) {
            return;
        }
        VideoModel videoModel = new VideoModel();
        try {
            try {
                videoModel.extractFields(jSONObjectOptJSONObject3);
            } finally {
                setVideoModel(videoModel);
            }
        } catch (Throwable unused) {
            TTVideoEngineLog.e(TAG, "[downloader] ssignWithJson fail.");
            setVideoModel(null);
        }
    }

    public boolean equals(Object obj) {
        String str;
        ArrayList<String> arrayList;
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (!obj.getClass().equals(DownloadVidTask.class)) {
            return false;
        }
        DownloadVidTask downloadVidTask = (DownloadVidTask) obj;
        ArrayList<String> arrayList2 = this.mediaKeys;
        if (arrayList2 != null && arrayList2.size() > 0 && (arrayList = downloadVidTask.mediaKeys) != null) {
            return this.mediaKeys.equals(arrayList);
        }
        String str2 = this.videoId;
        return ((((str2 == null || (str = downloadVidTask.videoId) == null) ? str2 == null && downloadVidTask.videoId == null : str2.equals(str)) && this.baseDashEnable == downloadVidTask.baseDashEnable) && this.codecType.equals(downloadVidTask.codecType)) && this.resolution == downloadVidTask.resolution;
    }

    public int getApiVersion() {
        return this.apiVersion;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    @Nullable
    public String getAvailableLocalFilePath() {
        if (this.baseDashEnable) {
            return null;
        }
        if (getVideoModel() == null || getVideoModel().getSpadea() == null) {
            return super.getAvailableLocalFilePath();
        }
        return null;
    }

    @Nullable
    public Resolution getCurrentResolution() {
        return this.currentResolution;
    }

    @Nullable
    public IDownloadVidTaskListener getFetchListener() {
        return this.fetchListener;
    }

    @Nullable
    public TTVNetClient getNetClient() {
        return this.netClient;
    }

    @Nullable
    public Map<Integer, String> getParams() {
        return this.params;
    }

    public Resolution getResolution() {
        return this.resolution;
    }

    @Nullable
    public HashMap<String, Resolution> getResolutionMap() {
        return this.resolutionMap;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public String getVideoId() {
        return this.videoId;
    }

    @Nullable
    public VideoModel getVideoModel() {
        return this.videoModel;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void invalidateAndCancel() {
        VideoInfoFetcher videoInfoFetcher = this.fetcher;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
        }
        super.invalidateAndCancel();
    }

    public boolean isBaseDashEnable() {
        return this.baseDashEnable;
    }

    public boolean isBoeEnable() {
        return this.boeEnable;
    }

    public boolean isHttpsEnable() {
        return this.httpsEnable;
    }

    public boolean ish265Enable() {
        return this.codecType.equals("h265");
    }

    public boolean ish266Enable() {
        return this.codecType.equals("h266");
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public JSONObject jsonObject() {
        HashMap map = new HashMap();
        DownloadTask.putToMap(map, "base_json", super.mapInfo());
        DownloadTask.putToMap(map, TTVideoEngineInterface.PLAY_API_KEY_CODEC, this.codecType);
        DownloadTask.putToMap(map, "base_dash", this.baseDashEnable);
        DownloadTask.putToMap(map, "https", this.httpsEnable);
        DownloadTask.putToMap(map, "boe", this.boeEnable);
        DownloadTask.putToMap(map, IVideoEventLogger.LOG_CALLBCK_RESOLUTION, Resolution.toString(this.resolution));
        DownloadTask.putToMap(map, "param", this.params);
        HashMap<String, Resolution> map2 = this.resolutionMap;
        if (map2 != null && map2.size() > 0) {
            HashMap map3 = new HashMap();
            for (String str : this.resolutionMap.keySet()) {
                map3.put(str, Resolution.toString(this.resolutionMap.get(str)));
            }
            DownloadTask.putToMap(map, "resolution_map", map3);
        }
        DownloadTask.putToMap((Map) map, "api_version", this.apiVersion);
        DownloadTask.putToMap(map, "curr_resolution", Resolution.toString(this.currentResolution));
        JSONObject jSONObject = new JSONObject(map);
        try {
            try {
                if (getVideoModel() != null) {
                    jSONObject.putOpt("video_model", getVideoModel().getJsonInfo());
                }
                return jSONObject;
            } catch (JSONException unused) {
                TTVideoEngineLog.e(TAG, "[downloader] jsonObject fail.");
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void receiveError(Error error) {
        if (!_shouldRetry(error)) {
            super.receiveError(error);
        } else {
            this.retryCount++;
            _fetchVideoModel();
        }
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void resume() {
        e.w(new StringBuilder("[downloader] did call resume, videoId = "), this.videoId, TAG);
        if (this.canceled) {
            TTVideoEngineLog.d(TAG, "[downloader] task did canceled");
            return;
        }
        if (getState() == 2) {
            TTVideoEngineLog.d(TAG, "[downloader] state is running");
            return;
        }
        super.resume();
        Downloader downloader = this.downloader;
        if (downloader == null || downloader.shouldResume(this)) {
            this.retryCount = 0;
            setState(2);
            Downloader downloader2 = this.downloader;
            if (downloader2 != null) {
                downloader2.resume(this);
            }
            if (getVideoModel() != null) {
                _downloadWithVideoModel(getVideoModel());
            } else {
                _fetchVideoModel();
            }
        }
    }

    public void setApiVersion(int i7) {
        this.apiVersion = i7;
    }

    public void setBoeEnable(boolean z3) {
        this.boeEnable = z3;
    }

    public void setFetchListener(IDownloadVidTaskListener iDownloadVidTaskListener) {
        this.fetchListener = iDownloadVidTaskListener;
    }

    public void setNetClient(TTVNetClient tTVNetClient) {
        this.netClient = tTVNetClient;
    }

    public void setParams(Map<Integer, String> map) {
        this.params = map;
    }

    public void setResolutionMap(HashMap<String, Resolution> map) {
        this.resolutionMap = map;
    }

    public void setVideoModel(VideoModel videoModel) {
        this.videoModel = videoModel;
        this.mMediaType = DownloadTask.MediaType.Unknown;
        String videoRefStr = videoModel.getVideoRefStr(217);
        String videoRefStr2 = videoModel.getVideoRefStr(218);
        if (!TextUtils.isEmpty(videoRefStr)) {
            this.fallbackAPI = videoRefStr;
            e.A("[downloader] set fallbackapi ", videoRefStr, TAG);
        }
        if (TextUtils.isEmpty(videoRefStr2)) {
            return;
        }
        this.keySeed = videoRefStr2;
        e.C(new StringBuilder("[downloader] set keyseed "), this.keySeed, TAG);
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void setupBaseFiled() {
        super.setupBaseFiled();
        this.retryCount = 0;
        this.taskType = "vid_task";
        this.apiVersion = 0;
        this.resolution = Resolution.Standard;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void suspend() {
        e.w(new StringBuilder("[downloader] did call suspend, videoId = "), this.videoId, TAG);
        if (this.canceled) {
            TTVideoEngineLog.d(TAG, "[downloader] task did canceled");
            return;
        }
        if (getState() == 3 || getState() == 0 || getState() == 5) {
            TTVideoEngineLog.d(TAG, "[downloader] not need suspend, state = " + getState());
            return;
        }
        if (!this.downloader.suspended(this)) {
            TTVideoEngineLog.d(TAG, "[downloader] suspend task, task in waiting, taskIdentifier: " + this.taskIdentifier);
            return;
        }
        super.suspend();
        ArrayList<String> arrayList = this.mediaKeys;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < this.mediaKeys.size(); i7++) {
            DataLoaderHelper.getDataLoader().suspendedDownload(this.mediaKeys.get(i7));
        }
    }

    public static DownloadVidTask taskItem(String str, Resolution resolution, boolean z3, boolean z7, boolean z10) {
        String str2;
        if (z3) {
            str2 = "h265";
        } else {
            str2 = "h264";
        }
        return taskItem(str, resolution, str2, z7, z10);
    }

    public static DownloadVidTask taskItem(String str, Resolution resolution, String str2, boolean z3, boolean z7) {
        return taskItem(str, resolution, str2, z3, z7, null);
    }

    public static DownloadVidTask taskItem(String str, Resolution resolution, String str2, boolean z3, boolean z7, String str3) {
        return taskItem(str, resolution, str2, z3, z7, str3, DownloadTask.EncryptVersion.NONE);
    }

    public static DownloadVidTask taskItem(String str, Resolution resolution, String str2, boolean z3, boolean z7, String str3, DownloadTask.EncryptVersion encryptVersion) {
        TTVideoEngineLog.d(TAG, "taskItem videoId:" + str + ", resolution:" + resolution + ", codecType:" + str2 + ", baseDashEnable:" + z3 + ", httpsEnable:" + z7 + ",authToken:" + str3);
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.d(TAG, "[downloader] videoId is invalid");
            return null;
        }
        if (resolution == null) {
            TTVideoEngineLog.d(TAG, "[downloader]  resolution is invalid");
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = taskItem();
        downloadVidTaskTaskItem.videoId = str;
        downloadVidTaskTaskItem.resolution = resolution;
        if (TextUtils.isEmpty(str2)) {
            downloadVidTaskTaskItem.codecType = "h264";
        } else {
            downloadVidTaskTaskItem.codecType = str2;
        }
        downloadVidTaskTaskItem.baseDashEnable = z3;
        downloadVidTaskTaskItem.httpsEnable = z7;
        downloadVidTaskTaskItem.authToken = str3;
        downloadVidTaskTaskItem.encryptVersion = encryptVersion;
        return downloadVidTaskTaskItem;
    }

    @Nullable
    public static DownloadVidTask taskItem(VideoModel videoModel, Resolution resolution) {
        if (videoModel == null || resolution == null) {
            TTVideoEngineLog.d(TAG, "[downloader] videoModel or resolution is invalid");
            return null;
        }
        String videoRefStr = videoModel.getVideoRefStr(2);
        if (TextUtils.isEmpty(videoRefStr)) {
            TTVideoEngineLog.d(TAG, "[downloader] videoId is invalid");
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = taskItem();
        downloadVidTaskTaskItem.videoId = videoRefStr;
        downloadVidTaskTaskItem.setVideoModel(videoModel);
        downloadVidTaskTaskItem.resolution = resolution;
        if (Arrays.asList(videoModel.getCodecs()).contains("h266")) {
            downloadVidTaskTaskItem.codecType = "h266";
        } else if (Arrays.asList(videoModel.getCodecs()).contains("h265")) {
            downloadVidTaskTaskItem.codecType = "h265";
        }
        String dynamicType = videoModel.getDynamicType();
        if (dynamicType != null) {
            downloadVidTaskTaskItem.baseDashEnable = dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE);
        }
        downloadVidTaskTaskItem.httpsEnable = videoModel.getVideoRefBool(106);
        return downloadVidTaskTaskItem;
    }
}
