package com.ss.ttvideoengine.download;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadTask {
    public static final int DOWNLOAD_TASK_STATE_CANCELING = 4;
    public static final int DOWNLOAD_TASK_STATE_COMPLETED = 5;
    public static final int DOWNLOAD_TASK_STATE_INIT = 0;
    public static final int DOWNLOAD_TASK_STATE_RUNNING = 2;
    public static final int DOWNLOAD_TASK_STATE_SUSPENDED = 3;
    public static final int DOWNLOAD_TASK_STATE_WAITING = 1;
    public static final int MESSAGE_CANCEL = 111;
    public static final int MESSAGE_FINISHED = 113;
    public static final int MESSAGE_RECEIVE_ERROR = 112;
    private static final String TAG = "TTVideoEngine.DownloadTask";
    protected boolean mFirstResumeCallback;
    protected String taskDescription = null;
    protected long taskIdentifier = -1;
    protected String taskType = "base_task";
    protected long bytesReceived = 0;
    protected long bytesExpectedToReceive = 0;
    private int state = 0;
    protected Error error = null;
    protected String availableLocalFilePath = null;
    protected ArrayList<String> mediaKeys = null;
    protected HashMap<String, List<String>> usingUrls = null;
    protected boolean finished = false;
    protected boolean canceled = false;
    protected String videoId = null;
    protected String authToken = null;
    protected Downloader downloader = null;
    protected long updateTs = 0;
    protected long updateBytesReceived = 0;
    protected HashMap<String, Long> bytesReceivedMap = null;
    protected HashMap<String, Long> bytesExpectedToReceiveMap = null;
    protected Handler mHandler = null;
    protected EncryptVersion encryptVersion = EncryptVersion.NONE;
    protected String customDir = null;
    protected MediaType mMediaType = MediaType.Unknown;

    public enum EncryptVersion {
        NONE(0),
        MDL_VERSION_1(1);

        private int version;

        EncryptVersion(int i7) {
            this.version = i7;
        }

        public int getVersion() {
            return this.version;
        }
    }

    public enum MediaType {
        Unknown,
        M3u8,
        Other
    }

    public static void putToMap(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    public boolean _shouldRetry(Error error) {
        int i7;
        return (error == null || (i7 = error.code) == -9995 || i7 == -9948 || i7 == -9949 || i7 == -9947 || i7 == -9946) ? false : true;
    }

    public void assignWithJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.taskIdentifier = jSONObject.optLong("id");
        this.taskDescription = jSONObject.optString("des");
        long jOptLong = jSONObject.optLong("res_size");
        this.bytesReceived = jOptLong;
        this.updateBytesReceived = jOptLong;
        this.bytesExpectedToReceive = jSONObject.optLong("content_size");
        this.state = jSONObject.optInt("state");
        this.error = TTHelper.errorWithJson(jSONObject.optJSONObject("error"));
        this.availableLocalFilePath = jSONObject.optString("file_path");
        this.customDir = jSONObject.optString("custom_dir");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("media_keys");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            this.mediaKeys = new ArrayList<>();
        } else {
            this.mediaKeys = new ArrayList<>();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                String strOptString = jSONArrayOptJSONArray.optString(i7);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.mediaKeys.add(strOptString);
                }
            }
        }
        this.finished = jSONObject.optBoolean(VideoEventOneOutSync.END_TYPE_FINISH);
        this.canceled = jSONObject.optBoolean("cancel");
        this.taskType = jSONObject.optString("task_type");
        this.videoId = jSONObject.optString("vid");
        this.authToken = jSONObject.optString("auth_token");
        if (jSONObject.optInt("encrypt_version", 0) == 1) {
            this.encryptVersion = EncryptVersion.MDL_VERSION_1;
        } else {
            this.encryptVersion = EncryptVersion.NONE;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bytes_rec_map");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.bytesReceivedMap.put(next, Long.valueOf(jSONObjectOptJSONObject.optLong(next)));
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bytes_expect_map");
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() <= 0) {
            return;
        }
        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            this.bytesExpectedToReceiveMap.put(next2, Long.valueOf(jSONObjectOptJSONObject2.optLong(next2)));
        }
    }

    public void downloadEnd() {
        this.error = null;
        setState(5);
        Downloader downloader = this.downloader;
        if (downloader != null) {
            downloader.completeError(this, null);
        }
    }

    @Nullable
    public String getAvailableLocalFilePath() {
        return this.availableLocalFilePath;
    }

    public long getBytesExpectedToReceive() {
        return this.bytesExpectedToReceive;
    }

    public long getBytesReceived() {
        return this.bytesReceived;
    }

    public Error getError() {
        return this.error;
    }

    public MediaType getMediaType() {
        return this.mMediaType;
    }

    public int getState() {
        return this.state;
    }

    @Nullable
    public String getTaskDescription() {
        return this.taskDescription;
    }

    public String getVideoId() {
        return null;
    }

    public void initHandle() {
        if (this.mHandler != null) {
            return;
        }
        this.mHandler = new Handler(TTHelper.getLooper()) { // from class: com.ss.ttvideoengine.download.DownloadTask.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message == null || this == null) {
                    return;
                }
                super.handleMessage(message);
                int i7 = message.what;
                if (i7 == 111) {
                    this.setState(0);
                    DownloadTask downloadTask = this;
                    Downloader downloader = downloadTask.downloader;
                    if (downloader != null) {
                        downloader.cancel(downloadTask);
                        return;
                    }
                    return;
                }
                if (i7 == 112) {
                    DownloadTask downloadTask2 = this;
                    Error error = (Error) message.obj;
                    downloadTask2.error = error;
                    if (!DownloadTask.this._shouldRetry(error)) {
                        this.setState(5);
                    }
                    DownloadTask downloadTask3 = this;
                    Downloader downloader2 = downloadTask3.downloader;
                    if (downloader2 != null) {
                        downloader2.completeError(downloadTask3, downloadTask3.error);
                        return;
                    }
                    return;
                }
                if (i7 == 113) {
                    DownloadTask downloadTask4 = this;
                    downloadTask4.error = null;
                    downloadTask4.setState(5);
                    DownloadTask downloadTask5 = this;
                    Downloader downloader3 = downloadTask5.downloader;
                    if (downloader3 != null) {
                        downloader3.completeError(downloadTask5, null);
                    }
                }
            }
        };
    }

    public void invalidateAndCancel() {
        StringBuilder sb2 = new StringBuilder("[downloader] did call invalidateAndCancel, key = ");
        ArrayList<String> arrayList = this.mediaKeys;
        e.w(sb2, arrayList != null ? arrayList.toString() : null, TAG);
        if (this.canceled) {
            TTVideoEngineLog.d(TAG, "[downloader] task did canceled, self.taskIdentifier = " + this.taskIdentifier);
        } else {
            this.canceled = true;
            this.finished = false;
            setState(4);
            initHandle();
            final ArrayList<String> arrayList2 = this.mediaKeys;
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.download.DownloadTask.1
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList3 = arrayList2;
                    if (arrayList3 != null && arrayList3.size() > 0) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            String str = (String) arrayList2.get(i7);
                            DataLoaderHelper.getDataLoader().suspendedDownload(str);
                            DataLoaderHelper.getDataLoader().removeDownloadFile(str);
                        }
                    }
                    Handler handler = DownloadTask.this.mHandler;
                    if (handler != null) {
                        handler.sendMessage(Message.obtain(handler, 111));
                    }
                }
            });
        }
    }

    public JSONObject jsonObject() {
        return new JSONObject(mapInfo());
    }

    public Map mapInfo() {
        HashMap map = new HashMap();
        putToMap(map, "id", this.taskIdentifier);
        putToMap(map, "des", this.taskDescription);
        putToMap(map, "res_size", this.bytesReceived);
        putToMap(map, "content_size", this.bytesExpectedToReceive);
        putToMap((Map) map, "state", this.state);
        Error error = this.error;
        if (error != null) {
            putToMap(map, "error", error.toMap());
        }
        putToMap(map, "file_path", this.availableLocalFilePath);
        putToMap(map, "media_keys", this.mediaKeys);
        putToMap(map, "use_urls", this.usingUrls);
        putToMap(map, VideoEventOneOutSync.END_TYPE_FINISH, this.finished);
        putToMap(map, "cancel", this.canceled);
        putToMap(map, "task_type", this.taskType);
        putToMap(map, "vid", this.videoId);
        putToMap(map, "auth_token", this.authToken);
        putToMap(map, "bytes_rec_map", this.bytesReceivedMap);
        putToMap(map, "bytes_expect_map", this.bytesExpectedToReceiveMap);
        putToMap((Map) map, "encrypt_version", this.encryptVersion.getVersion());
        if (!TextUtils.isEmpty(this.customDir)) {
            putToMap(map, "custom_dir", this.customDir);
        }
        return map;
    }

    public void receiveError(Error error) {
        initHandle();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendMessage(Message.obtain(handler, 112, error));
        }
    }

    public void resume() {
        initHandle();
        this.error = null;
        this.finished = false;
        this.updateTs = System.currentTimeMillis();
    }

    public void setCustomDir(String str) {
        if (TextUtils.isEmpty(this.customDir)) {
            this.customDir = str;
        }
    }

    @Nullable
    public void setDownloader(Downloader downloader) {
        this.downloader = downloader;
    }

    public void setState(int i7) {
        if (i7 != this.state) {
            this.state = i7;
            StringBuilder sbQ = AbstractC3879d.q(i7, "[downloader] state did changed. state = ", " key = ");
            ArrayList<String> arrayList = this.mediaKeys;
            e.w(sbQ, arrayList != null ? arrayList.toString() : null, TAG);
            Downloader downloader = this.downloader;
            if (downloader == null || downloader.getListener() == null) {
                return;
            }
            e.p(i7, "[downloader] state did changed. and notify downloader state = ", TAG);
            this.downloader.getListener().downloaderStateChanged(this.downloader, this, i7);
        }
    }

    public void setTaskDescription(String str) {
        this.taskDescription = str;
    }

    public void setupBaseFiled() {
        this.taskIdentifier = -1L;
        this.taskType = "base_task";
        this.bytesReceived = 0L;
        this.bytesExpectedToReceive = 0L;
        this.state = 0;
        this.error = null;
        this.availableLocalFilePath = null;
        this.mediaKeys = new ArrayList<>();
        this.usingUrls = null;
        this.finished = false;
        this.videoId = null;
        this.updateTs = 0L;
        this.bytesReceivedMap = new HashMap<>();
        this.bytesExpectedToReceiveMap = new HashMap<>();
    }

    public void suspend() {
        setState(3);
    }

    @NonNull
    public String toString() {
        return super.toString() + "   id = " + this.taskIdentifier + ", state = " + this.state + ",  videoId " + this.videoId;
    }

    public static void putToMap(Map map, String str, int i7) {
        map.put(str, Integer.valueOf(i7));
    }

    public static void putToMap(Map map, String str, long j) {
        map.put(str, Long.valueOf(j));
    }

    public static void putToMap(Map map, String str, boolean z3) {
        map.put(str, Boolean.valueOf(z3));
    }

    public static void putToMap(Map map, String str, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        map.put(str, map2);
    }

    public static void putToMap(Map map, String str, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        map.put(str, arrayList);
    }
}
