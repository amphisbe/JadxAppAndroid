package com.kwai.network.a;

import com.kwai.network.library.crash.CrashUploadRateConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class fq implements v7<CrashUploadRateConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        CrashUploadRateConfig crashUploadRateConfig = (CrashUploadRateConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        crashUploadRateConfig.f23999a = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appIdList");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                crashUploadRateConfig.f23999a.add((String) jSONArrayOptJSONArray.opt(i7));
            }
        }
        crashUploadRateConfig.f24000b = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkVersionList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                crashUploadRateConfig.f24000b.add((String) jSONArrayOptJSONArray2.opt(i9));
            }
        }
        crashUploadRateConfig.f24001c = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("stacktraceList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray3.length(); i10++) {
                crashUploadRateConfig.f24001c.add((String) jSONArrayOptJSONArray3.opt(i10));
            }
        }
        crashUploadRateConfig.f24002d = jSONObject.optDouble("crashUploadRate", new Double("1.0").doubleValue());
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        CrashUploadRateConfig crashUploadRateConfig = (CrashUploadRateConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "appIdList", (List<?>) crashUploadRateConfig.f23999a);
        C3139f.a(jSONObject, "sdkVersionList", (List<?>) crashUploadRateConfig.f24000b);
        C3139f.a(jSONObject, "stacktraceList", (List<?>) crashUploadRateConfig.f24001c);
        C3139f.a(jSONObject, "crashUploadRate", crashUploadRateConfig.f24002d);
        return jSONObject;
    }
}
