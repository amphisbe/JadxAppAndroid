package com.mbridge.msdk.advanced.common;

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
    public String f24203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24207i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f24208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f24209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f24210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f24211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f24212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f24213q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24201c = "android";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24199a = l0.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24200b = l0.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f24202d = f.d();

    public a(Context context) {
        int iS = l0.s(context);
        this.f24203e = String.valueOf(iS);
        this.f24204f = l0.a(context, iS);
        this.f24205g = l0.l(context);
        this.f24206h = com.mbridge.msdk.foundation.controller.c.m().c();
        this.f24207i = com.mbridge.msdk.foundation.controller.c.m().b();
        this.j = String.valueOf(u0.g(context));
        this.k = String.valueOf(u0.f(context));
        this.f24209m = String.valueOf(u0.d(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f24208l = "landscape";
        } else {
            this.f24208l = "portrait";
        }
        this.f24210n = l0.u();
        this.f24211o = f.e();
        this.f24212p = f.a();
        this.f24213q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f24199a);
                jSONObject.put("system_version", this.f24200b);
                jSONObject.put("network_type", this.f24203e);
                jSONObject.put("network_type_str", this.f24204f);
                jSONObject.put("device_ua", this.f24205g);
                jSONObject.put("has_wx", l0.D(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("integrated_wx", l0.D());
                jSONObject.put("opensdk_ver", l0.B() + "");
                jSONObject.put("wx_api_ver", l0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
                jSONObject.put("mnc", l0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("mcc", l0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
                jSONObject.put("adid_limit", this.f24212p);
                jSONObject.put("adid_limit_dev", this.f24213q);
            }
            jSONObject.put("plantform", this.f24201c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f24202d);
                jSONObject.put("az_aid_info", this.f24211o);
            }
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, this.f24206h);
            jSONObject.put("appId", this.f24207i);
            jSONObject.put("screen_width", this.j);
            jSONObject.put("screen_height", this.k);
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, this.f24208l);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, this.f24209m);
            if (l0.y() != 0) {
                jSONObject.put(am.f21052a, l0.y());
            }
            jSONObject.put("f", this.f24210n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e2) {
            p0.b("BaseDeviceInfo", e2.getMessage());
        }
        return jSONObject;
    }
}
