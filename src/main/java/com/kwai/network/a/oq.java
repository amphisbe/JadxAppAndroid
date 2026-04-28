package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogEndResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq implements v7<LogEndResponse> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        LogEndResponse logEndResponse = (LogEndResponse) u7Var;
        if (jSONObject == null) {
            return;
        }
        logEndResponse.f24141a = jSONObject.optString("mFileDownloadUrl");
        if (JSONObject.NULL.toString().equals(logEndResponse.f24141a)) {
            logEndResponse.f24141a = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        LogEndResponse logEndResponse = (LogEndResponse) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logEndResponse.f24141a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "mFileDownloadUrl", logEndResponse.f24141a);
        }
        return jSONObject;
    }
}
