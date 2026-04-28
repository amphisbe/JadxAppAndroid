package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class uq implements v7<ReportCheckDataRule> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) u7Var;
        if (jSONObject == null) {
            return;
        }
        reportCheckDataRule.f24135a = jSONObject.optString("conditionScript");
        if (JSONObject.NULL.toString().equals(reportCheckDataRule.f24135a)) {
            reportCheckDataRule.f24135a = "";
        }
        reportCheckDataRule.f24136b = jSONObject.optDouble("checkRate", new Double("1.0").doubleValue());
        reportCheckDataRule.f24137c = jSONObject.optBoolean("ignore", new Boolean("false").booleanValue());
        VersionRule versionRule = new VersionRule();
        reportCheckDataRule.f24138d = versionRule;
        versionRule.parseJson(jSONObject.optJSONObject("versionRule"));
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = reportCheckDataRule.f24135a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "conditionScript", reportCheckDataRule.f24135a);
        }
        C3139f.a(jSONObject, "checkRate", reportCheckDataRule.f24136b);
        C3139f.a(jSONObject, "ignore", reportCheckDataRule.f24137c);
        C3139f.a(jSONObject, "versionRule", (u7) reportCheckDataRule.f24138d);
        return jSONObject;
    }
}
