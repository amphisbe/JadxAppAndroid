package com.mbridge.msdk.advanced.middle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static String f24325G = "NativeAdvancedProvider";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f24326A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f24327B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f24328C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f24334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.b f24335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.c f24336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f24337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NativeAdvancedAdListener f24338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f24339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBNativeAdvancedView f24340i;
    private MBNativeAdvancedWebview j;
    private com.mbridge.msdk.advanced.view.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f24341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24342m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f24343n;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private JSONObject f24353x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MBOutNativeAdvancedViewGroup f24355z;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f24344o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24345p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24346q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24347r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24348s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24349t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f24350u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24351v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f24352w = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24354y = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f24329D = true;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f24330E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f24331F = new a();

    public class a implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.middle.c$a$a, reason: collision with other inner class name */
        public class RunnableC0200a implements Runnable {
            public RunnableC0200a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f24329D = true;
            }
        }

        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (c.this.f24329D) {
                c.this.f24329D = false;
                if (c.this.f24355z != null) {
                    c.this.f24355z.postDelayed(new RunnableC0200a(), 1000L);
                }
                try {
                    c.this.i();
                } catch (Exception e2) {
                    p0.b(c.f24325G, e2.getMessage());
                }
            }
        }
    }

    public c(String str, String str2, Activity activity) {
        this.f24333b = TextUtils.isEmpty(str) ? "" : str;
        this.f24332a = str2;
        this.f24334c = new MBridgeIds(str, str2);
        a(activity);
    }

    private void e(int i7) {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
        if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
            return;
        }
        try {
            if (this.j != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", i7);
                f.a().a((WebView) this.j, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            p0.a(f24325G, th.getMessage());
        }
    }

    private void j() {
        a(this.f24344o);
        c(this.f24346q);
        g(this.f24348s);
        a(this.f24353x);
        e(l0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
    }

    public MBOutNativeAdvancedViewGroup d() {
        return this.f24355z;
    }

    public int f() {
        return this.f24344o;
    }

    public boolean g() {
        return this.f24342m;
    }

    public void h(int i7) {
        this.f24349t = true;
        g(i7);
    }

    public void i(int i7) {
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    if (this.f24328C) {
                        return;
                    } else {
                        this.f24328C = true;
                    }
                }
            } else if (this.f24327B) {
                return;
            } else {
                this.f24327B = true;
            }
        } else if (this.f24326A) {
            return;
        } else {
            this.f24326A = true;
        }
        try {
            i();
        } catch (Exception e2) {
            p0.b(f24325G, e2.getMessage());
        }
    }

    private void g(int i7) {
        if (this.f24349t) {
            this.f24348s = i7;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.j, "setVideoPlayMode", "autoPlay", Integer.valueOf(i7));
        }
    }

    public void b(JSONObject jSONObject) {
        this.f24354y = true;
        a(jSONObject);
    }

    public void c(String str) throws Throwable {
        b bVar = new b(this, this.f24334c);
        this.f24337f = bVar;
        bVar.a(this.f24338g);
        this.f24337f.a(str);
        a(str, 2);
    }

    public void d(String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            c(str);
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f24338g;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f24334c, "bid  token is null or empty");
        }
    }

    public void f(int i7) {
        if (i7 == 1) {
            this.f24326A = false;
        } else if (i7 == 2) {
            this.f24327B = false;
        } else if (i7 == 3) {
            this.f24328C = false;
        }
        h();
    }

    private void h() {
        com.mbridge.msdk.advanced.manager.c cVar = this.f24336e;
        if (cVar != null) {
            cVar.e();
        }
    }

    public void a(boolean z3) {
        this.f24342m = z3;
    }

    public boolean b(String str) {
        return (this.f24355z == null || com.mbridge.msdk.advanced.manager.d.a(this.f24340i, this.f24333b, this.f24332a, str, this.f24344o, false, true) == null) ? false : true;
    }

    private void a(JSONObject jSONObject) {
        if (this.f24354y) {
            this.f24353x = jSONObject;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.j, "setStyleList", "", jSONObject);
        }
    }

    public void b(int i7) {
        this.f24345p = true;
        a(i7);
    }

    private void c(int i7) {
        if (this.f24347r) {
            this.f24346q = i7;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.j, "setVolume", "mute", Integer.valueOf(i7));
        }
    }

    public void d(int i7) {
        this.f24347r = true;
        c(i7);
    }

    public void b(int i7, int i9) {
        a(i7, i9);
    }

    public String e() {
        if (this.f24330E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.f24336e;
            if (cVar != null) {
                return cVar.c();
            }
            return "";
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f24335d;
        if (bVar != null) {
            return bVar.d();
        }
        return "";
    }

    public void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (this.f24341l == null) {
                this.f24341l = h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.f24332a);
            }
            this.f24339h = new d(this, this.f24338g, campaignEx);
            p0.a(f24325G, "show start");
            if (this.f24350u != 0 && this.f24351v != 0) {
                a(campaignEx, false);
                return;
            }
            d dVar = this.f24339h;
            if (dVar != null) {
                dVar.a(this.f24334c, "width or height is 0  or width or height is too small");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f24326A && this.f24327B && this.f24328C) {
            CampaignEx campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f24340i, this.f24333b, this.f24332a, "", this.f24344o, true, true);
            com.mbridge.msdk.advanced.manager.c cVar = this.f24336e;
            if (cVar != null) {
                cVar.f();
            }
            b(campaignExA);
        }
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f24338g = nativeAdvancedAdListener;
    }

    private void a(int i7) {
        if (this.f24345p) {
            this.f24344o = i7;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            int i9 = this.f24344o;
            if (i9 == 1) {
                this.f24336e.a(true);
                com.mbridge.msdk.advanced.signal.a.a(this.j, "showCloseButton", "", null);
            } else if (i9 == 0) {
                this.f24336e.a(false);
                com.mbridge.msdk.advanced.signal.a.a(this.j, "hideCloseButton", "", null);
            }
        }
    }

    public String c() {
        if (this.f24330E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.f24336e;
            if (cVar != null) {
                return cVar.a();
            }
            return "";
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f24335d;
        if (bVar != null) {
            return bVar.c();
        }
        return "";
    }

    public void b() {
        if (this.f24338g != null) {
            this.f24338g = null;
        }
        if (this.f24337f != null) {
            this.f24337f = null;
        }
        if (this.f24339h != null) {
            this.f24339h = null;
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f24335d;
        if (bVar != null) {
            bVar.a((MBNativeAdvancedView) null);
            this.f24335d.e();
        }
        com.mbridge.msdk.advanced.manager.c cVar = this.f24336e;
        if (cVar != null) {
            cVar.g();
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f24340i;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        com.mbridge.msdk.advanced.common.c.b(this.f24333b + this.f24332a + e());
        com.mbridge.msdk.advanced.view.a aVar = this.k;
        if (aVar != null) {
            aVar.b();
        }
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f24355z;
        if (mBOutNativeAdvancedViewGroup != null) {
            mBOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.f24331F);
            this.f24355z.removeAllViews();
            this.f24355z = null;
        }
    }

    public void a(CampaignEx campaignEx, boolean z3) {
        j();
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f24355z;
        if (mBOutNativeAdvancedViewGroup == null || mBOutNativeAdvancedViewGroup.getParent() == null) {
            return;
        }
        if (campaignEx != null && z3) {
            if (this.f24341l == null) {
                this.f24341l = h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.f24332a);
            }
            this.f24339h = new d(this, this.f24338g, campaignEx);
        }
        if (this.f24336e == null) {
            com.mbridge.msdk.advanced.manager.c cVar = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24333b, this.f24332a);
            this.f24336e = cVar;
            cVar.a(this);
        }
        a(campaignEx);
    }

    private void a(CampaignEx campaignEx) {
        if (com.mbridge.msdk.advanced.manager.d.a(this.f24340i, campaignEx, this.f24333b, this.f24332a)) {
            this.f24336e.a(this.f24339h);
            p0.b(f24325G, "start show process");
            this.f24336e.a(campaignEx, this.f24340i, true);
        }
    }

    private void a(String str, int i7) throws Throwable {
        boolean zB;
        this.f24329D = true;
        synchronized (this.f24352w) {
            try {
                if (this.f24342m) {
                    if (this.f24337f != null) {
                        this.f24337f.a(new com.mbridge.msdk.foundation.error.b(880016, "current unit is loading"), i7);
                        this.f24342m = true;
                    }
                    return;
                }
                this.f24342m = true;
                if (this.f24350u != 0 && this.f24351v != 0) {
                    if (this.f24340i == null) {
                        if (this.f24337f != null) {
                            this.f24337f.a(new com.mbridge.msdk.foundation.error.b(880030), i7);
                            return;
                        }
                        return;
                    }
                    try {
                        zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
                    } catch (Exception e2) {
                        p0.b(f24325G, e2.getMessage());
                        zB = false;
                    }
                    if (!zB) {
                        if (this.f24337f != null) {
                            this.f24337f.a(new com.mbridge.msdk.foundation.error.b(880029), i7);
                            return;
                        }
                        return;
                    }
                    this.f24340i.clearResStateAndRemoveClose();
                    l lVarA = h.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f24332a);
                    this.f24341l = lVarA;
                    if (lVarA == null) {
                        this.f24341l = l.k(this.f24332a);
                    }
                    if (this.f24335d == null) {
                        this.f24335d = new com.mbridge.msdk.advanced.manager.b(this.f24333b, this.f24332a, 0L);
                    }
                    b bVar = this.f24337f;
                    if (bVar != null) {
                        bVar.a(str);
                        this.f24335d.a(this.f24337f);
                    }
                    this.f24340i.resetLoadState();
                    this.f24335d.a(this.f24340i);
                    this.f24335d.a(this.f24341l);
                    this.f24335d.a(this.f24350u, this.f24351v);
                    this.f24335d.a(this.f24344o);
                    this.f24335d.b(str, i7);
                    return;
                }
                if (this.f24337f != null) {
                    this.f24337f.a(new com.mbridge.msdk.foundation.error.b(880028), i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(Activity activity) {
        com.mbridge.msdk.advanced.view.a aVar;
        ViewGroup.LayoutParams layoutParams;
        if (this.f24336e == null) {
            com.mbridge.msdk.advanced.manager.c cVar = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24333b, this.f24332a);
            this.f24336e = cVar;
            cVar.a(this);
        }
        if (this.j == null) {
            try {
                this.j = new MBNativeAdvancedWebview(com.mbridge.msdk.foundation.controller.c.m().d());
            } catch (Exception e2) {
                p0.b(f24325G, e2.getMessage());
            }
            if (this.k == null) {
                try {
                    this.k = new com.mbridge.msdk.advanced.view.a(this.f24332a, this.f24336e.b(), this);
                } catch (Exception e10) {
                    p0.b(f24325G, e10.getMessage());
                }
            }
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.j;
            if (mBNativeAdvancedWebview != null && (aVar = this.k) != null) {
                mBNativeAdvancedWebview.setWebViewClient(aVar);
            }
        }
        if (this.f24340i == null) {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            Context context = activity;
            if (activity == null) {
                context = contextD;
            }
            MBNativeAdvancedView mBNativeAdvancedView = new MBNativeAdvancedView(context);
            this.f24340i = mBNativeAdvancedView;
            mBNativeAdvancedView.setAdvancedNativeWebview(this.j);
            MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.j;
            if (mBNativeAdvancedWebview2 != null && mBNativeAdvancedWebview2.getParent() == null) {
                this.f24340i.addView(this.j, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.f24355z == null) {
            this.f24355z = new MBOutNativeAdvancedViewGroup(com.mbridge.msdk.foundation.controller.c.m().d());
            if (this.f24350u != 0 && this.f24351v != 0) {
                layoutParams = new ViewGroup.LayoutParams(this.f24350u, this.f24351v);
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            this.f24355z.setLayoutParams(layoutParams);
            this.f24355z.setProvider(this);
            this.f24355z.addView(this.f24340i);
            this.f24355z.getViewTreeObserver().addOnScrollChangedListener(this.f24331F);
        }
        if (this.f24343n == null) {
            this.f24343n = new j();
        }
        this.f24343n.a(com.mbridge.msdk.foundation.controller.c.m().d(), com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c(), this.f24332a);
    }

    public String a(String str) {
        com.mbridge.msdk.advanced.manager.b bVar = this.f24335d;
        if (bVar != null) {
            return bVar.a(str);
        }
        return "";
    }

    private void a(int i7, int i9) {
        if (i7 <= 0 || i9 <= 0) {
            return;
        }
        this.f24351v = i7;
        this.f24350u = i9;
        this.f24355z.setLayoutParams(new ViewGroup.LayoutParams(i9, i7));
    }
}
