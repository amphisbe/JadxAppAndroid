package com.mbridge.msdk.splash.middle;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.splash.manager.e;
import com.mbridge.msdk.splash.manager.f;
import com.mbridge.msdk.splash.view.BaseSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashView;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static String f27811D = "SplashProvider";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CampaignEx f27812A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private MBSplashPopView f27813B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f27817c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f27819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f27820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f27821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f27822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBSplashShowListener f27823i;
    private d j;
    private MBSplashView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewGroup f27824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f27825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l f27826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewGroup f27828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f27829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27830r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Activity f27837y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f27838z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27818d = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f27831s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27832t = l0.n(com.mbridge.msdk.foundation.controller.c.m().d());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27833u = l0.m(com.mbridge.msdk.foundation.controller.c.m().d());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f27834v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f27835w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f27836x = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f27814C = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27841c;

        public a(CampaignEx campaignEx, int i7, boolean z3) {
            this.f27839a = campaignEx;
            this.f27840b = i7;
            this.f27841c = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(this.f27839a, this.f27840b - 1, this.f27841c);
        }
    }

    public c(Activity activity, String str, String str2) {
        this.f27816b = TextUtils.isEmpty(str) ? "" : str;
        this.f27815a = str2;
        this.f27817c = new MBridgeIds(str, str2);
        this.f27837y = activity;
        b(activity);
    }

    public void b(boolean z3) {
        this.f27827o = z3;
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        } else if (this.f27822h != null) {
            this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880035), 1);
        }
    }

    public int d() {
        return this.f27818d;
    }

    public long e() {
        return this.f27819e;
    }

    public boolean f() {
        return this.f27830r;
    }

    public boolean g() {
        return this.f27827o;
    }

    public void h() {
        f fVar = this.f27821g;
        if (fVar != null) {
            fVar.f();
        }
        MBSplashPopView mBSplashPopView = this.f27813B;
        if (mBSplashPopView == null || !this.f27814C) {
            return;
        }
        mBSplashPopView.pauseCountDown();
    }

    public void i() {
        f fVar = this.f27821g;
        if (fVar != null) {
            fVar.g();
        }
        MBSplashPopView mBSplashPopView = this.f27813B;
        if (mBSplashPopView == null || !this.f27814C) {
            return;
        }
        mBSplashPopView.reStartCountDown();
    }

    public void j() {
        this.f27814C = true;
        MBSplashPopView mBSplashPopView = this.f27813B;
        if (mBSplashPopView != null) {
            mBSplashPopView.startCountDown();
        }
    }

    public void k() {
        this.f27814C = false;
        MBSplashShowListener mBSplashShowListener = this.f27823i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayFinish(new MBridgeIds(this.f27816b, this.f27815a));
        }
        MBSplashPopView mBSplashPopView = this.f27813B;
        if (mBSplashPopView != null) {
            mBSplashPopView.release();
        }
    }

    public void a(ViewGroup viewGroup) {
        this.f27828p = viewGroup;
    }

    public void b(String str) {
        a(str, 1);
    }

    public void d(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA != null) {
            d(str, viewGroupA);
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f27823i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f27817c, "activity is except,please check it");
        }
    }

    public void a(int i7) {
        this.f27831s = i7;
    }

    public void b(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            if (this.f27822h != null) {
                this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880036), 1);
                return;
            }
            return;
        }
        b(str, viewGroupA);
    }

    public void a(long j) {
        this.f27819e = j;
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        if (this.f27822h == null) {
            this.f27822h = new b(this, this.f27817c);
        }
        this.f27822h.a(mBSplashLoadListener);
    }

    public void c(boolean z3) {
        this.f27830r = z3;
    }

    public void d(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            MBSplashShowListener mBSplashShowListener = this.f27823i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f27817c, "token is null or empty");
                return;
            }
            return;
        }
        c(str, viewGroup);
    }

    public String c() {
        if (!this.f27836x) {
            e eVar = this.f27820f;
            if (eVar != null) {
                return eVar.d();
            }
            return "";
        }
        f fVar = this.f27821g;
        if (fVar != null) {
            return fVar.d();
        }
        return "";
    }

    public void a(MBSplashShowListener mBSplashShowListener) {
        this.f27823i = mBSplashShowListener;
    }

    public void b(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            if (this.f27822h != null) {
                this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880035), 1);
                return;
            }
            return;
        }
        a(str, viewGroup);
    }

    public void a(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            if (this.f27822h != null) {
                this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880036), 1);
                return;
            }
            return;
        }
        a(str, viewGroupA);
    }

    public void d(boolean z3) {
        this.f27838z = z3;
    }

    public void b(int i7) {
        this.f27818d = i7;
    }

    public void c(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            MBSplashShowListener mBSplashShowListener = this.f27823i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f27817c, "activity is except,please check it");
                return;
            }
            return;
        }
        c(str, viewGroupA);
    }

    public void a(String str, ViewGroup viewGroup) {
        this.f27824l = viewGroup;
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        a(str, 2);
    }

    public void b(int i7, int i9) {
        a(i9, i7);
    }

    public String b() {
        if (!this.f27836x) {
            e eVar = this.f27820f;
            if (eVar != null) {
                return eVar.c();
            }
            return "";
        }
        f fVar = this.f27821g;
        if (fVar != null) {
            return fVar.c();
        }
        return "";
    }

    public void c(String str, ViewGroup viewGroup) {
        this.f27824l = viewGroup;
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        CampaignEx campaignExA = com.mbridge.msdk.splash.manager.d.a(this.k, this.f27816b, this.f27815a, str, this.f27830r, this.f27818d, true, false);
        if (campaignExA != null) {
            if (this.f27826n == null) {
                this.f27826n = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27815a);
            }
            d dVar = new d(this, this.f27823i, campaignExA);
            this.j = dVar;
            if (this.f27832t != 0 && this.f27833u != 0) {
                int i7 = this.f27818d;
                if (i7 >= 2 && i7 <= 10) {
                    b(campaignExA, this.f27826n.E(), false);
                    return;
                }
                dVar.a(this.f27817c, "countDownTime must in 2 - 10 ,but now is " + this.f27818d);
                return;
            }
            dVar.a(this.f27817c, "width or height is 0  or width or height is too small");
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f27823i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f27817c, "campaignEx is vali");
        }
    }

    public boolean a(String str) {
        return com.mbridge.msdk.splash.manager.d.a(this.k, this.f27816b, this.f27815a, str, this.f27830r, this.f27818d, false, true) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, int i7, boolean z3) {
        if (!com.mbridge.msdk.splash.manager.d.a(this.k, campaignEx)) {
            if (i7 > 0) {
                this.f27821g.f27713y.postDelayed(new a(campaignEx, i7, z3), 1L);
                return;
            }
            d dVar = this.j;
            if (dVar != null) {
                dVar.a(this.f27817c, "campaignEx is not ready");
                return;
            }
            return;
        }
        a(true);
        ViewGroup.LayoutParams layoutParams = this.f27824l.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
        this.f27824l.setLayoutParams(layoutParams);
        this.f27824l.removeAllViews();
        this.f27821g.c(this.f27818d);
        this.f27821g.a(this.f27828p);
        this.f27821g.a(this.j);
        p0.b(f27811D, "start show process");
        ViewGroup viewGroup = this.f27824l;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            e1.a(this.k);
            this.f27824l.addView(this.k);
        }
        this.f27821g.a(this.f27830r);
        this.f27821g.a(campaignEx, this.k);
    }

    public void b(CampaignEx campaignEx, int i7, boolean z3) {
        if (campaignEx != null && z3) {
            if (this.f27826n == null) {
                this.f27826n = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27815a);
            }
            this.j = new d(this, this.f27823i, campaignEx);
        }
        ViewGroup viewGroup = this.f27824l;
        if (viewGroup == null) {
            d dVar = this.j;
            if (dVar != null) {
                dVar.a(this.f27817c, "container is null");
                return;
            }
            return;
        }
        if (this.f27821g == null) {
            this.f27821g = new f(viewGroup.getContext(), this.f27816b, this.f27815a);
        }
        this.f27812A = campaignEx;
        a(campaignEx, i7, z3);
    }

    private void b(Activity activity) {
        if (this.f27821g == null) {
            if (activity != null) {
                this.f27821g = new f(activity, this.f27816b, this.f27815a);
            } else {
                this.f27821g = new f(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27816b, this.f27815a);
            }
        }
        if (this.k == null) {
            if (activity != null) {
                this.k = new MBSplashView(activity);
            } else {
                this.k = new MBSplashView(com.mbridge.msdk.foundation.controller.c.m().d());
            }
        }
        if (this.f27829q == null) {
            this.f27829q = new j();
        }
        this.f27829q.a(com.mbridge.msdk.foundation.controller.c.m().d(), com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c(), this.f27815a);
    }

    private void a(String str, int i7) {
        boolean zB;
        synchronized (this.f27834v) {
            try {
                if (this.f27827o) {
                    if (this.f27822h != null) {
                        this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880016, "current unit is loading"), i7);
                        this.f27827o = true;
                    }
                    return;
                }
                this.f27827o = true;
                int i9 = this.f27818d;
                if (i9 >= 2 && i9 <= 10) {
                    if (this.f27832t != 0 && this.f27833u != 0) {
                        try {
                            zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
                        } catch (Exception unused) {
                            zB = false;
                        }
                        if (!zB) {
                            if (this.f27822h != null) {
                                this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880029), i7);
                                return;
                            }
                            return;
                        }
                        this.k.clearResState();
                        this.f27826n = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27815a);
                        if (this.f27820f == null) {
                            this.f27820f = new e(this.f27816b, this.f27815a, this.f27819e * 1000);
                        }
                        b bVar = this.f27822h;
                        if (bVar != null) {
                            bVar.a(str);
                            this.f27820f.a(this.f27822h);
                        }
                        this.k.resetLoadState();
                        this.f27820f.a(this.f27818d);
                        this.f27820f.a(this.k);
                        this.f27820f.a(this.f27826n);
                        this.f27820f.a(this.f27832t, this.f27833u);
                        this.f27820f.a(this.f27830r);
                        this.f27820f.b(this.f27831s);
                        this.f27820f.a(str, i7);
                        return;
                    }
                    if (this.f27822h != null) {
                        this.f27822h.a(new com.mbridge.msdk.foundation.error.b(880028), i7);
                        return;
                    }
                    return;
                }
                if (this.f27822h != null) {
                    com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880037);
                    bVar2.c("countDownTime must in 2 - 10");
                    this.f27822h.a(bVar2, i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f27825m = view;
        if (view != null) {
            a(layoutParams.width, layoutParams.height);
            MBSplashView mBSplashView = this.k;
            if (mBSplashView != null) {
                mBSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    public ViewGroup a(ZoomOutTypeEnum zoomOutTypeEnum) {
        MBSplashPopView mBSplashPopView = new MBSplashPopView(com.mbridge.msdk.foundation.controller.c.m().d(), new BaseSplashPopView.i(this.f27816b, this.f27815a, zoomOutTypeEnum.getIndex(), this.f27812A), this.j);
        this.f27813B = mBSplashPopView;
        return mBSplashPopView;
    }

    private void a(int i7, int i9) {
        int iN = l0.n(com.mbridge.msdk.foundation.controller.c.m().d());
        int iM = l0.m(com.mbridge.msdk.foundation.controller.c.m().d());
        int i10 = this.f27831s;
        if (i10 == 1) {
            if (iM >= i9 * 4) {
                this.f27833u = iM - i9;
                this.f27832t = iN;
                return;
            } else {
                this.f27833u = 0;
                this.f27832t = 0;
                return;
            }
        }
        if (i10 == 2) {
            if (iN >= i7 * 4) {
                this.f27832t = iN - i7;
                this.f27833u = iM;
            } else {
                this.f27833u = 0;
                this.f27832t = 0;
            }
        }
    }

    public void a(boolean z3) {
        MBSplashView mBSplashView = this.k;
        if (mBSplashView != null) {
            mBSplashView.setAllowClickSplash(z3);
        }
    }

    private ViewGroup a(Activity activity) {
        Throwable th;
        ViewGroup viewGroup;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (activity == null) {
            p0.d(f27811D, "splash can't show because, activity is null or activity is finishing");
            return null;
        }
        try {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
            try {
                try {
                    return (ViewGroup) viewGroup.getChildAt(0);
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    return viewGroup;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return viewGroup;
            }
        } catch (Throwable th3) {
            th = th3;
            viewGroup = null;
        }
    }

    public void a(int i7, int i9, int i10, int i11) {
        try {
            MBSplashView mBSplashView = this.k;
            if (mBSplashView != null) {
                mBSplashView.setNotchPadding(i7, i9, i10, i11);
            }
        } catch (Throwable th) {
            p0.b(f27811D, th.getMessage());
        }
    }

    public void a() {
        this.f27812A = null;
        if (this.f27823i != null) {
            this.f27823i = null;
        }
        if (this.f27822h != null) {
            this.f27822h = null;
        }
        if (this.j != null) {
            this.j = null;
        }
        e eVar = this.f27820f;
        if (eVar != null) {
            eVar.e();
        }
        f fVar = this.f27821g;
        if (fVar != null) {
            fVar.h();
        }
        if (this.f27837y != null) {
            this.f27837y = null;
        }
    }
}
