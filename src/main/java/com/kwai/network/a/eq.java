package com.kwai.network.a;

import com.kwai.network.library.crash.model.CrashRation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class eq implements v7<CrashRation> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        CrashRation crashRation = (CrashRation) u7Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rationMap");
        crashRation.f24023a = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                crashRation.f24023a.put(next, Double.valueOf(jSONObjectOptJSONObject.optDouble(next)));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        CrashRation crashRation = (CrashRation) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "rationMap", (Map) crashRation.f24023a);
        return jSONObject;
    }
}
