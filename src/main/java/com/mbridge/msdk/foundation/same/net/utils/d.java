package com.mbridge.msdk.foundation.same.net.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.tracker.network.toolbox.i;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.u;
import com.mbridge.msdk.tracker.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f25602A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f25603B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f25604C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f25605D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f25606E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f25607F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private String f25608G;
    public String H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f25609I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f25610J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f25611K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f25612L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f25613M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private String f25614N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public String f25615O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f25616P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f25617Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public String f25618R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private String f25619S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f25620T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f25621U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private String f25622V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f25623W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f25624X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private String f25625Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f25626Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25627a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f25628a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25629b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f25630b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25631c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f25632c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25633d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f25634d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25635e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f25636e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25637f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f25638f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25641i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f25642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f25643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f25647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f25648r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f25649s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25650t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<String> f25651u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f25652v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25653w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<String> f25654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f25655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f25656z;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f25657a = new d();
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    private void b() {
        this.f25613M = this.f25637f + this.f25612L;
    }

    private void c() {
        this.f25602A = this.f25655y + this.f25656z;
        this.H = this.f25655y + this.f25608G;
        i.b().f(this.f25655y);
    }

    public static d h() {
        return b.f25657a;
    }

    public void d(int i7) {
        this.f25638f0 = i7;
    }

    public void e() {
        this.f25617Q = this.f25641i + this.f25616P;
        this.f25604C = this.f25641i + this.f25603B;
        this.f25620T = this.f25641i + this.f25619S;
        this.f25610J = this.f25641i + this.f25609I;
        this.f25623W = this.f25641i + this.f25622V;
    }

    public void f() {
        this.f25618R = this.f25643m + this.f25616P;
        this.f25605D = this.f25643m + this.f25603B;
        this.f25621U = this.f25643m + this.f25619S;
        this.f25611K = this.f25643m + this.f25609I;
        this.f25624X = this.f25643m + this.f25622V;
    }

    public boolean g() {
        try {
            if (this.f25649s) {
                ArrayList<String> arrayList = this.f25654x;
                if (arrayList != null && this.f25653w <= arrayList.size() - 1) {
                    if (!a(this.f25654x.get(this.f25653w))) {
                        this.f25643m = this.f25654x.get(this.f25653w);
                        f();
                    }
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.f25651u;
                if (arrayList2 != null && this.f25652v <= arrayList2.size() - 1) {
                    this.f25641i = this.f25651u.get(this.f25652v);
                    e();
                    return true;
                }
            }
            if (this.f25648r) {
                this.f25652v = 0;
                this.f25653w = 0;
            }
            return false;
        } catch (Throwable th) {
            p0.a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    public int i() {
        return this.f25638f0;
    }

    public void j() {
        HashMap<String, String> mapC;
        g gVarH = N.h(h.b());
        if (gVarH != null) {
            com.mbridge.msdk.setting.a aVarJ = gVarH.j();
            if (aVarJ != null) {
                this.f25642l = aVarJ.f();
                this.f25646p = aVarJ.g();
                this.f25640h = aVarJ.e();
                a();
            }
            com.mbridge.msdk.setting.d dVarY = gVarH.y();
            if (dVarY != null) {
                this.k = dVarY.d();
                this.f25645o = dVarY.e();
                this.f25637f = dVarY.c();
                b();
                a(gVarH);
            }
            this.f25649s = gVarH.n0() == 2;
            this.f25650t = gVarH.n0();
            a(!gVarH.b(2));
            if (gVarH.C() != null && gVarH.C().size() > 0 && (mapC = gVarH.C()) != null && mapC.size() > 0) {
                if (mapC.containsKey(t.f21486c) && !TextUtils.isEmpty(mapC.get(t.f21486c)) && a(mapC.get(t.f21486c))) {
                    this.f25635e = mapC.get(t.f21486c);
                    d();
                }
                if (mapC.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(mapC.get(CampaignEx.JSON_KEY_HB)) && a(mapC.get(CampaignEx.JSON_KEY_HB))) {
                    this.f25655y = mapC.get(CampaignEx.JSON_KEY_HB);
                    c();
                }
                if (mapC.containsKey("lg") && !TextUtils.isEmpty(mapC.get("lg"))) {
                    String str = mapC.get("lg");
                    if (a(str)) {
                        this.f25633d = str;
                    } else {
                        this.j = str;
                    }
                }
                if (mapC.containsKey("lgt") && !TextUtils.isEmpty(mapC.get("lgt"))) {
                    String str2 = mapC.get("lgt");
                    if (a(str2)) {
                        String strB = b(str2);
                        if (!TextUtils.isEmpty(strB)) {
                            this.j = strB;
                        }
                    } else {
                        this.j = str2;
                    }
                }
            }
            String strU = gVarH.u();
            if (!TextUtils.isEmpty(strU)) {
                this.f25641i = strU;
                e();
                this.f25651u.add(0, strU);
            }
            String strV = gVarH.v();
            if (TextUtils.isEmpty(strV)) {
                return;
            }
            this.f25643m = strV;
            f();
            this.f25654x.add(0, strV);
        }
    }

    private d() {
        this.f25627a = "RequestUrlUtil";
        this.f25629b = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f25631c = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.f25633d = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f25635e = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f25637f = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f25639g = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f25640h = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f25641i = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.j = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f25642l = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f25643m = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f25644n = 9377;
        this.f25645o = 9377;
        this.f25646p = 9988;
        this.f25647q = 9377;
        this.f25648r = false;
        this.f25649s = false;
        this.f25650t = 1;
        this.f25651u = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.f25652v = 0;
        this.f25653w = 0;
        this.f25654x = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
        this.f25655y = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f25656z = "/bid";
        this.f25602A = this.f25655y + this.f25656z;
        this.f25603B = "/sdk/customid";
        this.f25604C = this.f25641i + this.f25603B;
        this.f25605D = this.f25643m + this.f25603B;
        this.f25606E = "/image";
        this.f25607F = this.f25635e + this.f25606E;
        this.f25608G = "/load";
        this.H = this.f25655y + this.f25608G;
        this.f25609I = "/mapping";
        this.f25610J = this.f25641i + this.f25609I;
        this.f25611K = this.f25643m + this.f25609I;
        this.f25612L = "";
        this.f25613M = this.f25640h + this.f25612L;
        this.f25614N = "/batchPaidEvent";
        this.f25615O = this.f25640h + this.f25614N;
        this.f25616P = "/setting";
        this.f25617Q = this.f25641i + this.f25616P;
        this.f25618R = this.f25643m + this.f25616P;
        this.f25619S = "/rewardsetting";
        this.f25620T = this.f25641i + this.f25619S;
        this.f25621U = this.f25643m + this.f25619S;
        this.f25622V = "/appwall/setting";
        this.f25623W = this.f25641i + this.f25622V;
        this.f25624X = this.f25643m + this.f25622V;
        this.f25625Y = "/openapi/ad/v3";
        this.f25626Z = this.f25635e + this.f25625Y;
        this.f25628a0 = "/openapi/ad/v4";
        this.f25630b0 = this.f25635e + this.f25628a0;
        this.f25632c0 = "/openapi/ad/v5";
        this.f25634d0 = this.f25635e + this.f25632c0;
        this.f25636e0 = true;
        this.f25638f0 = 0;
    }

    private String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            p0.b("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    private void d() {
        this.f25626Z = this.f25635e + this.f25625Y;
        this.f25630b0 = this.f25635e + this.f25628a0;
        this.f25634d0 = this.f25635e + this.f25632c0;
        this.f25607F = this.f25635e + this.f25606E;
    }

    public void c(int i7) {
        this.f25647q = i7;
    }

    public String a(String str, int i7) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("_");
                if (strArrSplit.length > 1) {
                    return a(true, strArrSplit[1]);
                }
                return a(true, "");
            }
        } catch (Exception e2) {
            p0.b("RequestUrlUtil", e2.getMessage());
        }
        return i7 % 2 == 0 ? this.f25634d0 : this.f25626Z;
    }

    public void b(int i7) {
        this.f25644n = i7;
    }

    public String a(boolean z3, String str) {
        if (z3) {
            if (this.H.contains(JsonUtils.EMPTY_JSON) && !TextUtils.isEmpty(str)) {
                return this.H.replace(JsonUtils.EMPTY_JSON, str + "-");
            }
            return this.H.replace(JsonUtils.EMPTY_JSON, "");
        }
        return this.f25602A.replace(JsonUtils.EMPTY_JSON, "");
    }

    public void a(boolean z3) {
        this.f25636e0 = z3;
    }

    private void a() {
        this.f25615O = this.f25640h + this.f25614N;
    }

    private void a(g gVar) {
        com.mbridge.msdk.setting.d dVarY;
        if (gVar == null || (dVarY = gVar.y()) == null || dVarY.a() == 1) {
            return;
        }
        int iB = r0.a().b("monitor", "type", r0.a().b("t_r_t", 1));
        if (iB != 0 && iB != 1) {
            iB = 0;
        }
        u.a().a(com.mbridge.msdk.foundation.controller.c.m().d(), new x.b().a(new com.mbridge.msdk.foundation.same.report.d()).a(new n()).a(iB, a(iB)).a(r0.a().b("t_m_e_t", 604800000)).b(r0.a().b("t_m_e_s", 50)).d(r0.a().b("t_m_r_c", 50)).c(r0.a().b("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).e(r0.a().b("t_m_r_t_s", 1)).a(), dVarY.b() * 1000, com.mbridge.msdk.foundation.same.report.c.b());
    }

    private p a(int i7) {
        if (i7 == 1) {
            return new p(new m((byte) 2), h().k, h().f25645o);
        }
        return new p(new com.mbridge.msdk.tracker.network.toolbox.h(), h().f25613M, 0);
    }
}
