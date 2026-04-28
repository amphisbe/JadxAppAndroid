package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogUploadTokenResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class rq implements v7<LogUploadTokenResponse> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        LogUploadTokenResponse logUploadTokenResponse = (LogUploadTokenResponse) u7Var;
        if (jSONObject == null) {
            return;
        }
        logUploadTokenResponse.f24148a = jSONObject.optString("uploadToken");
        if (JSONObject.NULL.toString().equals(logUploadTokenResponse.f24148a)) {
            logUploadTokenResponse.f24148a = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        LogUploadTokenResponse logUploadTokenResponse = (LogUploadTokenResponse) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logUploadTokenResponse.f24148a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "uploadToken", logUploadTokenResponse.f24148a);
        }
        return jSONObject;
    }
}
