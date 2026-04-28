package com.mbridge.msdk.splash.common;

import android.content.Context;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.am;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f27651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f27654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f27655i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f27656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f27657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f27658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f27659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f27660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f27661q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27649c = "android";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f27647a = l0.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f27648b = l0.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f27650d = f.d();

    public a(Context context) {
        int iS = l0.s(context);
        this.f27651e = String.valueOf(iS);
        this.f27652f = l0.a(context, iS);
        this.f27653g = l0.l(context);
        this.f27654h = com.mbridge.msdk.foundation.controller.c.m().c();
        this.f27655i = com.mbridge.msdk.foundation.controller.c.m().b();
        this.j = String.valueOf(u0.g(context));
        this.k = String.valueOf(u0.f(context));
        this.f27657m = String.valueOf(u0.d(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f27656l = "landscape";
        } else {
            this.f27656l = "portrait";
        }
        this.f27658n = l0.u();
        this.f27659o = f.e();
        this.f27660p = f.a();
        this.f27661q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f27647a);
                jSONObject.put("system_version", this.f27648b);
                jSONObject.put("network_type", this.f27651e);
                jSONObject.put("network_type_str", this.f27652f);
                jSONObject.put("device_ua", this.f27653g);
                jSONObject.put("has_wx", l0.D(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("integrated_wx", l0.D());
                jSONObject.put("mnc", l0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("mcc", l0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("adid_limit", this.f27660p);
                jSONObject.put("adid_limit_dev", this.f27661q);
            }
            jSONObject.put("plantform", this.f27649c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f27650d);
                jSONObject.put("az_aid_info", this.f27659o);
            }
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.f27654h);
            jSONObject.put("appId", this.f27655i);
            jSONObject.put("screen_width", this.j);
            jSONObject.put("screen_height", this.k);
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, this.f27656l);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.f27657m);
            if (l0.y() != 0) {
                jSONObject.put(am.f21052a, l0.y());
            }
            jSONObject.put("f", this.f27658n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            p0.b("BaseDeviceInfo", e2.getMessage());
        }
        return jSONObject;
    }
}
