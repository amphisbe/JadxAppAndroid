package com.ss.ttvideoengine.log;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AppLogEngineUploader implements VideoEventEngineUploader {
    private static final String TAG = "AppLogEngineUploader";
    private Context mContext;

    public static class Holder {
        private static final AppLogEngineUploader instance = new AppLogEngineUploader();

        private Holder() {
        }
    }

    public static AppLogEngineUploader getInstance() {
        return Holder.instance;
    }

    @Override // com.ss.ttvideoengine.log.VideoEventEngineUploader
    public void onEvent(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.ttvideoengine.log.VideoEventEngineUploader
    public void onEventV2(String str, JSONObject jSONObject) {
    }

    public void setReportLogByEngine(boolean z3, Context context) {
    }

    private AppLogEngineUploader() {
    }
}
