package com.bytedance.bdtracker;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17730i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f17734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f17735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f17736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17738s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17739t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17740u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f17741v;

    @Override // com.bytedance.bdtracker.p
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BidResponsed.KEY_TOKEN, this.f17734o);
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f17723b);
        jSONObject.put("os", this.f17731l);
        jSONObject.put("bd_did", this.f17724c);
        jSONObject.put("ssid", this.f17725d);
        jSONObject.put("user_unique_id", this.f17726e);
        jSONObject.put("androidid", this.f17729h);
        jSONObject.put("imei", this.f17730i);
        jSONObject.put("oaid", this.j);
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, this.f17732m);
        jSONObject.put("device_model", this.f17733n);
        jSONObject.put("google_aid", this.k);
        jSONObject.put("click_time", this.f17735p);
        jSONObject.put("tr_shareuser", this.f17736q);
        jSONObject.put("tr_admaster", this.f17737r);
        jSONObject.put("tr_param1", this.f17738s);
        jSONObject.put("tr_param2", this.f17739t);
        jSONObject.put("tr_param3", this.f17740u);
        jSONObject.put("tr_param4", this.f17741v);
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_ABVERSION, this.f17727f);
        jSONObject.put("tr_web_ssid", this.f17728g);
        return jSONObject;
    }

    public final void b(String str) {
        this.f17724c = str;
    }

    public final String c() {
        return this.f17727f;
    }

    public final String d() {
        return this.f17734o;
    }

    public final String e() {
        return this.f17728g;
    }

    public final void a(String str) {
        this.f17723b = str;
    }

    public final void c(String str) {
        this.f17725d = str;
    }

    public final void d(String str) {
        this.f17726e = str;
    }

    @Override // com.bytedance.bdtracker.p
    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17734o = jSONObject.optString("tr_token", null);
            this.f17723b = jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_APPID, null);
            this.f17731l = jSONObject.optString("os", null);
            this.f17724c = jSONObject.optString("bd_did", null);
            this.f17725d = jSONObject.optString("ssid", null);
            this.f17726e = jSONObject.optString("user_unique_id", null);
            this.f17729h = jSONObject.optString("androidid", null);
            this.f17730i = jSONObject.optString("imei", null);
            this.j = jSONObject.optString("oaid", null);
            this.f17732m = jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, null);
            this.f17733n = jSONObject.optString("device_model", null);
            this.k = jSONObject.optString("google_aid", null);
            this.f17735p = Integer.valueOf(jSONObject.optInt("click_time"));
            this.f17736q = jSONObject.optString("tr_shareuser", null);
            this.f17737r = jSONObject.optString("tr_admaster", null);
            this.f17738s = jSONObject.optString("tr_param1", null);
            this.f17739t = jSONObject.optString("tr_param2", null);
            this.f17740u = jSONObject.optString("tr_param3", null);
            this.f17741v = jSONObject.optString("tr_param4", null);
            this.f17727f = jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_ABVERSION, null);
            this.f17728g = jSONObject.optString("tr_web_ssid", null);
        }
    }
}
