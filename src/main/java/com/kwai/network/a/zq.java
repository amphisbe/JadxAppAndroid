package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.VersionRule;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class zq implements v7<VersionRule> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        VersionRule versionRule = (VersionRule) u7Var;
        if (jSONObject == null) {
            return;
        }
        versionRule.f24139a = jSONObject.optString("lowerLimit");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(versionRule.f24139a)) {
            versionRule.f24139a = "";
        }
        versionRule.f24140b = jSONObject.optString("upperLimit");
        if (obj.toString().equals(versionRule.f24140b)) {
            versionRule.f24140b = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        VersionRule versionRule = (VersionRule) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = versionRule.f24139a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "lowerLimit", versionRule.f24139a);
        }
        String str2 = versionRule.f24140b;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "upperLimit", versionRule.f24140b);
        }
        return jSONObject;
    }
}
