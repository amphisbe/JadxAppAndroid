package com.ss.ttvideoengine.log;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.kwai.network.a.B;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.InputStream;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ContentDataReporter {
    private static final int MAX_RETRY_COUNT = 3;
    private static final String TAG = "ContentDataReporter";
    private static final String mAssertsFileName = "CN_content_data_transmit_url.json";
    private static volatile boolean mInit = false;
    private static String mRequestUrl;
    private static volatile int mRetryCnt;
    private boolean mCanceled;
    private Context mContext;
    private String mInitialUrl = null;
    private TTVNetClient mNetClient;

    public ContentDataReporter(Context context) {
        this.mNetClient = null;
        this.mNetClient = new TTHTTPNetwork();
        this.mContext = context;
        readRequestUrlFromAsserts();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readRequestUrlFromAsserts$0() {
        Context context = this.mContext;
        if (context != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(mAssertsFileName);
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                inputStreamOpen.close();
                JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                if (jSONObject.has("requestUrl+CN")) {
                    mRequestUrl = jSONObject.getString("requestUrl+CN");
                    mInit = true;
                }
            } catch (Exception e2) {
                synchronized (ContentDataReporter.class) {
                    mRetryCnt++;
                    TTVideoEngineLog.e(TAG, e2.toString());
                }
            }
        }
    }

    public void cancel() {
        if (this.mCanceled) {
            return;
        }
        this.mCanceled = true;
        this.mInitialUrl = null;
        this.mNetClient.cancel();
    }

    public void readRequestUrlFromAsserts() {
        if (mInit) {
            return;
        }
        synchronized (ContentDataReporter.class) {
            try {
                if (mRetryCnt >= 3) {
                    return;
                }
                EngineThreadPool.addExecuteTask(new B(this, 10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setInitialUrl(String str) {
        this.mInitialUrl = str;
    }

    public void startTask(VideoEventOnePlay videoEventOnePlay, VideoEventBase videoEventBase) {
        if (this.mCanceled) {
            TTVideoEngineLog.i(TAG, "canceled, return");
            return;
        }
        if (TextUtils.isEmpty(mRequestUrl)) {
            TTVideoEngineLog.i(TAG, "mRequestUrl is empty, return");
            return;
        }
        if (TextUtils.isEmpty(this.mInitialUrl) || videoEventOnePlay == null || videoEventBase == null) {
            TTVideoEngineLog.i(TAG, "null parameter, return");
            return;
        }
        int iIndexOf = this.mInitialUrl.indexOf("?");
        if (iIndexOf == -1) {
            TTVideoEngineLog.i(TAG, "cant find ?, return");
            return;
        }
        final String str = mRequestUrl + this.mInitialUrl.substring(iIndexOf);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_event_time", videoEventOnePlay.pt);
            long j = videoEventOnePlay.et;
            if (j <= 0) {
                j = videoEventOnePlay.lt;
            }
            jSONObject.put("end_event_time", j);
            jSONObject.put("video_duration", videoEventBase.vd);
            jSONObject.put("end_position", videoEventOnePlay.curPlayBackTime);
            jSONObject.put("duration", videoEventOnePlay.watchduration);
            jSONObject.put("custom_id", BaseAppInfo.mAppID);
            this.mNetClient.startTask(str, (Map<String, String>) null, jSONObject, 1, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.log.ContentDataReporter.1
                @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                @SuppressLint({"DefaultLocale"})
                public void onCompletion(JSONObject jSONObject2, Error error) {
                    if (ContentDataReporter.this.mCanceled) {
                        TTVideoEngineLog.i(ContentDataReporter.TAG, "canceled, return");
                        return;
                    }
                    if (jSONObject2 != null) {
                        int iOptInt = jSONObject2.optInt("ret");
                        if (iOptInt != 0) {
                            TTVideoEngineLog.i(ContentDataReporter.TAG, String.format("network error, code:%d, requestUrl:%s", Integer.valueOf(iOptInt), str));
                            return;
                        } else {
                            e.s("translate vdata to content success, req_id:", jSONObject2.optString("req_id"), ContentDataReporter.TAG);
                            return;
                        }
                    }
                    if (error != null) {
                        TTVideoEngineLog.i(ContentDataReporter.TAG, "network error:" + error.toString() + ", requestUrl:" + str);
                    }
                }
            });
        } catch (JSONException e2) {
            TTVideoEngineLog.e(TAG, "JSONObject put error:%s" + e2.toString());
        }
    }
}
