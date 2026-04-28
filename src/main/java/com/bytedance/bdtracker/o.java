package com.bytedance.bdtracker;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.net.DNSParser;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17832i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17834m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17835n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f17836o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f17837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f17838q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17839r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17840s;

    @Override // com.bytedance.bdtracker.p
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f17825b);
        jSONObject.put("device_id", this.f17826c);
        jSONObject.put("bd_did", this.f17827d);
        jSONObject.put("install_id", this.f17828e);
        jSONObject.put("os", this.f17829f);
        jSONObject.put("caid", this.f17830g);
        jSONObject.put("androidid", this.f17833l);
        jSONObject.put("imei", this.f17834m);
        jSONObject.put("oaid", this.f17835n);
        jSONObject.put("google_aid", this.f17836o);
        jSONObject.put(DNSParser.DNS_RESULT_IP, this.f17837p);
        jSONObject.put("ua", this.f17838q);
        jSONObject.put("device_model", this.f17839r);
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, this.f17840s);
        jSONObject.put("is_new_user", this.f17831h);
        jSONObject.put("exist_app_cache", this.f17832i);
        jSONObject.put("app_version", this.j);
        jSONObject.put("channel", this.k);
        return jSONObject;
    }

    @Override // com.bytedance.bdtracker.p
    public void a(JSONObject jSONObject) {
    }
}
