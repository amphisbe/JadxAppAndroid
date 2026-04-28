package com.pandora.common.applog;

import org.json.JSONObject;
import z8.AbstractC4746a;

/* JADX INFO: loaded from: classes3.dex */
public interface IAppLogEngine {
    void addDataObserver(IApplogObserver iApplogObserver);

    AbstractC4746a getConfig();

    String getDeviceID();

    String getUUID();

    @Deprecated
    void onPause();

    @Deprecated
    void onResume();

    void onUpload(String str, JSONObject jSONObject);
}
