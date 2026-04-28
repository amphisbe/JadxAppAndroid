package com.mbridge.msdk.mbbanner.controll;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.d1;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbbanner.common.manager.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f26326x = "BannerController";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MBridgeIds f26330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MBBannerView f26333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26335i;
    private int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BannerAdListener f26336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CampaignUnit f26337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f26338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private l f26339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f26340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f26341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f26342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26343s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f26345u;
    private int k = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.c f26346v = new C0234a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.b f26347w = new b();

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.f26333g = mBBannerView;
        if (bannerSize != null) {
            this.f26334h = bannerSize.getHeight();
            this.f26335i = bannerSize.getWidth();
        }
        this.f26327a = str2;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.f26328b = str;
        this.f26330d = new MBridgeIds(str, this.f26327a);
        f();
    }

    private int a(int i7) {
        if (i7 <= 0) {
            return i7;
        }
        int i9 = 10;
        if (i7 >= 10) {
            i9 = 180;
            if (i7 <= 180) {
                return i7;
            }
        }
        return i9;
    }

    private void l() {
        l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.f26327a);
        this.f26339o = lVarE;
        if (lVarE == null) {
            this.f26339o = l.i(this.f26327a);
        }
        if (this.k == -1) {
            this.j = a(this.f26339o.D());
        }
        if (this.f26332f == 0) {
            boolean z3 = this.f26339o.g() == 1;
            this.f26331e = z3;
            c cVar = this.f26338n;
            if (cVar != null) {
                cVar.c(z3);
            }
        }
    }

    public class b implements com.mbridge.msdk.mbbanner.common.listener.b {
        public b() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(String str, CampaignUnit campaignUnit, boolean z3) {
            a.this.f26337m = campaignUnit;
            a.this.a(1, (com.mbridge.msdk.foundation.error.b) null);
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void b(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar.f(), bVar);
            a.this.c();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(2, bVar);
            a.this.a(bVar.f(), bVar);
            a.this.c();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(String str, int i7, boolean z3) {
            if (a.this.f26333g != null) {
                a.this.f26344t = true;
                a.this.j();
            }
        }
    }

    private boolean a(View view) {
        return true;
    }

    private void f() {
        b(com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c());
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f26343s || !this.f26344t) {
            return;
        }
        if (!a(this.f26333g)) {
            a(new com.mbridge.msdk.foundation.error.b(880044));
        } else if (this.f26337m != null) {
            if (this.f26338n == null) {
                this.f26338n = new c(this.f26333g, this.f26346v, this.f26328b, this.f26327a, this.f26331e, this.f26339o);
            }
            this.f26338n.a(this.f26329c);
            this.f26338n.b(this.f26341q);
            this.f26338n.d(this.f26342r);
            this.f26338n.a(this.f26331e, this.f26332f);
            this.f26338n.b(this.f26337m);
        } else {
            a(new com.mbridge.msdk.foundation.error.b(880043));
        }
        this.f26344t = false;
    }

    private void k() {
        MBBannerView mBBannerView = this.f26333g;
        if (mBBannerView != null) {
            if (!this.f26341q || !this.f26342r || this.f26345u || d1.a(mBBannerView, 1)) {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, this.f26328b, this.f26327a, null, null);
            } else {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, this.f26328b, this.f26327a, new com.mbridge.msdk.mbbanner.common.data.a(this.f26335i + TextureRenderKeys.KEY_IS_X + this.f26334h, this.j * 1000), this.f26347w);
            }
            if (this.f26341q) {
                return;
            }
            com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f26328b, this.f26327a, null, null);
            com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f26327a);
        }
    }

    public void c() {
        if (this.f26343s) {
            return;
        }
        k();
        l();
        com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.f26335i + TextureRenderKeys.KEY_IS_X + this.f26334h, this.j * 1000);
        aVar.c(this.f26328b);
        aVar.a(true);
        aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(this.f26328b, this.f26327a, aVar, this.f26347w);
    }

    public String d() {
        CampaignUnit campaignUnit = this.f26337m;
        return campaignUnit != null ? com.mbridge.msdk.foundation.same.c.b(campaignUnit.getAds()) : "";
    }

    public String e() {
        CampaignUnit campaignUnit = this.f26337m;
        return (campaignUnit == null || campaignUnit.getRequestId() == null) ? "" : this.f26337m.getRequestId();
    }

    public void g() {
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f26328b, this.f26327a, new com.mbridge.msdk.mbbanner.common.data.a(this.f26335i + TextureRenderKeys.KEY_IS_X + this.f26334h, this.j * 1000), this.f26347w);
    }

    public void h() {
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, this.f26328b, this.f26327a, new com.mbridge.msdk.mbbanner.common.data.a(this.f26335i + TextureRenderKeys.KEY_IS_X + this.f26334h, this.j * 1000), this.f26347w);
    }

    public void i() {
        this.f26343s = true;
        if (this.f26336l != null) {
            this.f26336l = null;
        }
        if (this.f26347w != null) {
            this.f26347w = null;
        }
        if (this.f26346v != null) {
            this.f26346v = null;
        }
        if (this.f26333g != null) {
            this.f26333g = null;
        }
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f26328b, this.f26327a, null, null);
        com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f26327a);
        com.mbridge.msdk.mbbanner.common.manager.a.b().c();
        c cVar = this.f26338n;
        if (cVar != null) {
            cVar.h();
        }
    }

    public void b(int i7) {
        int iA = a(i7);
        this.k = iA;
        this.j = iA;
    }

    private void b(String str, String str2) {
        if (this.f26340p == null) {
            this.f26340p = new j();
        }
        this.f26340p.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, this.f26327a);
    }

    public void b(boolean z3) {
        this.f26341q = z3;
        b();
        j();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.controll.a$a, reason: collision with other inner class name */
    public class C0234a implements com.mbridge.msdk.mbbanner.common.listener.c {
        public C0234a() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(List<CampaignEx> list) {
            p0.b(a.f26326x, "onShowSuccessed:");
            if (a.this.f26336l != null) {
                a.this.f26336l.onLoadSuccessed(a.this.f26330d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.f26327a, list.get(0).getLocalRequestId());
                cVarA.b(list);
                cVarA.g(1);
                cVarA.d(TextUtils.isEmpty(list.get(0).getBannerUrl()) ? 2 : 1);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000048", cVarA, (e) null);
            } catch (Exception e2) {
                p0.b(a.f26326x, e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void b() {
            if (a.this.f26336l != null) {
                a.this.f26336l.onCloseBanner(a.this.f26330d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void c() {
            if (a.this.f26336l != null) {
                a.this.f26336l.onClick(a.this.f26330d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void d() {
            if (a.this.f26336l != null) {
                a.this.f26336l.closeFullScreen(a.this.f26330d);
                a.this.f26345u = false;
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, a.this.f26328b, a.this.f26327a, new com.mbridge.msdk.mbbanner.common.data.a(a.this.f26335i + TextureRenderKeys.KEY_IS_X + a.this.f26334h, a.this.j * 1000), a.this.f26347w);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void onLeaveApp() {
            if (a.this.f26336l != null) {
                a.this.f26336l.onLeaveApp(a.this.f26330d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(CampaignEx campaignEx) {
            a.this.c();
            if (a.this.f26336l != null) {
                a.this.f26336l.onLogImpression(a.this.f26330d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.f26327a, campaignEx.getLocalRequestId());
                cVarA.a(campaignEx);
                cVarA.h(campaignEx.isBidCampaign() ? "1" : "0");
                int i7 = 1;
                cVarA.g(a.this.f26338n != null ? a.this.f26338n.c() : 1);
                if (a.this.j != 0) {
                    i7 = 2;
                }
                cVarA.b(i7);
                cVarA.c(a.this.j);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000128", cVarA, (e) null);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000130", cVarA, (e) null);
            } catch (Exception e2) {
                p0.b(a.f26326x, e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar);
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a() {
            if (a.this.f26336l != null) {
                a.this.f26336l.showFullScreen(a.this.f26330d);
                a.this.f26345u = true;
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, a.this.f26328b, a.this.f26327a, null, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.error.b bVar) {
        CampaignUnit campaignUnit;
        String strG = "";
        if (bVar != null) {
            try {
                strG = bVar.g();
                if (TextUtils.isEmpty(str)) {
                    str = bVar.f();
                }
            } catch (Throwable th) {
                p0.b(f26326x, th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str) && (campaignUnit = this.f26337m) != null) {
            str = campaignUnit.getLocalRequestId();
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26327a, str);
        CampaignUnit campaignUnit2 = this.f26337m;
        cVarA.b(campaignUnit2 != null ? campaignUnit2.getAds() : null);
        cVarA.a(bVar);
        CampaignUnit campaignUnit3 = this.f26337m;
        if (campaignUnit3 != null && !campaignUnit3.getAds().isEmpty()) {
            cVarA.d(TextUtils.isEmpty(this.f26337m.getAds().get(0).getBannerUrl()) ? 1 : 2);
        }
        cVarA.b(true);
        com.mbridge.msdk.mbbanner.common.report.a.a("2000047", cVarA, (e) null);
        BannerAdListener bannerAdListener = this.f26336l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.f26330d, strG);
        }
    }

    public void b() {
        k();
        c cVar = this.f26338n;
        if (cVar != null) {
            cVar.b(this.f26341q);
            this.f26338n.d(this.f26342r);
        }
    }

    public void c(boolean z3) {
        this.f26342r = z3;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, com.mbridge.msdk.foundation.error.b bVar) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26327a, bVar == null ? this.f26337m.getLocalRequestId() : bVar.f());
            e eVar = new e();
            eVar.a("result", Integer.valueOf(i7));
            CampaignUnit campaignUnit = this.f26337m;
            if (campaignUnit != null && !campaignUnit.getAds().isEmpty()) {
                CampaignEx campaignEx = this.f26337m.getAds().get(0);
                if (campaignEx != null) {
                    cVarA.d(TextUtils.isEmpty(campaignEx.getBannerUrl()) ? 2 : 1);
                }
                cVarA.b(this.f26337m.getAds());
            }
            if (bVar != null) {
                cVarA.a(bVar);
            }
            com.mbridge.msdk.mbbanner.common.report.a.a("2000126", cVarA, eVar);
        } catch (Exception e2) {
            p0.b(f26326x, e2.getMessage());
        }
    }

    public void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.f26334h = bannerSize.getHeight();
            this.f26335i = bannerSize.getWidth();
        }
    }

    public void a(boolean z3) {
        this.f26331e = z3;
        this.f26332f = z3 ? 1 : 2;
    }

    public void a(String str, String str2) {
        boolean zB;
        if (this.f26334h >= 1 && this.f26335i >= 1) {
            try {
                zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
            } catch (Exception e2) {
                p0.b(f26326x, e2.getMessage());
                zB = false;
            }
            if (!zB) {
                a(str2, new com.mbridge.msdk.foundation.error.b(880029));
                return;
            }
            this.f26329c = str2;
            com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.f26335i + TextureRenderKeys.KEY_IS_X + this.f26334h, this.j * 1000);
            aVar.a(str);
            aVar.c(this.f26328b);
            aVar.b(str2);
            com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f26328b, this.f26327a, aVar, this.f26347w);
            com.mbridge.msdk.mbbanner.common.manager.a.b().a(1, this.f26328b, this.f26327a, aVar, this.f26347w);
            return;
        }
        a(str2, new com.mbridge.msdk.foundation.error.b(880037));
    }

    public void a(BannerAdListener bannerAdListener) {
        this.f26336l = bannerAdListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        a(this.f26329c, bVar);
        if (bVar.b() != 880044) {
            c();
        }
    }

    public void a(int i7, int i9, int i10, int i11) {
        c cVar = this.f26338n;
        if (cVar != null) {
            cVar.a(i7, i9, i10, i11);
        }
    }
}
