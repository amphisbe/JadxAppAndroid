package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nq implements v7<ObiwanConfig.LogConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig.LogConfig logConfig = (ObiwanConfig.LogConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        logConfig.f24155a = jSONObject.optInt("retryCount");
        logConfig.f24156b = jSONObject.optInt("retryDelay");
        logConfig.f24157c = jSONObject.optInt("timeout");
        logConfig.f24158d = jSONObject.optInt("checkInterval");
        logConfig.f24159e = jSONObject.optInt("maxUploadFileSize");
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig.LogConfig logConfig = (ObiwanConfig.LogConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i7 = logConfig.f24155a;
        if (i7 != 0) {
            C3139f.a(jSONObject, "retryCount", i7);
        }
        int i9 = logConfig.f24156b;
        if (i9 != 0) {
            C3139f.a(jSONObject, "retryDelay", i9);
        }
        int i10 = logConfig.f24157c;
        if (i10 != 0) {
            C3139f.a(jSONObject, "timeout", i10);
        }
        int i11 = logConfig.f24158d;
        if (i11 != 0) {
            C3139f.a(jSONObject, "checkInterval", i11);
        }
        int i12 = logConfig.f24159e;
        if (i12 != 0) {
            C3139f.a(jSONObject, "maxUploadFileSize", i12);
        }
        return jSONObject;
    }
}
