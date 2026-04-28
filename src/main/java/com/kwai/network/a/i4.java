package com.kwai.network.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i4 f22338a = new i4();

    public final void a(String str, Long l9, String str2, boolean z3, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("success", z3 ? 1 : 0);
        jSONObject.put("msg", str3);
        jSONObject.put("riaid_id", str2);
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, l9);
        a("alliance_page_show_finish", jSONObject);
    }

    public final void b(String str, JSONObject jSONObject) {
        ((d9) c9.f21863c).b(str, jSONObject);
    }

    public final void a(String str, Long l9, boolean z3, boolean z7, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("success", z3 ? 1 : 0);
        jSONObject.put("has_riaid", z7 ? 1 : 0);
        jSONObject.put("msg", str2);
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, l9);
        a("alliance_request_finish", jSONObject);
        if (!z3 || z7) {
            return;
        }
        b("alliance_riaid_empty", jSONObject);
    }

    public final void a(String str, JSONObject jSONObject) {
        ((d9) c9.f21863c).a(str, jSONObject);
    }
}
