package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogStartResponse;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qq implements v7<LogStartResponse> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        LogStartResponse logStartResponse = (LogStartResponse) u7Var;
        if (jSONObject == null) {
            return;
        }
        logStartResponse.f24143a = jSONObject.optBoolean("allow");
        logStartResponse.f24144b = jSONObject.optString(GearStrategyConsts.EV_EXTRA_INFO);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(logStartResponse.f24144b)) {
            logStartResponse.f24144b = "";
        }
        logStartResponse.f24145c = jSONObject.optString("tokenId");
        if (obj.toString().equals(logStartResponse.f24145c)) {
            logStartResponse.f24145c = "";
        }
        logStartResponse.f24146d = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appEndpointList");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                logStartResponse.f24146d.add((String) jSONArrayOptJSONArray.opt(i7));
            }
        }
        logStartResponse.f24147e = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("httpEndpointList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                logStartResponse.f24147e.add((String) jSONArrayOptJSONArray2.opt(i9));
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        LogStartResponse logStartResponse = (LogStartResponse) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z3 = logStartResponse.f24143a;
        if (z3) {
            C3139f.a(jSONObject, "allow", z3);
        }
        String str = logStartResponse.f24144b;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, GearStrategyConsts.EV_EXTRA_INFO, logStartResponse.f24144b);
        }
        String str2 = logStartResponse.f24145c;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "tokenId", logStartResponse.f24145c);
        }
        C3139f.a(jSONObject, "appEndpointList", (List<?>) logStartResponse.f24146d);
        C3139f.a(jSONObject, "httpEndpointList", (List<?>) logStartResponse.f24147e);
        return jSONObject;
    }
}
