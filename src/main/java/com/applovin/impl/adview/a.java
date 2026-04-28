package com.applovin.impl.adview;

import F0.F;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import c0.RunnableC1022d;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC1095g;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.adview.k;
import com.applovin.impl.b8;
import com.applovin.impl.f2;
import com.applovin.impl.f6;
import com.applovin.impl.h4;
import com.applovin.impl.i1;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.n2;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u3;
import com.applovin.impl.x1;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class a implements AppLovinCommunicatorSubscriber, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile AppLovinAdLoadListener f13558A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile AppLovinAdDisplayListener f13559B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private volatile AppLovinAdViewEventListener f13560C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile AppLovinAdClickListener f13561D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f13563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.applovin.impl.sdk.k f13564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppLovinAdServiceImpl f13565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.applovin.impl.sdk.o f13566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AppLovinCommunicator f13567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f13568g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AppLovinAdSize f13570i;
    private String j;
    private o.r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.applovin.impl.adview.c f13571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e f13572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.applovin.impl.adview.b f13573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WebView f13574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private k f13575p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f13576q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f13577r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f13569h = Z1.a.s();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile com.applovin.impl.sdk.ad.b f13578s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile AppLovinAd f13579t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private f f13580u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private f f13581v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicReference f13582w = new AtomicReference();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f13583x = new AtomicBoolean();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile boolean f13584y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile boolean f13585z = false;

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$a, reason: collision with other inner class name */
    public class C0017a extends h4 {
        public C0017a() {
        }

        @Override // com.applovin.impl.h4
        public Map a() {
            return CollectionUtils.hashMap("name", "AdViewController:GAWebView");
        }
    }

    public interface b {
        void a(a aVar);
    }

    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f13573n != null) {
                a.this.f13573n.setVisibility(8);
            }
        }

        public /* synthetic */ c(a aVar, C0017a c0017a) {
            this();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: com.applovin.impl.adview.a$d$a, reason: collision with other inner class name */
        public class C0018a implements k.a {
            public C0018a() {
            }

            @Override // com.applovin.impl.adview.k.a
            public void a() {
                a.this.f13573n.addView(a.this.f13575p, new ViewGroup.LayoutParams(-1, -1));
            }

            @Override // com.applovin.impl.adview.k.a
            public void onFailure() {
                com.applovin.impl.sdk.o unused = a.this.f13566e;
                if (com.applovin.impl.sdk.o.a()) {
                    a.this.f13566e.b("AppLovinAdView", "Watermark failed to render.");
                }
            }
        }

        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f13578s != null) {
                if (a.this.f13573n == null) {
                    com.applovin.impl.sdk.o.h("AppLovinAdView", "Unable to render advertisement for ad #" + a.this.f13578s.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                    l2.a(a.this.f13560C, a.this.f13578s, (AppLovinAdView) null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
                    HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "renderTask");
                    CollectionUtils.putStringIfValid("error_message", "Ad view failed to render due to null adView", mapHashMap);
                    a.this.f13564c.g().a(y1.f16348s, a.this.f13578s, mapHashMap);
                    return;
                }
                a.this.v();
                com.applovin.impl.sdk.o unused = a.this.f13566e;
                if (com.applovin.impl.sdk.o.a()) {
                    a.this.f13566e.a("AppLovinAdView", "Rendering advertisement ad for #" + a.this.f13578s.getAdIdNumber() + "...");
                }
                a.b(a.this.f13573n, a.this.f13578s.getSize(), a.this.f13578s.D0());
                if (a.this.f13575p != null) {
                    r7.c(a.this.f13575p);
                    a.this.f13575p = null;
                }
                x1 x1Var = new x1(a.this.f13569h, a.this.f13564c);
                if (x1Var.c()) {
                    a.this.f13575p = new k(x1Var, a.this.f13562a);
                    a.this.f13575p.a(new C0018a());
                }
                a.this.f13573n.setAdHtmlLoaded(false);
                a.this.f13573n.a(a.this.f13578s);
                if (a.this.f13578s.getSize() == AppLovinAdSize.INTERSTITIAL || a.this.f13585z) {
                    return;
                }
                a.this.f13578s.setHasShown(true);
            }
        }

        public /* synthetic */ d(a aVar, C0017a c0017a) {
            this();
        }
    }

    public static class e implements AppLovinAdLoadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f13590a;

        public e(a aVar, com.applovin.impl.sdk.k kVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("No view specified");
            }
            if (kVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f13590a = aVar;
        }

        private a a() {
            return this.f13590a;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            a aVarA = a();
            if (aVarA != null) {
                aVarA.b(appLovinAd);
            } else {
                com.applovin.impl.sdk.o.h("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i7) {
            a aVarA = a();
            if (aVarA != null) {
                aVarA.b(i7);
            }
        }
    }

    private void E() {
        if (this.f13566e != null && com.applovin.impl.sdk.o.a() && com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "Destroying...");
        }
        b8.b(this.f13573n);
        this.f13573n = null;
        b8.b(this.f13574o);
        this.f13574o = null;
        this.k = null;
        this.f13558A = null;
        this.f13559B = null;
        this.f13561D = null;
        this.f13560C = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f13585z = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        com.applovin.impl.sdk.ad.b bVar = this.f13578s;
        n2 n2Var = new n2();
        n2Var.a().a(bVar).a(i());
        if (!a7.a(bVar.getSize())) {
            n2Var.a().a("Fullscreen Ad Properties").b(bVar);
        }
        n2Var.a(this.f13564c);
        n2Var.a();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", n2Var.toString());
        }
    }

    private void x() {
        if (this.f13578s.b1()) {
            int iC = this.f13564c.q().c();
            if (com.applovin.impl.sdk.i.a(iC)) {
                this.f13573n.a("javascript:al_muteSwitchOn();");
            } else if (iC == 2) {
                this.f13573n.a("javascript:al_muteSwitchOff();");
            }
        }
    }

    private void y() {
        if (a7.a(this.f13570i)) {
            if (((Boolean) this.f13564c.a(l4.f14278C1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
            if (((Boolean) this.f13564c.a(l4.f14286D1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
            }
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
            if (((Boolean) this.f13564c.a(l4.f14294E1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
            }
            if (((Boolean) this.f13564c.a(l4.f14302F1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
            }
        }
    }

    public void A() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "AdView fully watched...");
        }
        b bVar = this.f13568g;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void B() {
        y();
        if (this.f13578s != null && this.f13578s.C0()) {
            AbstractC1095g.a(this.f13573n, this.f13564c);
        }
        b("javascript:al_onAttachedToWindow();");
    }

    public void C() {
        if (this.f13584y) {
            if (this.f13578s == null || !this.f13578s.i1()) {
                l2.b(this.f13559B, this.f13578s);
            }
            if (this.f13578s != null && this.f13578s.isOpenMeasurementEnabled() && a7.a(this.f13578s.getSize())) {
                this.f13578s.getAdEventTracker().f();
            }
            if (this.f13573n != null && this.f13580u != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13566e.a("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                }
                c();
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f13566e.a("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
            }
            b("javascript:al_onDetachedFromWindow();");
        }
    }

    public void D() {
        if (!this.f13584y || this.f13585z) {
            return;
        }
        this.f13585z = true;
    }

    public void F() {
        if (this.f13584y) {
            AppLovinAd appLovinAd = (AppLovinAd) this.f13582w.getAndSet(null);
            if (appLovinAd != null) {
                c(appLovinAd);
            }
            this.f13585z = false;
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "a";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals(appLovinCommunicatorMessage.getTopic())) {
            a(new o(this, 4));
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
        }
        switch (action) {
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
            case "com.applovin.application_paused":
                m();
                break;
            case "com.applovin.application_resumed":
                n();
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                d(action, map);
                break;
        }
    }

    public void w() {
        if ((this.f13562a instanceof i1) && this.f13578s != null && this.f13578s.U() == b.EnumC0030b.DISMISS) {
            ((i1) this.f13562a).dismiss("postitial_click");
        }
    }

    public void z() {
        if (this.f13580u != null || this.f13581v != null) {
            a();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "Ad: " + this.f13578s + " closed.");
        }
        a(this.f13577r);
        l2.b(this.f13559B, this.f13578s);
        this.f13578s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(View view, AppLovinAdSize appLovinAdSize, boolean z3) {
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        String label = appLovinAdSize.getLabel();
        AppLovinAdSize appLovinAdSize2 = AppLovinAdSize.INTERSTITIAL;
        int iApplyDimension = -1;
        int iApplyDimension2 = (label.equals(appLovinAdSize2.getLabel()) || z3) ? -1 : appLovinAdSize.getWidth() == -1 ? displayMetrics.widthPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getWidth(), displayMetrics);
        if (!appLovinAdSize.getLabel().equals(appLovinAdSize2.getLabel()) && !z3) {
            iApplyDimension = appLovinAdSize.getHeight() == -1 ? displayMetrics.heightPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getHeight(), displayMetrics);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = iApplyDimension2;
        layoutParams.height = iApplyDimension;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
        }
        view.setLayoutParams(layoutParams);
    }

    private void c() {
        a(new o(this, 2));
    }

    private void m() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "handleApplicationPaused()");
        }
        b("javascript:al_onAppPaused();");
    }

    private void n() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "handleApplicationResumed()");
        }
        b("javascript:al_onAppResumed();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.f13573n.loadDataWithBaseURL("/", "<html></html>", "text/html", null, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        com.applovin.impl.adview.b bVar;
        d();
        if (this.f13563b == null || (bVar = this.f13573n) == null || bVar.getParent() != null) {
            return;
        }
        this.f13563b.addView(this.f13573n);
        b(this.f13573n, this.f13578s.getSize(), this.f13578s.D0());
        if (this.f13578s.isOpenMeasurementEnabled()) {
            this.f13578s.getAdEventTracker().a((View) this.f13573n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        if (this.f13573n != null && this.f13580u != null) {
            a();
        }
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        if (this.f13580u != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13566e.a("AppLovinAdView", "Detaching expanded ad: " + this.f13580u.b());
            }
            this.f13581v = this.f13580u;
            this.f13580u = null;
            a(this.f13570i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        com.applovin.impl.sdk.ad.a aVarB;
        f fVar = this.f13581v;
        if (fVar == null && this.f13580u == null) {
            return;
        }
        if (fVar != null) {
            aVarB = fVar.b();
            this.f13581v.dismiss();
            this.f13581v = null;
        } else {
            aVarB = this.f13580u.b();
            this.f13580u.dismiss();
            this.f13580u = null;
        }
        l2.a(this.f13560C, aVarB, (AppLovinAdView) this.f13563b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        f().loadUrl("chrome://crash");
    }

    public AppLovinAdViewEventListener e() {
        return this.f13560C;
    }

    public com.applovin.impl.adview.b f() {
        return this.f13573n;
    }

    public com.applovin.impl.sdk.ad.b g() {
        return this.f13578s;
    }

    public o.r h() {
        return this.k;
    }

    public AppLovinAdView i() {
        return (AppLovinAdView) this.f13563b;
    }

    public com.applovin.impl.sdk.k j() {
        return this.f13564c;
    }

    public AppLovinAdSize k() {
        return this.f13570i;
    }

    public String l() {
        return this.j;
    }

    public void u() {
        if (this.f13564c == null || this.f13572m == null || this.f13562a == null || !this.f13584y) {
            com.applovin.impl.sdk.o.i("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        } else {
            this.f13565d.loadNextAd(this.j, this.f13570i, this.f13572m);
        }
    }

    private void d() {
        a(new o(this, 0));
    }

    public void c(int i7) {
        String strA = r7.a(i7);
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "onWindowVisibilityChanged( " + strA + " )");
        }
        b(AbstractC4549a.g("javascript:al_onWindowVisibilityChanged( ", strA, " );"));
    }

    private void d(String str, Map map) {
        a(b8.d(str, map));
    }

    public void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f13558A = appLovinAdLoadListener;
    }

    public void a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f13559B = appLovinAdDisplayListener;
    }

    public void a(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.f13560C = appLovinAdViewEventListener;
    }

    public void a(AppLovinAdClickListener appLovinAdClickListener) {
        this.f13561D = appLovinAdClickListener;
    }

    private void a(AppLovinAdView appLovinAdView, com.applovin.impl.sdk.k kVar, AppLovinAdSize appLovinAdSize, String str, Context context) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (appLovinAdSize != null) {
            this.f13564c = kVar;
            this.f13565d = kVar.k();
            this.f13566e = kVar.O();
            this.f13567f = AppLovinCommunicator.getInstance(context);
            this.f13570i = appLovinAdSize;
            this.j = str;
            if (!(context instanceof AppLovinFullscreenActivity)) {
                context = context.getApplicationContext();
            }
            this.f13562a = context;
            this.f13563b = appLovinAdView;
            this.f13571l = new com.applovin.impl.adview.c(this, kVar);
            C0017a c0017a = null;
            this.f13577r = new c(this, c0017a);
            this.f13576q = new d(this, c0017a);
            this.f13572m = new e(this, kVar);
            a(appLovinAdSize);
            return;
        }
        throw new IllegalArgumentException("No ad size specified");
    }

    public void c(AppLovinAd appLovinAd) {
        a(appLovinAd, (String) null);
    }

    public void c(WebView webView) {
        a(webView, (String) null);
    }

    private void c(String str, Map map) {
        a(b8.c(str, map));
    }

    public void b() {
        a(new o(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView) {
        this.f13578s.getAdEventTracker().c(webView);
        k kVar = this.f13575p;
        if (kVar != null && kVar.a()) {
            s3 adEventTracker = this.f13578s.getAdEventTracker();
            k kVar2 = this.f13575p;
            adEventTracker.b(webView, Collections.singletonList(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier())));
        } else {
            this.f13578s.getAdEventTracker().a((View) webView);
        }
        this.f13578s.getAdEventTracker().h();
        this.f13578s.getAdEventTracker().g();
    }

    public void a(AppLovinAdSize appLovinAdSize) {
        try {
            com.applovin.impl.adview.b bVar = new com.applovin.impl.adview.b(this.f13571l, this.f13564c, this.f13562a);
            this.f13573n = bVar;
            bVar.setBackgroundColor(0);
            this.f13573n.setWillNotCacheDrawing(false);
            this.f13563b.setBackgroundColor(0);
            this.f13563b.addView(this.f13573n);
            a(this.f13573n, appLovinAdSize);
            if (!this.f13584y) {
                a(this.f13577r);
            }
            a(new o(this, 5));
            this.f13584y = true;
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinAdView", "Failed to initialize AdWebView", th);
            this.f13564c.E().a("AppLovinAdView", "initAdWebView", th);
            this.f13583x.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(MotionEvent motionEvent) {
        if (this.f13580u == null && (this.f13578s instanceof com.applovin.impl.sdk.ad.a) && this.f13573n != null) {
            com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) this.f13578s;
            Context context = this.f13562a;
            Activity activityB = context instanceof Activity ? (Activity) context : r7.b(this.f13573n, this.f13564c);
            if (activityB != null && !activityB.isFinishing()) {
                ViewGroup viewGroup = this.f13563b;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f13573n);
                }
                f fVar = new f(aVar, this.f13573n, activityB, this.f13564c);
                this.f13580u = fVar;
                fVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.adview.p
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f13658a.a(dialogInterface);
                    }
                });
                this.f13580u.show();
                l2.c(this.f13560C, this.f13578s, (AppLovinAdView) this.f13563b);
                if (this.f13578s.isOpenMeasurementEnabled()) {
                    this.f13578s.getAdEventTracker().a((View) this.f13580u.c());
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o.h("AppLovinAdView", "Unable to expand ad. No Activity found.");
            Uri uriM = aVar.m();
            if (uriM != null) {
                this.f13565d.trackAndLaunchClick(aVar, i(), this, uriM, motionEvent, null);
            }
            this.f13573n.a("javascript:al_onFailedExpand();");
        }
    }

    private static void a(View view, AppLovinAdSize appLovinAdSize) {
        b(view, appLovinAdSize, false);
    }

    public void a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (context == null) {
            com.applovin.impl.sdk.o.h("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
            return;
        }
        if (appLovinAdSize == null && (appLovinAdSize = com.applovin.impl.r.a(attributeSet)) == null) {
            appLovinAdSize = AppLovinAdSize.BANNER;
        }
        AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        if (appLovinSdk != null) {
            a(appLovinAdView, appLovinSdk.a(), appLovinAdSize2, str, context);
            if (com.applovin.impl.r.b(attributeSet)) {
                u();
            }
        }
    }

    public void b(AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            if (!this.f13585z) {
                c(appLovinAd);
            } else {
                this.f13582w.set(appLovinAd);
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13566e.a("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            }
            a(new RunnableC1022d(7, this, appLovinAd));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.b("AppLovinAdView", "No provided when to the view controller");
        }
        b(-1);
    }

    public void a(String str, Object obj) {
        this.f13569h.put(str, obj);
    }

    public void a(boolean z3) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.a("AppLovinAdView", "onWindowFocusChanged( " + z3 + " )");
        }
        b("javascript:al_onWindowFocusChanged( " + z3 + " );");
    }

    public void a(AppLovinAd appLovinAd, String str) {
        if (appLovinAd != null) {
            a7.b(appLovinAd, this.f13564c);
            if (this.f13584y) {
                if (appLovinAd.getSize() != AppLovinAdSize.INTERSTITIAL) {
                    Map mapA = a2.a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "renderAd", mapA);
                    this.f13564c.g().d(y1.f16342p, mapA);
                }
                com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) a7.a(appLovinAd, this.f13564c);
                if (bVar == null) {
                    com.applovin.impl.sdk.o.h("AppLovinAdView", "Unable to retrieve the loaded ad: " + appLovinAd);
                    l2.a(this.f13559B, "Unable to retrieve the loaded ad");
                    Map mapA2 = a2.a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "noAdToRender", mapA2);
                    CollectionUtils.putStringIfValid("error_message", "Unable to retrieve the loaded ad", mapA2);
                    this.f13564c.g().d(y1.f16348s, mapA2);
                    return;
                }
                if (bVar == this.f13578s) {
                    com.applovin.impl.sdk.o.h("AppLovinAdView", "Attempting to show ad again: " + bVar);
                    if (((Boolean) this.f13564c.a(l4.f14310G1)).booleanValue()) {
                        if (this.f13559B instanceof f2) {
                            l2.a(this.f13559B, "Attempting to show ad again");
                        } else if (!a7.c(this.f13564c)) {
                            this.f13564c.g().a(y1.f16357w0, bVar, CollectionUtils.hashMap("source", "attemptingAdReRender"));
                        } else {
                            throw new IllegalStateException("Attempting to show ad again");
                        }
                    }
                    HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "attemptingAdReRender");
                    CollectionUtils.putStringIfValid("error_message", "Attempting to show ad again", mapHashMap);
                    this.f13564c.g().a(y1.f16348s, bVar, mapHashMap);
                    return;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13566e.a("AppLovinAdView", "Rendering ad #" + bVar.getAdIdNumber() + " (" + bVar.getSize() + ")");
                }
                l2.b(this.f13559B, this.f13578s);
                if (this.f13578s != null && this.f13578s.isOpenMeasurementEnabled()) {
                    this.f13578s.getAdEventTracker().f();
                }
                this.f13582w.set(null);
                this.f13579t = null;
                this.f13578s = bVar;
                if (this.f13578s.I0()) {
                    this.k = this.f13564c.A().a(this);
                    this.f13564c.A().b(this.f13578s.D(), this.k);
                }
                if (!this.f13585z && a7.a(this.f13570i)) {
                    this.f13564c.k().trackImpression(bVar);
                }
                if (this.f13580u != null) {
                    c();
                }
                a(this.f13576q);
                return;
            }
            com.applovin.impl.sdk.o.i("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
            return;
        }
        throw new IllegalArgumentException("No ad specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i7) {
        if (!this.f13585z) {
            a(this.f13577r);
        }
        a(new D.m(i7, 3, this));
    }

    private void b(String str) {
        if (((Boolean) this.f13564c.a(l4.f14278C1)).booleanValue()) {
            a(str);
        }
    }

    private void b(String str, Map map) {
        a(b8.b(str, map));
    }

    public void b(Uri uri) {
        if (this.f13578s != null && this.f13578s.K0() && this.f13574o == null) {
            String queryParameter = uri.getQueryParameter("tracking_id");
            if (TextUtils.isEmpty(queryParameter)) {
                this.f13564c.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13564c.O().b("AppLovinAdView", "Invalid tracking id. Cannot initialize GA");
                    return;
                }
                return;
            }
            WebView webView = new WebView(this.f13562a);
            this.f13574o = webView;
            webView.setWebViewClient(new C0017a());
            this.f13574o.getSettings().setJavaScriptEnabled(true);
            this.f13574o.loadDataWithBaseURL((String) this.f13564c.a(l4.f14307F6), "<html><head><link rel=\"icon\" href=\"data:,\"><G-SCRIPT_TAG></head><body></body></html>".replace("<G-SCRIPT_TAG>", "<script src='https://www.googletagmanager.com/gtag/js?id=<G-TRACKING_ID>'></script><script>window.dataLayer = window.dataLayer || [];function gtag(){dataLayer.push(arguments);}gtag('js', new Date());gtag('config', '<G-TRACKING_ID>')</script>".replace("<G-TRACKING_ID>", queryParameter)), "text/html", "UTF-8", null);
        }
    }

    public void a(WebView webView, String str) {
        if (this.f13578s == null) {
            return;
        }
        a(new t(webView, 2));
        if (!((Boolean) this.f13564c.a(l4.f14405U5)).booleanValue() || (str != null && str.startsWith(this.f13578s.k()))) {
            try {
                if (this.f13578s != this.f13579t) {
                    this.f13579t = this.f13578s;
                    x();
                    this.f13573n.setAdHtmlLoaded(true);
                    if (this.f13559B != null) {
                        this.f13564c.z().d(this.f13578s);
                        if (this.f13578s.E0()) {
                            this.f13564c.g().a(y1.f16346r, this.f13578s, CollectionUtils.hashMap("details", a2.b(this.f13578s)));
                        } else {
                            this.f13564c.g().a(y1.f16344q, this.f13578s);
                            l2.a(this.f13559B, this.f13578s);
                        }
                        if (this.f13578s.c1()) {
                            String str2 = (String) this.f13564c.p0().a(n4.f15101N, "");
                            JSONObject jSONObject = new JSONObject();
                            JsonUtils.putString(jSONObject, "template_browser_package_name", str2);
                            this.f13573n.a("javascript:al_onAdViewRendered(" + jSONObject + ");");
                        } else {
                            this.f13573n.a("javascript:al_onAdViewRendered();");
                        }
                        if (this.f13578s.E0()) {
                            this.f13573n.a("javascript:al_onAdRestored( '" + this.f13578s.h0() + "' );");
                        }
                    }
                    if ((this.f13578s instanceof com.applovin.impl.sdk.ad.a) && this.f13578s.isOpenMeasurementEnabled()) {
                        this.f13564c.q0().a(new f6(this.f13564c, "StartOMSDK", new RunnableC1022d(6, this, webView)), r5.b.OTHER, 500L);
                    }
                }
            } catch (Throwable th) {
                com.applovin.impl.sdk.o.c("AppLovinAdView", "Exception while notifying ad display listener", th);
                com.applovin.impl.sdk.k kVar = this.f13564c;
                if (kVar != null) {
                    kVar.E().a("AppLovinAdView", "onAdHtmlLoaded", th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(WebView webView) {
        webView.setVisibility(0);
    }

    public void a(MotionEvent motionEvent) {
        a(new RunnableC1022d(5, this, motionEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        a();
    }

    public void a() {
        a(new o(this, 1));
    }

    public void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (appLovinAdView != null) {
            this.f13565d.trackAndLaunchClick(bVar, appLovinAdView, this, uri, motionEvent, bundle);
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f13566e.b("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        }
        l2.a(this.f13561D, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAd appLovinAd) {
        if (this.f13583x.compareAndSet(true, false)) {
            a(this.f13570i);
        }
        try {
            if (this.f13558A != null) {
                this.f13558A.adReceived(appLovinAd);
            }
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.h("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
            com.applovin.impl.sdk.k kVar = this.f13564c;
            if (kVar != null) {
                kVar.E().a("AppLovinAdView", "notifyAdLoadedCallback", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i7) {
        try {
            if (this.f13558A != null) {
                this.f13558A.failedToReceiveAd(i7);
            }
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinAdView", "Exception while running app load callback", th);
            com.applovin.impl.sdk.k kVar = this.f13564c;
            if (kVar != null) {
                kVar.E().a("AppLovinAdView", "notifyAdLoadFailedCallback", th);
            }
        }
    }

    private void a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    public void a(b bVar) {
        this.f13568g = bVar;
    }

    private void a(String str, Map map) {
        a(b8.a(str, map));
    }

    private void a(String str) {
        if (this.f13578s == null || this.f13573n == null || !a7.a(this.f13578s.getSize()) || !StringUtils.isValidString(str)) {
            return;
        }
        this.f13573n.a(str);
    }

    public void a(Uri uri) {
        if (this.f13578s == null || !this.f13578s.K0()) {
            return;
        }
        if (this.f13574o == null) {
            this.f13564c.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13564c.O().a("AppLovinAdView", "GA is not initialized. Cannot fire GA event");
                return;
            }
            return;
        }
        String queryParameter = uri.getQueryParameter("event_name");
        String queryParameter2 = uri.getQueryParameter("event_params_json");
        if (TextUtils.isEmpty(queryParameter)) {
            this.f13564c.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13564c.O().a("AppLovinAdView", "Invalid GA event name. Cannot fire GA event");
                return;
            }
            return;
        }
        a(new F(10, this, queryParameter2, queryParameter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2) {
        String strG;
        if (StringUtils.isValidString(str)) {
            strG = AbstractC4549a.i("gtag('event', '", str2, "', ", str, ");");
        } else {
            strG = AbstractC4549a.g("gtag('event', '", str2, "')");
        }
        b8.a(this.f13574o, strG);
    }
}
