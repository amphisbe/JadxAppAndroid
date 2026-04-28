package com.ss.ttvideoengine.log;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface VideoEventEngineUploader {
    void onEvent(String str, JSONObject jSONObject);

    void onEventV2(String str, JSONObject jSONObject);
}
