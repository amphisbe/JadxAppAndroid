package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.am;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25867h;
    public String j;
    public String k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f25871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f25872o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f25873p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f25875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f25876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f25877t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f25879v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f25874q = "android";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25868i = l0.t();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f25878u = l0.q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f25869l = f.d();

    public d(Context context) {
        int iS = l0.s(context);
        this.f25871n = String.valueOf(iS);
        this.f25872o = l0.a(context, iS);
        this.j = l0.l(context);
        this.f25864e = com.mbridge.msdk.foundation.controller.c.m().c();
        this.f25863d = com.mbridge.msdk.foundation.controller.c.m().b();
        this.f25877t = String.valueOf(u0.g(context));
        this.f25876s = String.valueOf(u0.f(context));
        this.f25875r = String.valueOf(u0.d(context));
        this.f25879v = com.mbridge.msdk.foundation.controller.c.m().j().toString();
        this.f25866g = l0.s();
        this.f25870m = u0.a();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f25873p = "landscape";
        } else {
            this.f25873p = "portrait";
        }
        this.f25865f = com.mbridge.msdk.foundation.same.a.f25472V;
        this.f25867h = com.mbridge.msdk.foundation.same.a.f25481g;
        this.k = l0.u();
        this.f25862c = f.e();
        this.f25860a = f.a();
        this.f25861b = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f25868i);
                jSONObject.put("system_version", this.f25878u);
                jSONObject.put("network_type", this.f25871n);
                jSONObject.put("network_type_str", this.f25872o);
                jSONObject.put("device_ua", this.j);
                jSONObject.put("has_wx", l0.D(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("integrated_wx", l0.D());
                jSONObject.put("opensdk_ver", l0.B() + "");
                jSONObject.put("wx_api_ver", l0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
                jSONObject.put("brand", this.f25866g);
                jSONObject.put("mnc", l0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("mcc", l0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("adid_limit", this.f25860a);
                jSONObject.put("adid_limit_dev", this.f25861b);
            }
            jSONObject.put("plantform", this.f25874q);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f25869l);
                jSONObject.put("az_aid_info", this.f25862c);
            }
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.f25864e);
            jSONObject.put("appId", this.f25863d);
            jSONObject.put("screen_width", this.f25877t);
            jSONObject.put("screen_height", this.f25876s);
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, this.f25873p);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.f25875r);
            jSONObject.put("b", this.f25865f);
            jSONObject.put(com.kuaishou.weapon.p0.t.j, this.f25867h);
            jSONObject.put("web_env", this.f25879v);
            jSONObject.put("f", this.k);
            jSONObject.put("misk_spt", this.f25870m);
            if (l0.y() != 0) {
                jSONObject.put(am.f21052a, l0.y());
            }
            jSONObject.put(com.mbridge.msdk.foundation.same.net.wrapper.e.f25662f, com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adid_limit", this.f25860a);
                jSONObject2.put("adid_limit_dev", this.f25861b);
                jSONObject.put("dvi", j0.b(jSONObject2.toString()));
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
