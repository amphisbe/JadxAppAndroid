package com.bytedance.bdtracker;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17697i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f17702p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f17703q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17704r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17705s;

    @Override // com.bytedance.bdtracker.p
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.f17690b);
        jSONObject.put("utm_campaign", this.f17691c);
        jSONObject.put("utm_source", this.f17692d);
        jSONObject.put("utm_medium", this.f17693e);
        jSONObject.put("utm_content", this.f17694f);
        jSONObject.put("utm_term", this.f17695g);
        jSONObject.put("tr_shareuser", this.f17696h);
        jSONObject.put("tr_admaster", this.f17697i);
        jSONObject.put("tr_param1", this.j);
        jSONObject.put("tr_param2", this.k);
        jSONObject.put("tr_param3", this.f17698l);
        jSONObject.put("tr_param4", this.f17699m);
        jSONObject.put("tr_dp", this.f17703q);
        jSONObject.put("is_retargeting", this.f17700n);
        jSONObject.put("reengagement_window", this.f17701o);
        jSONObject.put("reengagement_time", this.f17702p);
        jSONObject.put("deeplink_value", this.f17704r);
        jSONObject.put(BidResponsed.KEY_TOKEN, this.f17705s);
        return jSONObject;
    }

    @Override // com.bytedance.bdtracker.p
    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17690b = jSONObject.optString("name", null);
            this.f17691c = jSONObject.optString("utm_campaign", null);
            this.f17692d = jSONObject.optString("utm_source", null);
            this.f17693e = jSONObject.optString("utm_medium", null);
            this.f17694f = jSONObject.optString("utm_content", null);
            this.f17695g = jSONObject.optString("utm_term", null);
            this.f17696h = jSONObject.optString("tr_shareuser", null);
            this.f17697i = jSONObject.optString("tr_admaster", null);
            this.j = jSONObject.optString("tr_param1", null);
            this.k = jSONObject.optString("tr_param2", null);
            this.f17698l = jSONObject.optString("tr_param3", null);
            this.f17699m = jSONObject.optString("tr_param4", null);
            this.f17700n = jSONObject.optBoolean("is_retargeting");
            this.f17701o = jSONObject.optInt("reengagement_window");
            this.f17702p = jSONObject.optLong("reengagement_time");
            this.f17703q = jSONObject.optString("tr_dp", null);
            this.f17704r = jSONObject.optString("deeplink_value", null);
            this.f17705s = jSONObject.optString(BidResponsed.KEY_TOKEN, null);
        }
    }
}
