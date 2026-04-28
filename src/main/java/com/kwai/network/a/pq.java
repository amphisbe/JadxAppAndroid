package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogPrepareResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class pq implements v7<LogPrepareResponse> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        LogPrepareResponse logPrepareResponse = (LogPrepareResponse) u7Var;
        if (jSONObject == null) {
            return;
        }
        logPrepareResponse.f24142a = jSONObject.optString("taskId");
        if (JSONObject.NULL.toString().equals(logPrepareResponse.f24142a)) {
            logPrepareResponse.f24142a = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        LogPrepareResponse logPrepareResponse = (LogPrepareResponse) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logPrepareResponse.f24142a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "taskId", logPrepareResponse.f24142a);
        }
        return jSONObject;
    }
}
