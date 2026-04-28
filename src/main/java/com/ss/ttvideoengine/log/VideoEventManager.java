package com.ss.ttvideoengine.log;

import android.content.Context;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public enum VideoEventManager {
    instance;

    public static final int LOGGER_VERSION_NEW = 2;
    public static final int LOGGER_VERSION_OLD = 1;
    private static final int MAX_LOG_LINE_LENGTH = 3900;
    private static final String TAG = "VideoEventManager";
    private Context mContext;
    private VideoEventEngineUploader mEngineUploader;
    private IVideoEventUploader mUploader;
    private VideoEventListener mListener = null;
    private JSONArray mJsonArray = new JSONArray();
    private JSONArray mJsonArrayV2 = new JSONArray();
    private int mLoggerVersion = 2;

    VideoEventManager() {
    }

    public static void showEvent(JSONObject jSONObject) {
        if (((TTVideoEngineLog.getLogNotifyLevel() >> 1) & 1) == 1 || ((TTVideoEngineLog.getLogTurnOn() >> 1) & 1) == 1) {
            try {
                showLongLog(jSONObject.toString());
            } catch (ConcurrentModificationException e2) {
                TTVideoEngineLog.e(TAG, e2.toString());
            }
        }
    }

    private static void showLongLog(String str) {
        if (str != null) {
            int length = str.length();
            int iMin = MAX_LOG_LINE_LENGTH;
            if (length > MAX_LOG_LINE_LENGTH) {
                int length2 = str.length();
                int i7 = 0;
                while (iMin < length2) {
                    TTVideoEngineLog.d(TAG, str.substring(i7, iMin));
                    i7 += MAX_LOG_LINE_LENGTH;
                    iMin = Math.min(iMin + MAX_LOG_LINE_LENGTH, length2);
                }
                TTVideoEngineLog.d(TAG, str.substring(i7, iMin));
                return;
            }
        }
        TTVideoEngineLog.d(TAG, str);
    }

    public void addEvent(boolean z3, JSONObject jSONObject) {
        synchronized (VideoEventManager.class) {
            try {
                if (jSONObject == null) {
                    return;
                }
                TTVideoEngineLog.d(TAG, "addEvent  uploadLog = " + z3);
                VideoEventEngineUploader videoEventEngineUploader = this.mEngineUploader;
                if (videoEventEngineUploader != null) {
                    videoEventEngineUploader.onEvent("video_playq", jSONObject);
                } else {
                    IVideoEventUploader iVideoEventUploader = this.mUploader;
                    if (iVideoEventUploader == null || !z3) {
                        if (this.mListener != null) {
                            this.mJsonArray.put(jSONObject);
                            this.mListener.onEvent();
                        } else {
                            TTVideoEngineLog.e(TAG, "no listener set");
                        }
                        EngineThreadPool.addExecuteTask(new b(jSONObject, 3));
                    } else {
                        iVideoEventUploader.onUplaod("video_playq", jSONObject);
                        EngineThreadPool.addExecuteTask(new b(jSONObject, 2));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addEventV2(boolean z3, JSONObject jSONObject, String str) {
        synchronized (VideoEventManager.class) {
            try {
                if (jSONObject == null) {
                    return;
                }
                TTVideoEngineLog.d(TAG, "addEventV2  uploadLog = " + z3 + ", listener:" + this.mListener + ", uploader:" + this.mUploader);
                VideoEventEngineUploader videoEventEngineUploader = this.mEngineUploader;
                if (videoEventEngineUploader != null) {
                    videoEventEngineUploader.onEventV2(str, jSONObject);
                } else {
                    IVideoEventUploader iVideoEventUploader = this.mUploader;
                    if (iVideoEventUploader == null || !z3) {
                        if (this.mListener != null) {
                            this.mJsonArrayV2.put(jSONObject);
                            this.mListener.onEventV2(str);
                        } else {
                            TTVideoEngineLog.e(TAG, "no listener set");
                        }
                        EngineThreadPool.addExecuteTask(new b(jSONObject, 1));
                    } else {
                        iVideoEventUploader.onUplaod(str, jSONObject);
                        EngineThreadPool.addExecuteTask(new b(jSONObject, 0));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getLoggerVersion() {
        TTVideoEngineLog.e(TAG, "getLoggerVersion: " + this.mLoggerVersion);
        return this.mLoggerVersion;
    }

    public synchronized JSONArray popAllEvents() {
        JSONArray jSONArray;
        jSONArray = this.mJsonArray;
        this.mJsonArray = new JSONArray();
        return jSONArray;
    }

    public JSONArray popAllEventsV2() {
        JSONArray jSONArray = this.mJsonArrayV2;
        synchronized (VideoEventManager.class) {
            this.mJsonArrayV2 = new JSONArray();
        }
        return jSONArray;
    }

    public void setContext(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public synchronized void setEngineUploader(VideoEventEngineUploader videoEventEngineUploader) {
        this.mEngineUploader = videoEventEngineUploader;
    }

    public void setListener(VideoEventListener videoEventListener) {
        this.mListener = videoEventListener;
    }

    public void setLoggerVersion(int i7) {
        TTVideoEngineLog.e(TAG, "setLoggerVersion: " + i7);
        if (i7 == 1 || i7 == 2) {
            this.mLoggerVersion = i7;
        }
    }

    public void setUploader(IVideoEventUploader iVideoEventUploader) {
        this.mUploader = iVideoEventUploader;
    }
}
