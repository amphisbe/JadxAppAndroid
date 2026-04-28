package com.ss.ttvideoengine.download;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.FormatProvider;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadURLTask extends DownloadTask {
    private static final String TAG = "TTVideoEngine.DownloadURLTask";
    private ArrayList<String> urls = null;
    private String key = null;

    private DownloadURLTask() {
    }

    public static DownloadURLTask taskItem() {
        DownloadURLTask downloadURLTask = new DownloadURLTask();
        downloadURLTask.setupBaseFiled();
        return downloadURLTask;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public boolean _shouldRetry(Error error) {
        return false;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void assignWithJson(JSONObject jSONObject) {
        super.assignWithJson(jSONObject.optJSONObject("base_json"));
        this.key = jSONObject.optString("key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            String strOptString = jSONArrayOptJSONArray.optString(i7);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        updateUrls(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (obj.getClass().equals(DownloadURLTask.class)) {
            return ((DownloadURLTask) obj).key.equals(this.key);
        }
        return false;
    }

    public String getKey() {
        return this.key;
    }

    public ArrayList<String> getUrls() {
        return this.urls;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    @Nullable
    public String getVideoId() {
        return this.videoId;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public JSONObject jsonObject() {
        HashMap map = new HashMap();
        DownloadTask.putToMap(map, "base_json", super.mapInfo());
        DownloadTask.putToMap(map, "key", this.key);
        DownloadTask.putToMap(map, "urls", this.urls);
        return new JSONObject(map);
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void resume() {
        TTVideoEngineLog.d(TAG, "[downloader] did call resume, key = " + this.mediaKeys.toString());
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
        if (downloader != null && !downloader.shouldResume(this)) {
            TTVideoEngineLog.i(TAG, "[downloader] not should resume task = " + toString());
            return;
        }
        HashMap<String, List<String>> map = new HashMap<>();
        this.usingUrls = map;
        map.put(this.key, this.urls);
        setState(2);
        DataLoaderHelper dataLoader = DataLoaderHelper.getDataLoader();
        String str = this.key;
        String str2 = this.videoId;
        ArrayList<String> arrayList = this.urls;
        String strDownloadUrl = dataLoader.downloadUrl(str, str2, (String[]) arrayList.toArray(new String[arrayList.size()]), this.encryptVersion.getVersion(), this.customDir);
        if (!DataLoaderHelper.getDataLoader().startDownload(strDownloadUrl, FormatProvider.FormatProviderHolder.isM3u8(this.urls.get(0)))) {
            StringBuilder sbK = e.k("resume download fail. url = ", strDownloadUrl, " dataload state is ");
            sbK.append(DataLoaderHelper.getDataLoader().isRunning());
            receiveError(new Error(Error.Download, Error.ResultNotApplicable, 0, sbK.toString()));
            return;
        }
        TTVideoEngineLog.i(TAG, "[downloader] resume a task. key = " + this.key + " downloader url is " + strDownloadUrl);
        Downloader downloader2 = this.downloader;
        if (downloader2 != null) {
            downloader2.resume(this);
        }
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void setupBaseFiled() {
        super.setupBaseFiled();
        updateUrls(null);
        this.key = null;
        this.taskType = "url_task";
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public void suspend() {
        TTVideoEngineLog.d(TAG, "[downloader] did call suspend, key = " + this.mediaKeys.toString());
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
        if (arrayList != null && arrayList.size() > 0) {
            for (int i7 = 0; i7 < this.mediaKeys.size(); i7++) {
                DataLoaderHelper.getDataLoader().suspendedDownload(this.mediaKeys.get(i7));
            }
        }
        Downloader downloader = this.downloader;
        if (downloader != null) {
            downloader.tryNextWaitingTask(this);
        }
    }

    public void updateUrls(ArrayList<String> arrayList) {
        this.urls = arrayList;
        if (arrayList == null || arrayList.isEmpty()) {
            this.mMediaType = DownloadTask.MediaType.Unknown;
        } else {
            this.mMediaType = FormatProvider.FormatProviderHolder.isM3u8(arrayList.get(0)) ? DownloadTask.MediaType.M3u8 : DownloadTask.MediaType.Other;
        }
    }

    @Nullable
    public static DownloadURLTask taskItem(String str, ArrayList<String> arrayList, String str2) {
        return taskItem(str, arrayList, str2, DownloadTask.EncryptVersion.NONE);
    }

    @Nullable
    public static DownloadURLTask taskItem(String str, ArrayList<String> arrayList, String str2, DownloadTask.EncryptVersion encryptVersion) {
        if (!TextUtils.isEmpty(str) && arrayList != null && arrayList.size() >= 1) {
            DownloadURLTask downloadURLTaskTaskItem = taskItem();
            downloadURLTaskTaskItem.key = str;
            downloadURLTaskTaskItem.updateUrls(arrayList);
            downloadURLTaskTaskItem.videoId = str2;
            ArrayList<String> arrayList2 = downloadURLTaskTaskItem.mediaKeys;
            if (arrayList2 != null) {
                arrayList2.add(str);
            }
            downloadURLTaskTaskItem.encryptVersion = encryptVersion;
            return downloadURLTaskTaskItem;
        }
        TTVideoEngineLog.d(TAG, "[downloader] key or urls is invalid.");
        return null;
    }
}
