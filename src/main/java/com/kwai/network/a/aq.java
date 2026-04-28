package com.kwai.network.a;

import com.kwai.network.library.crash.model.message.AnrReason;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class aq implements v7<AnrReason> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        AnrReason anrReason = (AnrReason) u7Var;
        if (jSONObject == null) {
            return;
        }
        anrReason.f24035a = jSONObject.optString("mTag");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(anrReason.f24035a)) {
            anrReason.f24035a = "";
        }
        anrReason.f24036b = jSONObject.optString("mShortMsg");
        if (obj.toString().equals(anrReason.f24036b)) {
            anrReason.f24036b = "";
        }
        anrReason.f24037c = jSONObject.optString("mLongMsg");
        if (obj.toString().equals(anrReason.f24037c)) {
            anrReason.f24037c = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        AnrReason anrReason = (AnrReason) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = anrReason.f24035a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "mTag", anrReason.f24035a);
        }
        String str2 = anrReason.f24036b;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "mShortMsg", anrReason.f24036b);
        }
        String str3 = anrReason.f24037c;
        if (str3 != null && !str3.equals("")) {
            C3139f.a(jSONObject, "mLongMsg", anrReason.f24037c);
        }
        return jSONObject;
    }
}
