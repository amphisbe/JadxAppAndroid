package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.kuaishou.weapon.p0.am;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.s0;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    public static void a(e eVar, Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", l0.C() + "");
            eVar.a("has_wx", l0.D(context) + "");
            eVar.a("integrated_wx", l0.D() + "");
            eVar.a("opensdk_ver", l0.B() + "");
            eVar.a("wx_api_ver", l0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
            eVar.a("mnc", l0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a("mcc", l0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String strJ = l0.j();
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a("hardware", strJ);
            }
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().d() == 1) {
                eVar.a("dnt", "1");
            }
            eVar.a(e.f25662f, com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c() + "");
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + "");
            eVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? "1" : "0");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.f25660d, s0.c() + "");
            eVar.a(e.f25661e, s0.a() + "");
            eVar.a(e.j, l0.u());
        }
        eVar.a("pkg_source", l0.a(l0.t(context), context));
        if (com.mbridge.msdk.foundation.controller.c.m().j() != null) {
            eVar.a("web_env", com.mbridge.msdk.foundation.controller.c.m().j().toString());
        }
        eVar.a("http_req", "2");
        g.a(eVar, context);
        g(eVar);
    }

    public static void b(e eVar) {
        eVar.a("api_version", com.mbridge.msdk.foundation.same.a.f25478d);
    }

    public static void c(e eVar) {
        String str = com.mbridge.msdk.util.c.f29071b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        eVar.a("cronet_env", str);
    }

    public static void d(e eVar) {
        eVar.a("dyview_type", com.mbridge.msdk.foundation.same.a.f25495w);
    }

    public static void e(e eVar) {
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        if (gVarH == null) {
            gVarH = com.mbridge.msdk.setting.h.b().a();
        }
        if (gVarH.D() == 1) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e() + "");
        } else if (gVarH.E0()) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e() + "");
        }
        String strF = com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().f();
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        eVar.a("tc_string", strF);
    }

    public static void f(e eVar) {
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V)) {
                com.mbridge.msdk.foundation.same.a.f25472V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b");
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V)) {
                eVar.a("b", com.mbridge.msdk.foundation.same.a.f25472V);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                com.mbridge.msdk.foundation.same.a.f25481g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                return;
            }
            eVar.a(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
        } catch (Exception e2) {
            p0.b("CommonRequestParamsForAdd", e2.getMessage());
        }
    }

    public static void g(e eVar) {
        a(eVar, true);
        i(eVar);
        f(eVar);
        e(eVar);
        a(eVar);
        c(eVar);
        g.a(eVar);
    }

    public static void h(e eVar) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", l0.C() + "");
            eVar.a("has_wx", l0.D(com.mbridge.msdk.foundation.controller.c.m().d()) + "");
            eVar.a("integrated_wx", l0.D() + "");
            eVar.a("opensdk_ver", l0.B() + "");
            eVar.a("wx_api_ver", l0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
            eVar.a("mnc", l0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a("mcc", l0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String strJ = l0.j();
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a("hardware", strJ);
            }
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + "");
            eVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? "1" : "0");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.j, l0.u());
        }
        g.b(eVar);
        a(eVar, false);
        i(eVar);
        f(eVar);
        a(eVar);
        c(eVar);
    }

    public static void i(e eVar) {
        int iA = l0.A();
        if (iA != -1) {
            eVar.a("unknown_source", iA + "");
        }
    }

    public static void j(e eVar) {
        if (l0.y() == 0) {
            return;
        }
        eVar.a(am.f21052a, l0.y() + "");
    }

    public static void k(e eVar) {
        if (eVar != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                eVar.a("model");
                eVar.a("brand");
                eVar.a("screen_size");
                eVar.a("sub_ip");
                eVar.a("network_type");
                eVar.a("useragent");
                eVar.a("ua");
                eVar.a(MediaFormat.KEY_LANGUAGE);
                eVar.a("network_str");
                eVar.a(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION);
                eVar.a("country_code");
                eVar.a("cronet_env");
                eVar.a("adid_limit");
                eVar.a("adid_limit_dev");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                eVar.a(e.f25660d);
                eVar.a(e.f25661e);
                eVar.a("power_rate");
                eVar.a("charging");
                eVar.a("timezone");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                eVar.a("gaid");
                eVar.a("gaid2");
                eVar.a("az_aid_info");
            }
            g.c(eVar);
        }
    }

    public static void a(e eVar, boolean z3) {
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (gVarH != null) {
            if (!TextUtils.isEmpty(gVarH.a()) && z3) {
                eVar.a("a_stid", gVarH.a());
            }
            try {
                g.a(eVar, contextD, z3, gVarH);
            } catch (Exception e2) {
                p0.b("CommonRequestParamsForAdd", e2.getMessage());
            }
        }
    }

    public static void a(e eVar) {
        String strB = com.mbridge.msdk.foundation.tools.f.b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        eVar.a("az_aid_info", strB);
    }
}
