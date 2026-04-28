package com.kwai.network.a;

import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gq implements v7<CustomEventRation> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        CustomEventRation customEventRation = (CustomEventRation) u7Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rationMap");
        customEventRation.f24129a = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                customEventRation.f24129a.put(next, Double.valueOf(jSONObjectOptJSONObject.optDouble(next)));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        CustomEventRation customEventRation = (CustomEventRation) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "rationMap", (Map) customEventRation.f24129a);
        return jSONObject;
    }
}
