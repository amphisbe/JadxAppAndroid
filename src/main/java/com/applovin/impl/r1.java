package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.e;
import com.applovin.impl.c2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.i;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 implements c2.a, AppLovinBroadcastManager.Receiver, a.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected int f15352A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected boolean f15353B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ContentObserver f15354C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Float f15355D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected AppLovinAdClickListener f15356E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected AppLovinAdDisplayListener f15357F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    protected AppLovinAdVideoPlaybackListener f15358G;
    protected final c2 H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected t6 f15359I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected t6 f15360J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected boolean f15361K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final C1090d0 f15362L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f15363M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.ad.b f15364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f15365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f15366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Activity f15367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f15369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1085b f15370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i.a f15371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected AppLovinAdView f15372i;
    protected com.applovin.impl.adview.k j;
    protected final com.applovin.impl.adview.g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final com.applovin.impl.adview.g f15373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final long f15374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f15375n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f15376o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15377p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected long f15378q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected long f15379r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15380s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f15381t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f15382u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f15383v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15384w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f15385x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f15386y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f15387z;

    public class a implements AppLovinAdDisplayListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.f15366c.a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.f15366c.a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            r1.this.a("web_view");
        }
    }

    public class b implements i.a {
        public b() {
        }

        @Override // com.applovin.impl.sdk.i.a
        public void a(int i7) {
            r1 r1Var = r1.this;
            if (r1Var.f15352A != com.applovin.impl.sdk.i.f15673h) {
                r1Var.f15353B = true;
            }
            com.applovin.impl.adview.b bVarF = r1Var.f15372i.getController().f();
            if (bVarF == null) {
                com.applovin.impl.sdk.o oVar = r1.this.f15366c;
                if (com.applovin.impl.sdk.o.a()) {
                    r1.this.f15366c.k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (com.applovin.impl.sdk.i.a(i7) && !com.applovin.impl.sdk.i.a(r1.this.f15352A)) {
                bVarF.a("javascript:al_muteSwitchOn();");
            } else if (i7 == 2) {
                bVarF.a("javascript:al_muteSwitchOff();");
            }
            r1.this.f15352A = i7;
        }
    }

    public class c extends AbstractC1085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.k f15390a;

        public c(com.applovin.impl.sdk.k kVar) {
            this.f15390a = kVar;
        }

        private boolean a(Activity activity) {
            return activity.getClass().getName().equals(a7.a(activity.getApplicationContext(), "AppLovinFullscreenActivity", this.f15390a));
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }
    }

    public class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.k f15392a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Handler handler, com.applovin.impl.sdk.k kVar) {
            super(handler);
            this.f15392a = kVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z3) {
            Float fB = this.f15392a.q().b();
            if (fB == null || r1.this.f15355D == null || fB.equals(r1.this.f15355D)) {
                return;
            }
            String str = fB.floatValue() > r1.this.f15355D.floatValue() ? "volume_up" : "volume_down";
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putDouble(jSONObject, ITTVideoEngineEventSource.KEY_VOLUME, fB.floatValue());
            r1.this.e("javascript:al_onVolumeChangedEvent('" + str + "'," + jSONObject + ");");
            r1.this.f15355D = fB;
        }
    }

    public class e extends AbstractC1085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g4 f15394a;

        public e(g4 g4Var) {
            this.f15394a = g4Var;
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity instanceof AppLovinFullscreenActivity) {
                this.f15394a.b(null);
                r1.this.f15365b.e().b(this);
            }
        }
    }

    public interface f {
        void a(r1 r1Var);

        void a(String str, Throwable th);
    }

    public class g implements AppLovinAdClickListener, View.OnClickListener {
        private g() {
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.f15366c.a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            l2.a(r1.this.f15356E, appLovinAd);
            r1.this.f15387z++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r1 r1Var = r1.this;
            if (view != r1Var.k || !((Boolean) r1Var.f15365b.a(l4.f14408V1)).booleanValue()) {
                com.applovin.impl.sdk.o oVar = r1.this.f15366c;
                if (com.applovin.impl.sdk.o.a()) {
                    r1.this.f15366c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            r1.e(r1.this);
            if (r1.this.f15364a.a1()) {
                r1.this.e("javascript:al_onCloseButtonTapped(" + r1.this.f15384w + "," + r1.this.f15386y + "," + r1.this.f15387z + ");");
            }
            List listP = r1.this.f15364a.P();
            com.applovin.impl.sdk.o oVar2 = r1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.f15366c.a("AppLovinFullscreenActivity", "Handling close button tap " + r1.this.f15384w + " with multi close delay: " + listP);
            }
            if (listP == null || listP.size() <= r1.this.f15384w) {
                r1.this.a("native_close_button");
                return;
            }
            r1.this.f15385x.add(Long.valueOf(SystemClock.elapsedRealtime() - r1.this.f15378q));
            List listN = r1.this.f15364a.N();
            if (listN != null && listN.size() > r1.this.f15384w) {
                r1 r1Var2 = r1.this;
                r1Var2.k.a((e.a) listN.get(r1Var2.f15384w));
            }
            com.applovin.impl.sdk.o oVar3 = r1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.f15366c.a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + listP.get(r1.this.f15384w));
            }
            r1.this.k.setVisibility(8);
            r1 r1Var3 = r1.this;
            r1Var3.a(r1Var3.k, ((Integer) listP.get(r1Var3.f15384w)).intValue(), new M(this, 1));
        }

        public /* synthetic */ g(r1 r1Var, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            r1.this.f15378q = SystemClock.elapsedRealtime();
        }
    }

    public r1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f15369f = handler;
        this.f15374m = SystemClock.elapsedRealtime();
        this.f15375n = new AtomicBoolean();
        this.f15376o = new AtomicBoolean();
        this.f15378q = -1L;
        this.f15384w = 0;
        this.f15385x = new ArrayList();
        this.f15386y = 0;
        this.f15387z = 0;
        this.f15352A = com.applovin.impl.sdk.i.f15673h;
        this.f15363M = false;
        this.f15364a = bVar;
        this.f15365b = kVar;
        this.f15366c = kVar.O();
        this.f15367d = activity;
        this.f15368e = bVar.b0();
        this.f15356E = appLovinAdClickListener;
        this.f15357F = appLovinAdDisplayListener;
        this.f15358G = appLovinAdVideoPlaybackListener;
        c2 c2Var = new c2(activity, kVar);
        this.H = c2Var;
        c2Var.a(this);
        this.f15362L = new C1090d0(kVar);
        g gVar = new g(this, null);
        if (((Boolean) kVar.a(l4.f14569r2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) kVar.a(l4.f14615x2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
        p1 p1Var = new p1(kVar.y0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.f15372i = p1Var;
        p1Var.setAdClickListener(gVar);
        this.f15372i.setAdDisplayListener(new a());
        bVar.h().putString("ad_view_address", r7.a(this.f15372i));
        this.f15372i.getController().a(this);
        x1 x1Var = new x1(map, kVar);
        if (x1Var.c()) {
            this.j = new com.applovin.impl.adview.k(x1Var, activity);
        }
        kVar.k().trackImpression(bVar);
        List listP = bVar.P();
        if (bVar.s() >= 0 || listP != null) {
            com.applovin.impl.adview.g gVar2 = new com.applovin.impl.adview.g(bVar.q(), activity);
            this.k = gVar2;
            gVar2.setVisibility(8);
            gVar2.setOnClickListener(gVar);
        } else {
            this.k = null;
        }
        com.applovin.impl.adview.g gVar3 = new com.applovin.impl.adview.g(e.a.WHITE_ON_TRANSPARENT, activity);
        this.f15373l = gVar3;
        gVar3.setOnClickListener(new Q(this, 1));
        if (bVar.e1()) {
            this.f15371h = new b();
        } else {
            this.f15371h = null;
        }
        this.f15370g = new c(kVar);
        if (bVar.d1()) {
            this.f15355D = kVar.q().b();
            this.f15354C = new d(handler, kVar);
            activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI.buildUpon().appendPath("volume_music_speaker").build(), false, this.f15354C);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A() {
        return c() >= 0;
    }

    private void C() {
        if (this.f15371h != null) {
            this.f15365b.q().a(this.f15371h);
        }
        if (this.f15370g != null) {
            this.f15365b.e().a(this.f15370g);
        }
    }

    public abstract void B();

    public abstract void a(ViewGroup viewGroup);

    public abstract void b(long j);

    public abstract void n();

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
        }
        switch (action) {
            case "com.applovin.al_onPoststitialShow_evaluation_error":
                f();
                break;
            case "com.applovin.custom_intent_launch_failure":
            case "com.applovin.custom_intent_launch_success":
                a(action, map);
                break;
            case "com.applovin.external_redirect_success":
            case "com.applovin.external_redirect_failure":
                c(action, map);
                break;
            case "com.applovin.custom_tabs_failure":
            case "com.applovin.custom_tabs_hidden":
            case "com.applovin.custom_tabs_shown":
                b(action, map);
                break;
            case "com.applovin.render_process_gone":
                if (!this.f15381t) {
                    g();
                    break;
                }
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                d(action, map);
                break;
        }
    }

    public void p() {
        t6 t6Var = this.f15359I;
        if (t6Var != null) {
            t6Var.e();
        }
    }

    public void q() {
        com.applovin.impl.adview.b bVarF;
        if (this.f15372i == null || !this.f15364a.F0() || (bVarF = this.f15372i.getController().f()) == null) {
            return;
        }
        this.f15362L.a(bVarF, new I0(this));
    }

    public void r() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.f15363M) {
            a("back_button");
        }
        if (this.f15364a.a1()) {
            e("javascript:onBackPressed();");
        }
    }

    public void s() {
        AppLovinAdView appLovinAdView = this.f15372i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.f15372i.destroy();
            this.f15372i = null;
            if ((parent instanceof ViewGroup) && j()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        n();
        m();
        this.f15356E = null;
        this.f15357F = null;
        this.f15358G = null;
        this.f15367d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void t() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onPause()");
        }
        d("javascript:al_onAppPaused();");
        if (this.H.b()) {
            this.H.a();
        }
        o();
    }

    public void u() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onResume()");
        }
        d("javascript:al_onAppResumed();");
        p();
        if (this.H.b()) {
            this.H.a();
        }
    }

    public void v() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public abstract void w();

    public abstract void x();

    public void y() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "Setting ad fully watched");
        }
        this.f15361K = true;
    }

    public boolean z() {
        return this.f15377p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a("backup_close_button");
    }

    public static /* synthetic */ int e(r1 r1Var) {
        int i7 = r1Var.f15384w;
        r1Var.f15384w = i7 + 1;
        return i7;
    }

    private void f(String str) {
        if (this.f15376o.get()) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new H0(this, str, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (this.f15364a.b0() <= this.f15368e && !AbstractC1089d.a(this.f15367d)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.d("AppLovinFullscreenActivity", "Ad reshow timed out. Will attempt to bring existing ad activity to front.");
            }
            this.f15377p = false;
            long jC = this.f15364a.c();
            if (jC > 0) {
                a(jC).a(g4.f13997h, new I0(this));
            } else {
                f("app_relaunch_reshow_timed_out");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        if (this.f15364a.N0().getAndSet(true)) {
            return;
        }
        this.f15365b.q0().a((w4) new a6(this.f15364a, this.f15365b), r5.b.OTHER);
    }

    public long c() {
        com.applovin.impl.sdk.ad.b bVar = this.f15364a;
        if (bVar == null) {
            return -1L;
        }
        return bVar.g();
    }

    public void g() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.f15381t = true;
    }

    public boolean h() {
        return this.f15380s;
    }

    public boolean i() {
        return AppLovinAdType.INCENTIVIZED == this.f15364a.getType();
    }

    public boolean j() {
        return this.f15367d instanceof AppLovinFullscreenActivity;
    }

    public void m() {
        if (!this.f15377p && this.f15376o.compareAndSet(false, true)) {
            l2.b(this.f15357F, this.f15364a);
            this.f15365b.I().b(this.f15364a);
            HashMap map = new HashMap();
            com.applovin.impl.sdk.ad.b bVar = this.f15364a;
            if (bVar != null) {
                CollectionUtils.putStringIfValid("source", bVar.F(), map);
                CollectionUtils.putStringIfValid("details", a2.b(this.f15364a), map);
            }
            this.f15365b.g().a(y1.f16350t, this.f15364a, map);
        }
    }

    public void o() {
        t6 t6Var = this.f15359I;
        if (t6Var != null) {
            t6Var.d();
        }
    }

    public static void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map map, com.applovin.impl.sdk.k kVar, Activity activity, f fVar) {
        r1 u1Var;
        if (bVar instanceof b7) {
            try {
                u1Var = new u1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th) {
                fVar.a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + kVar + " and throwable: " + th.getMessage(), th);
                return;
            }
        } else if (bVar.hasVideoUrl()) {
            try {
                u1Var = new v1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th2) {
                fVar.a("Failed to create FullscreenVideoAdPresenter with sdk: " + kVar + " and throwable: " + th2.getMessage(), th2);
                return;
            }
        } else {
            try {
                u1Var = new s1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th3) {
                fVar.a("Failed to create FullscreenGraphicAdPresenter with sdk: " + kVar + " and throwable: " + th3.getMessage(), th3);
                return;
            }
        }
        u1Var.C();
        fVar.a(u1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (A()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.d("AppLovinFullscreenActivity", "App relaunch detected with launcher activity. Will attempt to re-show the ad");
            }
            this.f15377p = true;
            long jF = this.f15364a.f();
            if (jF < 0) {
                return;
            }
            a(new J0(this, 0), jF);
            return;
        }
        f("app_relaunch");
    }

    public void b(boolean z3) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z3);
        }
        d("javascript:al_onWindowFocusChanged( " + z3 + " );");
        t6 t6Var = this.f15360J;
        if (t6Var != null) {
            if (z3) {
                t6Var.e();
            } else {
                t6Var.d();
            }
        }
    }

    public void d(boolean z3) {
        this.f15377p = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        com.applovin.impl.sdk.o.h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to " + str);
        try {
            a(str);
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
            try {
                m();
            } catch (Throwable unused) {
            }
        }
    }

    public void d(String str) {
        if (this.f15364a.J0()) {
            a(str, 0L);
        }
    }

    public void f() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    public int d() {
        int iU = this.f15364a.u();
        return (iU <= 0 && ((Boolean) this.f15365b.a(l4.f14545o2)).booleanValue()) ? this.f15382u + 1 : iU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        com.applovin.impl.adview.b bVarF;
        AppLovinAdView appLovinAdView = this.f15372i;
        if (appLovinAdView == null || (bVarF = appLovinAdView.getController().f()) == null) {
            return;
        }
        bVarF.a(str);
    }

    public void c(boolean z3) {
        a(z3, ((Long) this.f15365b.a(l4.f14553p2)).longValue());
        if (!this.f15364a.E0()) {
            l2.a(this.f15357F, this.f15364a);
        }
        this.f15365b.I().a(this.f15364a);
        if (!this.f15364a.E0() && (this.f15364a.hasVideoUrl() || i())) {
            l2.a(this.f15358G, this.f15364a);
        }
        new a4(this.f15367d).a(this.f15364a);
        this.f15364a.setHasShown(true);
    }

    private void d(String str, Map map) {
        e(b8.d(str, map));
    }

    public void e(String str) {
        a(str, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.applovin.impl.adview.g gVar, Runnable runnable) {
        r7.a(gVar, 400L, new G0(gVar, runnable, 1));
    }

    private void b(String str, Map map) {
        e(b8.b(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z3, Void r22, Void r32) {
        if (z3) {
            return;
        }
        f("app_relaunch_bring_to_front_failed");
    }

    private g4 a(long j) {
        g4 g4Var = new g4("bringAdActivityToFront");
        e eVar = new e(g4Var);
        this.f15365b.e().a(eVar);
        Intent intent = new Intent(this.f15367d, (Class<?>) AppLovinFullscreenActivity.class);
        intent.setFlags(131072);
        this.f15367d.startActivity(intent);
        a(new F0.F(16, this, eVar, g4Var), j);
        return g4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.applovin.impl.adview.g gVar, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new G0(gVar, runnable, 2));
    }

    public void c(long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds...");
        }
        this.f15359I = t6.a(j, this.f15365b, new J0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AbstractC1085b abstractC1085b, g4 g4Var) {
        this.f15365b.e().b(abstractC1085b);
        if (g4Var.c()) {
            return;
        }
        g4Var.a((Object) null);
    }

    private void c(String str, Map map) {
        e(b8.c(str, map));
    }

    public boolean a(boolean z3) {
        List listA = a7.a(z3, this.f15364a, this.f15365b, this.f15367d);
        if (listA.isEmpty()) {
            return false;
        }
        if (((Boolean) this.f15365b.a(l4.s5)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + listA);
            }
            if (((Boolean) this.f15365b.a(l4.f14602v5)).booleanValue()) {
                AppLovinAdDisplayListener appLovinAdDisplayListener = this.f15357F;
                if (appLovinAdDisplayListener instanceof f2) {
                    l2.a(appLovinAdDisplayListener, "Missing ad resources");
                }
            } else {
                h2.a(this.f15364a, this.f15357F, "Missing ad resources", (Throwable) null, (AppLovinFullscreenActivity) null);
            }
            a("missing_ad_resources");
            String str = "Missing ad resources: " + listA;
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("error_message", str);
            CollectionUtils.putStringIfValid("details", "Failing ad display", mapHashMap);
            this.f15365b.E().a(y1.f16347r0, "missingCachedAdResources", mapHashMap);
            HashMap<String, String> mapHashMap2 = CollectionUtils.hashMap("source", "missingCachedAdResources");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap2);
            this.f15365b.g().a(y1.f16348s, this.f15364a, mapHashMap2);
            return ((Boolean) this.f15365b.a(l4.f14594u5)).booleanValue();
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + listA);
        }
        this.f15364a.S0();
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("error_message", "Missing ad resources: " + listA, map);
        CollectionUtils.putStringIfValid("details", "Streaming ad", map);
        this.f15365b.E().a(y1.f16347r0, "missingCachedAdResources", map);
        return false;
    }

    public void a(String str) {
        this.f15380s = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f15374m;
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "Dismissing ad after " + TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime) + " seconds from source: " + str);
        }
        com.applovin.impl.sdk.ad.b bVar = this.f15364a;
        if (bVar != null) {
            bVar.getAdEventTracker().f();
        }
        this.f15369f.removeCallbacksAndMessages(null);
        a("javascript:al_onPoststitialDismiss();", this.f15364a != null ? r0.G() : 0L);
        if (((Boolean) this.f15365b.a(l4.f14526l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar2 = this.f15364a;
            if (bVar2 != null) {
                bVar2.a(str);
            }
            n();
        }
        m();
        this.f15362L.b();
        if (this.f15371h != null) {
            this.f15365b.q().b(this.f15371h);
        }
        if (this.f15370g != null) {
            this.f15365b.e().b(this.f15370g);
        }
        if (this.f15354C != null) {
            this.f15367d.getContentResolver().unregisterContentObserver(this.f15354C);
            this.f15354C = null;
        }
        if (j()) {
            this.f15367d.finish();
            return;
        }
        this.f15365b.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f15365b.O().a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        s();
    }

    public void a(Configuration configuration) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    public void a(int i7, KeyEvent keyEvent) {
        if (this.f15366c == null || !com.applovin.impl.sdk.o.a()) {
            return;
        }
        this.f15366c.d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i7 + ", " + keyEvent);
    }

    public void a(String str, long j) {
        if (j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        a(new H0(this, str, 1), j);
    }

    public void a(com.applovin.impl.adview.g gVar, long j, Runnable runnable) {
        if (j >= ((Long) this.f15365b.a(l4.f14401U1)).longValue()) {
            return;
        }
        this.f15360J = t6.a(TimeUnit.SECONDS.toMillis(j), this.f15365b, new G0(gVar, runnable, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.adview.g gVar, Runnable runnable) {
        gVar.bringToFront();
        runnable.run();
    }

    public void a(int i7, boolean z3, boolean z7, long j) {
        if (!this.f15377p && this.f15375n.compareAndSet(false, true)) {
            if (this.f15364a.hasVideoUrl() || i()) {
                l2.a(this.f15358G, this.f15364a, i7, z7);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f15374m;
            this.f15365b.k().trackVideoEnd(this.f15364a, TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime), i7, z3);
            long jElapsedRealtime2 = this.f15378q != -1 ? SystemClock.elapsedRealtime() - this.f15378q : -1L;
            this.f15365b.k().trackFullScreenAdClosed(this.f15364a, jElapsedRealtime2, this.f15385x, j, this.f15353B, this.f15352A);
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f15366c;
                StringBuilder sb2 = new StringBuilder("Video ad ended at percent: ");
                sb2.append(i7);
                sb2.append("%, elapsedTime: ");
                sb2.append(jElapsedRealtime);
                AbstractC4549a.p(sb2, "ms, skipTimeMillis: ", j, "ms, closeTimeMillis: ");
                oVar.a("AppLovinFullscreenActivity", Z1.a.g(jElapsedRealtime2, "ms", sb2));
            }
        }
    }

    @Override // com.applovin.impl.adview.a.b
    public void a(com.applovin.impl.adview.a aVar) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.f15361K = true;
    }

    public void a(boolean z3, long j) {
        if (this.f15364a.T0()) {
            a(z3 ? "javascript:al_mute();" : "javascript:al_unmute();", j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (((Boolean) this.f15365b.a(l4.f14349M0)).booleanValue()) {
            this.f15365b.H().c(this.f15364a, com.applovin.impl.sdk.k.o());
        }
        Map mapA = a2.a((AppLovinAdImpl) this.f15364a);
        mapA.putAll(a2.a(this.f15364a));
        this.f15365b.E().d(y1.f16345q0, mapA);
        if (((Boolean) this.f15365b.a(l4.f14372P5)).booleanValue()) {
            y();
        }
        if (((Boolean) this.f15365b.a(l4.f14347L5)).booleanValue()) {
            a("black_view_auto_dismiss");
            return;
        }
        this.f15363M = ((Boolean) this.f15365b.a(l4.f14354M5)).booleanValue();
        if (((Boolean) this.f15365b.a(l4.N5)).booleanValue()) {
            B();
        }
    }

    private void a(String str, Map map) {
        e(b8.a(str, map));
    }

    public void a(Runnable runnable, long j) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j, this.f15369f);
    }
}
