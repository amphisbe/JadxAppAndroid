package com.applovin.impl.mediation.ads;

import F0.F;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.AbstractC1104k0;
import com.applovin.impl.C1099i;
import com.applovin.impl.EnumC1097h;
import com.applovin.impl.N;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q2;
import com.applovin.impl.r;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s2;
import com.applovin.impl.s7;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t7;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdViewImpl extends com.applovin.impl.mediation.ads.a implements f.a, t7.a, C1099i.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14768A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14769B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14770C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f14771D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MaxAdView f14773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f14775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f14776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s2 f14777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f14778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f14779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MaxAdViewConfiguration f14780i;
    private final b j;
    private final d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.applovin.impl.sdk.f f14781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s7 f14782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final t7 f14783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f14784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f14785p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private s2 f14786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MaxAd f14787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14790u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicBoolean f14791v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14792w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14794y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14795z;

    public class b extends c {
        private b() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdLoadFailed(adUnitId=");
                sb2.append(str);
                sb2.append(", error=");
                sb2.append(maxError);
                sb2.append("), listener=");
                N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str2);
            }
            l2.a(MaxAdViewImpl.this.adListener, str, maxError, true);
            MaxAdViewImpl.this.a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.a()) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.a(maxAdViewImpl.tag, "Precache ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.X().destroyAd(maxAd);
                return;
            }
            s2 s2Var = (s2) maxAd;
            s2Var.g(MaxAdViewImpl.this.f14778g);
            s2Var.f(MaxAdViewImpl.this.f14779h);
            if (s2Var.y() == null) {
                MaxAdViewImpl.this.sdk.X().destroyAd(s2Var);
                onAdLoadFailed(s2Var.getAdUnitId(), new MaxErrorImpl(-5001, "Ad view not fully loaded"));
                return;
            }
            if (s2Var.p0()) {
                long jK0 = s2Var.k0();
                MaxAdViewImpl.this.sdk.O();
                if (o.a()) {
                    o oVarO = MaxAdViewImpl.this.sdk.O();
                    String str = MaxAdViewImpl.this.tag;
                    StringBuilder sbR = AbstractC3879d.r(jK0, "Scheduling banner ad refresh ", " milliseconds from now for '");
                    sbR.append(MaxAdViewImpl.this.adUnitId);
                    sbR.append("'...");
                    oVarO.a(str, sbR.toString());
                }
                MaxAdViewImpl.this.f14781l.a(jK0);
                if (MaxAdViewImpl.this.f14781l.g() || MaxAdViewImpl.this.f14790u) {
                    o oVar2 = MaxAdViewImpl.this.logger;
                    if (o.a()) {
                        MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                        maxAdViewImpl2.logger.a(maxAdViewImpl2.tag, "Pausing ad refresh for publisher");
                    }
                    MaxAdViewImpl.this.f14781l.j();
                }
            }
            o oVar3 = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl3 = MaxAdViewImpl.this;
                o oVar4 = maxAdViewImpl3.logger;
                String str2 = maxAdViewImpl3.tag;
                StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                sb2.append(maxAd);
                sb2.append("), listener=");
                N.w(sb2, MaxAdViewImpl.this.adListener, oVar4, str2);
            }
            l2.f(MaxAdViewImpl.this.adListener, maxAd, true);
            MaxAdViewImpl.this.d(s2Var);
        }
    }

    public abstract class c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, a.InterfaceC0025a {
        private c() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f14786q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdClicked(ad=");
                    sb2.append(maxAd);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.a(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(((Boolean) MaxAdViewImpl.this.sdk.a(g3.f13996y7)).booleanValue() ? MaxAdViewImpl.this.f14787r : MaxAdViewImpl.this.f14786q)) {
                MaxAdViewImpl.this.f14787r = null;
                if ((MaxAdViewImpl.this.f14786q.q0() || MaxAdViewImpl.this.f14769B) && MaxAdViewImpl.this.f14788s) {
                    MaxAdViewImpl.this.f14788s = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdViewAdListener.onAdCollapsed(ad=");
                    sb2.append(maxAd);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.b(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.f14786q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb2.append(maxAd);
                    sb2.append(", error=");
                    sb2.append(maxError);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.a(MaxAdViewImpl.this.adListener, maxAd, maxError, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f14786q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdDisplayed(ad=");
                    sb2.append(maxAd);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.c(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f14786q)) {
                if (((Boolean) MaxAdViewImpl.this.sdk.a(g3.f13996y7)).booleanValue()) {
                    MaxAdViewImpl.this.f14787r = maxAd;
                }
                if ((MaxAdViewImpl.this.f14786q.q0() || MaxAdViewImpl.this.f14769B) && !MaxAdViewImpl.this.f14781l.g()) {
                    MaxAdViewImpl.this.f14788s = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdViewAdListener.onAdExpanded(ad=");
                    sb2.append(maxAd);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.d(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f14786q)) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    o oVar2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdHidden(ad=");
                    sb2.append(maxAd);
                    sb2.append("), listener=");
                    N.w(sb2, MaxAdViewImpl.this.adListener, oVar2, str);
                }
                l2.e(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                o oVar2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("MaxAdRequestListener.onAdRequestStarted(adUnitId=", str, "), listener=");
                sbK.append(MaxAdViewImpl.this.requestListener);
                oVar2.a(str2, sbK.toString());
            }
            l2.a(MaxAdViewImpl.this.requestListener, str, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.a(maxAdViewImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.revenueListener);
            }
            l2.a(MaxAdViewImpl.this.revenueListener, maxAd, true);
        }
    }

    public class d extends c {
        private d() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            o oVar = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.a(maxAdViewImpl.tag, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (!MaxAdViewImpl.this.f14793x) {
                o oVar = MaxAdViewImpl.this.logger;
                if (o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.a(maxAdViewImpl.tag, "Successfully precached ad for refresh");
                }
                if (((Boolean) MaxAdViewImpl.this.sdk.a(g3.f13981e7)).booleanValue()) {
                    MaxAdViewImpl.this.b(maxAd);
                    return;
                } else {
                    MaxAdViewImpl.this.a(maxAd);
                    return;
                }
            }
            o oVar2 = MaxAdViewImpl.this.logger;
            if (o.a()) {
                MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                maxAdViewImpl2.logger.a(maxAdViewImpl2.tag, "Ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
            }
            MaxAdViewImpl.this.sdk.X().destroyAd(maxAd);
        }
    }

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration, MaxAdView maxAdView, View view, Context context) {
        super(str, maxAdFormat, "MaxAdView", AppLovinSdk.getInstance(context).a());
        this.f14774c = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.f14776e = Long.MAX_VALUE;
        this.f14784o = new Object();
        this.f14785p = new Object();
        this.f14786q = null;
        this.f14787r = null;
        this.f14791v = new AtomicBoolean();
        this.f14793x = false;
        this.f14772a = context.getApplicationContext();
        this.f14773b = maxAdView;
        this.f14775d = view;
        this.j = new b();
        this.k = new d();
        this.f14781l = new com.applovin.impl.sdk.f(this.sdk, this);
        this.f14782m = new s7(maxAdView, this.sdk);
        this.f14783n = new t7(maxAdView, this.sdk, this);
        this.f14780i = maxAdViewConfiguration;
        this.sdk.j().a(this);
        if (maxAdViewConfiguration != null && maxAdViewConfiguration.getAdaptiveType() != MaxAdViewConfiguration.AdaptiveType.NONE) {
            setExtraParameter("adaptive_banner", Boolean.toString(true));
            setLocalExtraParameter("adaptive_banner_type", maxAdViewConfiguration.getAdaptiveType().toString());
            int adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth();
            if (adaptiveWidth > 0) {
                setLocalExtraParameter("adaptive_banner_width", Integer.valueOf(adaptiveWidth));
            }
            int inlineMaximumHeight = maxAdViewConfiguration.getInlineMaximumHeight();
            if (inlineMaximumHeight > 0) {
                setLocalExtraParameter("inline_adaptive_banner_max_height", Integer.valueOf(inlineMaximumHeight));
            }
        }
        if (o.a()) {
            this.logger.a(this.tag, "Created new MaxAdView (" + this + ")");
        }
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void destroy() {
        if (((Boolean) this.sdk.a(g3.f13982f7)).booleanValue()) {
            AppLovinSdkUtils.runOnUiThread(new com.applovin.impl.mediation.ads.c(this, 0));
        } else {
            g();
        }
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.f14778g;
    }

    public void loadAd() {
        loadAd(EnumC1097h.PUBLISHER_INITIATED);
    }

    @Override // com.applovin.impl.sdk.f.a
    public void onAdRefresh() {
        if (((Boolean) this.sdk.a(g3.f13981e7)).booleanValue()) {
            f();
        } else {
            e();
        }
    }

    @Override // com.applovin.impl.C1099i.b
    public void onCreativeIdGenerated(String str, String str2) {
        s2 s2Var = this.f14786q;
        if (s2Var != null && s2Var.O().equalsIgnoreCase(str)) {
            this.f14786q.h(str2);
            l2.b(this.adReviewListener, str2, this.f14786q);
            return;
        }
        s2 s2Var2 = this.f14777f;
        if (s2Var2 == null || !s2Var2.O().equalsIgnoreCase(str)) {
            return;
        }
        this.f14777f.h(str2);
    }

    @Override // com.applovin.impl.t7.a
    public void onLogVisibilityImpression() {
        a(this.f14786q, this.f14782m.a(this.f14786q));
    }

    public void onWindowVisibilityChanged(int i7) {
        if (((Boolean) this.sdk.a(g3.f13978b7)).booleanValue() && this.f14781l.h()) {
            if (r7.b(i7)) {
                if (o.a()) {
                    this.logger.a(this.tag, "Ad view visible");
                }
                this.f14781l.d();
            } else {
                if (o.a()) {
                    this.logger.a(this.tag, "Ad view hidden");
                }
                this.f14781l.c();
            }
        }
    }

    public void setCustomData(String str) {
        if (this.f14786q != null && o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Setting custom data (", str, ") for Ad Unit ID (");
            sbK.append(this.adUnitId);
            sbK.append(") after an ad has been loaded already.");
            oVar.k(str2, sbK.toString());
        }
        a7.b(str, this.tag);
        this.f14779h = str;
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        a(str, str2);
    }

    public void setPlacement(String str) {
        if (this.f14786q != null && o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Setting placement (", str, ") for Ad Unit ID (");
            sbK.append(this.adUnitId);
            sbK.append(") after an ad has been loaded already.");
            oVar.k(str2, sbK.toString());
        }
        this.f14778g = str;
    }

    public void setPublisherBackgroundColor(int i7) {
        this.f14776e = i7;
    }

    public void startAutoRefresh() {
        this.f14790u = false;
        if (!this.f14781l.g()) {
            if (o.a()) {
                this.logger.a(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
                return;
            }
            return;
        }
        this.f14781l.m();
        if (o.a()) {
            this.logger.a(this.tag, "Resumed auto-refresh with remaining time: " + this.f14781l.b() + "ms");
        }
    }

    public void stopAutoRefresh() {
        if (this.f14786q == null) {
            if (this.f14794y || ((Boolean) this.sdk.a(g3.f13980d7)).booleanValue()) {
                this.f14790u = true;
                return;
            } else {
                o.j(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
                return;
            }
        }
        if (o.a()) {
            this.logger.a(this.tag, "Pausing auto-refresh with remaining time: " + this.f14781l.b() + "ms");
        }
        this.f14781l.j();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MaxAdView{adUnitId='");
        sb2.append(this.adUnitId);
        sb2.append("', adListener=");
        Object obj = this.adListener;
        if (obj == this.f14773b) {
            obj = "this";
        }
        sb2.append(obj);
        sb2.append(", isDestroyed=");
        return Z1.a.o(sb2, a(), '}');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(s2 s2Var) {
        AppLovinSdkUtils.runOnUiThread(new com.applovin.impl.mediation.ads.d(this, s2Var, 0));
    }

    private void e() {
        this.f14791v.set(false);
        if (this.f14777f != null) {
            i();
            return;
        }
        if (!b()) {
            if (o.a()) {
                this.logger.a(this.tag, "Refreshing ad from network...");
            }
            loadAd(EnumC1097h.REFRESH);
        } else if (this.f14789t) {
            if (o.a()) {
                this.logger.a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
            }
            loadAd(EnumC1097h.REFRESH);
        } else {
            if (o.a()) {
                this.logger.b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.f14791v.set(true);
        }
    }

    private void f() {
        boolean z3;
        boolean z7;
        synchronized (this.f14785p) {
            try {
                z3 = false;
                this.f14791v.set(false);
                z7 = this.f14777f != null;
                if (!z7) {
                    if (b()) {
                        if (!this.f14789t) {
                            if (o.a()) {
                                this.logger.b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
                            }
                            this.f14791v.set(true);
                        } else if (o.a()) {
                            this.logger.a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                        }
                    } else if (o.a()) {
                        this.logger.a(this.tag, "Refreshing ad from network...");
                    }
                    z3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            i();
        } else if (z3) {
            loadAd(EnumC1097h.REFRESH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        h();
        if (this.f14777f != null) {
            this.sdk.X().destroyAd(this.f14777f);
        }
        synchronized (this.f14784o) {
            this.f14793x = true;
        }
        this.f14781l.a();
        this.sdk.j().b(this);
        if (this.sdk.R() != null) {
            this.sdk.R().c(this.adUnitId, this.f14774c);
        } else {
            this.sdk.Q().c(this.adUnitId, this.f14774c);
        }
        super.destroy();
    }

    private void h() {
        s2 s2Var;
        MaxAdView maxAdView = this.f14773b;
        if (maxAdView != null) {
            r.a(maxAdView, this.f14775d);
        }
        this.f14783n.b();
        synchronized (this.f14784o) {
            s2Var = this.f14786q;
        }
        MaxAd maxAd = this.f14787r;
        if (maxAd != null && maxAd.equals(s2Var)) {
            if (o.a()) {
                this.logger.a(this.tag, "Collapsing ad manually for removed ad.");
            }
            l2.b(this.j, maxAd);
        }
        if (s2Var != null) {
            this.sdk.X().destroyAd(s2Var);
        }
    }

    private void i() {
        if (o.a()) {
            this.logger.a(this.tag, "Rendering for cached ad: " + this.f14777f + "...");
        }
        this.j.onAdLoaded(this.f14777f);
        this.f14777f = null;
    }

    public void loadAd(EnumC1097h enumC1097h) {
        if (o.a()) {
            this.logger.a(this.tag, "" + this + " Loading ad for " + this.adUnitId + "...");
        }
        boolean z3 = this.f14794y || ((Boolean) this.sdk.a(g3.f13980d7)).booleanValue();
        if (z3 && !this.f14781l.g() && this.f14781l.h()) {
            o.h(this.tag, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.f14781l.b()) + " seconds.");
            return;
        }
        if (!z3) {
            if (o.a()) {
                this.logger.a(this.tag, "Loading ad...");
            }
            a(enumC1097h, this.j);
        } else if (this.f14777f != null) {
            if (o.a()) {
                this.logger.a(this.tag, "Rendering cached ad");
            }
            i();
        } else if (this.f14792w) {
            if (o.a()) {
                this.logger.a(this.tag, "Waiting for precache ad to load to render");
            }
            this.f14791v.set(true);
        } else {
            if (o.a()) {
                this.logger.a(this.tag, "Loading ad...");
            }
            a(enumC1097h, this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(s2 s2Var) {
        View viewY = s2Var.y();
        String str = viewY == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.f14773b;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            if (o.a()) {
                this.logger.b(this.tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            if (o.a()) {
                o oVar = this.logger;
                String str2 = this.tag;
                StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb2.append(s2Var);
                sb2.append(", error=");
                sb2.append(maxErrorImpl);
                sb2.append("), listener=");
                N.w(sb2, this.adListener, oVar, str2);
            }
            l2.a(this.adListener, (MaxAd) s2Var, (MaxError) maxErrorImpl, true);
            this.sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, s2Var);
            return;
        }
        h();
        a((q2) s2Var);
        if (s2Var.j0()) {
            this.f14783n.a(s2Var);
        }
        maxAdView.setDescendantFocusability(393216);
        if (s2Var.l0() != Long.MAX_VALUE) {
            this.f14775d.setBackgroundColor((int) s2Var.l0());
        } else {
            long j = this.f14776e;
            if (j != Long.MAX_VALUE) {
                this.f14775d.setBackgroundColor((int) j);
            } else {
                this.f14775d.setBackgroundColor(0);
            }
        }
        maxAdView.addView(viewY);
        a(viewY, s2Var);
        this.sdk.z().d(s2Var);
        c(s2Var);
        synchronized (this.f14784o) {
            this.f14786q = s2Var;
        }
        if (o.a()) {
            this.logger.a(this.tag, "Scheduling impression for ad manually...");
        }
        this.sdk.X().processRawAdImpression(s2Var, this.j);
        if (StringUtils.isValidString(this.f14786q.getAdReviewCreativeId())) {
            l2.a(this.adReviewListener, this.f14786q.getAdReviewCreativeId(), (MaxAd) this.f14786q, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new com.applovin.impl.mediation.ads.d(this, s2Var, 1), s2Var.n0());
    }

    private void d() {
        if (b()) {
            if (o.a()) {
                this.logger.a(this.tag, "Scheduling refresh precache request now");
            }
            this.f14792w = true;
            this.sdk.q0().a((w4) new f6(this.sdk, "loadMaxAdForPrecacheRequest", new com.applovin.impl.mediation.ads.c(this, 1)), r5.b.MEDIATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (o.a()) {
            this.logger.a(this.tag, "Loading ad for precache request...");
        }
        a(EnumC1097h.SEQUENTIAL_OR_PRECACHE, this.k);
    }

    private void a(EnumC1097h enumC1097h, a.InterfaceC0025a interfaceC0025a) {
        if (a()) {
            boolean zC = a7.c(this.sdk);
            this.sdk.E().a(y1.f16357w0, "attemptingToLoadDestroyedAdView", CollectionUtils.hashMap("details", "debug=" + zC));
            if (!zC) {
                o.h(this.tag, "Failed to load new ad - this instance is already destroyed");
                return;
            } else {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        AppLovinSdkUtils.runOnUiThread(true, new F(14, this, interfaceC0025a, enumC1097h));
    }

    private void c(s2 s2Var) {
        int height = this.f14773b.getHeight();
        int width = this.f14773b.getWidth();
        if (height > 0 || width > 0) {
            int iPxToDp = AppLovinSdkUtils.pxToDp(this.f14772a, height);
            int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f14772a, width);
            MaxAdFormat format = s2Var.getFormat();
            int height2 = (this.f14771D ? format.getAdaptiveSize(iPxToDp2, this.f14773b.getContext()) : format.getSize()).getHeight();
            int iMin = Math.min(format.getSize().getWidth(), AbstractC1104k0.b(this.f14772a).x);
            if (iPxToDp < height2 || iPxToDp2 < iMin) {
                StringBuilder sbS = AbstractC3879d.s("\n**************************************************\n`MaxAdView` size ", iPxToDp2, TextureRenderKeys.KEY_IS_X, iPxToDp, " dp smaller than required ");
                AbstractC3879d.u(iMin, this.f14771D ? "adaptive " : "", "size: ", TextureRenderKeys.KEY_IS_X, sbS);
                String strP = AbstractC3879d.p(sbS, height2, " dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
                if (o.a()) {
                    this.logger.b("AppLovinSdk", strP);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a.InterfaceC0025a interfaceC0025a, EnumC1097h enumC1097h) {
        int adaptiveWidth;
        s2 s2Var = this.f14786q;
        if (s2Var != null) {
            long jA = this.f14782m.a(s2Var);
            this.extraParameters.put("visible_ad_ad_unit_id", this.f14786q.getAdUnitId());
            this.extraParameters.put("viewability_flags", Long.valueOf(jA));
        } else {
            this.extraParameters.remove("visible_ad_ad_unit_id");
            this.extraParameters.remove("viewability_flags");
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f14773b.getContext(), this.f14773b.getWidth());
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f14773b.getContext(), this.f14773b.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(iPxToDp));
        this.extraParameters.put("viewport_height", Integer.valueOf(iPxToDp2));
        this.extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.f14781l.g() || this.f14790u));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.f14795z));
        MaxAdViewConfiguration maxAdViewConfiguration = this.f14780i;
        if (maxAdViewConfiguration != null && (adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth()) > 0 && iPxToDp != adaptiveWidth) {
            o.j(this.tag, AbstractC4549a.f("The requested adaptive ad view width (", adaptiveWidth, " dp) is different from the MaxAdView width (", iPxToDp, " dp)."));
        }
        if (o.a()) {
            this.logger.a(this.tag, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + interfaceC0025a + "...");
        }
        this.sdk.X().loadAd(this.adUnitId, this.f14774c, this.adFormat, enumC1097h, this.localExtraParameters, this.extraParameters, this.f14772a, interfaceC0025a);
    }

    private void a(String str, String str2) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(str)) {
            if (o.a()) {
                Z1.a.y("Updated allow immediate auto-refresh pause and ad load to: ", str2, this.logger, this.tag);
            }
            this.f14794y = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_auto_retries".equalsIgnoreCase(str)) {
            if (o.a()) {
                Z1.a.y("Updated disable auto-retries to: ", str2, this.logger, this.tag);
            }
            this.f14795z = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_precache".equalsIgnoreCase(str)) {
            if (o.a()) {
                Z1.a.y("Updated precached disabled to: ", str2, this.logger, this.tag);
            }
            this.f14768A = Boolean.parseBoolean(str2);
            return;
        }
        if ("should_stop_auto_refresh_on_ad_expand".equals(str)) {
            if (o.a()) {
                Z1.a.y("Updated should stop auto-refresh on ad expand to: ", str2, this.logger, this.tag);
            }
            this.f14769B = Boolean.parseBoolean(str2);
        } else if ("force_precache".equals(str)) {
            if (o.a()) {
                Z1.a.y("Updated force precache to: ", str2, this.logger, this.tag);
            }
            this.f14770C = Boolean.parseBoolean(str2);
        } else if ("adaptive_banner".equalsIgnoreCase(str)) {
            if (o.a()) {
                Z1.a.y("Updated is adaptive banner to: ", str2, this.logger, this.tag);
            }
            if (this.f14780i == null) {
                o.h(this.tag, "You configured adaptive banners incorrectly by setting extra parameters to the MaxAdView! Please configure adaptive banners via MaxAdViewConfiguration instead. Learn more: https://developers.applovin.com/en/max/android/ad-formats/banner-and-mrec-ads#adaptive-banners");
            }
            this.f14771D = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MaxAd maxAd) {
        boolean zCompareAndSet;
        this.f14792w = false;
        synchronized (this.f14785p) {
            try {
                zCompareAndSet = this.f14791v.compareAndSet(true, false);
                if (!zCompareAndSet) {
                    if (o.a()) {
                        this.logger.a(this.tag, "Saving precache ad...");
                    }
                    s2 s2Var = (s2) maxAd;
                    this.f14777f = s2Var;
                    s2Var.g(this.f14778g);
                    this.f14777f.f(this.f14779h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zCompareAndSet) {
            if (o.a()) {
                this.logger.a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
        }
    }

    private boolean b() {
        if (this.f14768A) {
            return false;
        }
        return ((Boolean) this.sdk.a(g3.f13986k7)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s2 s2Var) {
        long jA = this.f14782m.a(s2Var);
        if (!s2Var.j0()) {
            a(s2Var, jA);
        }
        a(jA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MaxError maxError) {
        if (a()) {
            if (o.a()) {
                this.logger.a(this.tag, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
                return;
            }
            return;
        }
        if (this.sdk.c(g3.f13975X6).contains(String.valueOf(maxError.getCode()))) {
            this.sdk.O();
            if (o.a()) {
                this.sdk.O().a(this.tag, "Ignoring banner ad refresh for error code " + maxError.getCode());
                return;
            }
            return;
        }
        if (!this.f14790u && !this.f14781l.g()) {
            this.f14789t = true;
            this.f14792w = false;
            long jLongValue = ((Long) this.sdk.a(g3.f13974W6)).longValue();
            if (jLongValue >= 0) {
                this.sdk.O();
                if (o.a()) {
                    o oVarO = this.sdk.O();
                    String str = this.tag;
                    StringBuilder sbR = AbstractC3879d.r(jLongValue, "Scheduling failed banner ad refresh ", " milliseconds from now for '");
                    sbR.append(this.adUnitId);
                    sbR.append("'...");
                    oVarO.a(str, sbR.toString());
                }
                this.f14781l.a(jLongValue);
                return;
            }
            return;
        }
        if (this.f14792w) {
            if (o.a()) {
                this.logger.a(this.tag, "Refresh precache failed when auto-refresh is stopped");
            }
            this.f14792w = false;
        }
        if (this.f14791v.get()) {
            if (o.a()) {
                o oVar = this.logger;
                String str2 = this.tag;
                StringBuilder sb2 = new StringBuilder("Refresh precache failed - MaxAdListener.onAdLoadFailed(adUnitId=");
                sb2.append(this.adUnitId);
                sb2.append(", error=");
                sb2.append(maxError);
                sb2.append("), listener=");
                N.w(sb2, this.adListener, oVar, str2);
            }
            l2.a(this.adListener, this.adUnitId, maxError, true);
        }
    }

    private void a(View view, s2 s2Var) {
        int iO0 = s2Var.o0();
        int iM0 = s2Var.m0();
        int iDpToPx = iO0 == -1 ? -1 : AppLovinSdkUtils.dpToPx(view.getContext(), iO0);
        int iDpToPx2 = iM0 != -1 ? AppLovinSdkUtils.dpToPx(view.getContext(), iM0) : -1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx2);
        } else {
            layoutParams.width = iDpToPx;
            layoutParams.height = iDpToPx2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (o.a()) {
                this.logger.a(this.tag, AbstractC4549a.f("Pinning ad view to MAX ad view with width: ", iDpToPx, " and height: ", iDpToPx2, "."));
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int i7 : r7.a(this.f14773b.getGravity(), 10, 14)) {
                layoutParams2.addRule(i7);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    private void a(s2 s2Var, long j) {
        if (o.a()) {
            this.logger.a(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.X().processViewabilityAdImpressionPostback(s2Var, j, this.j);
    }

    private void a(long j) {
        if (a7.a(j, ((Long) this.sdk.a(g3.f13985j7)).longValue()) && !this.f14770C) {
            if (o.a()) {
                this.logger.a(this.tag, "Undesired flags matched - current: " + Long.toBinaryString(j) + ", undesired: " + Long.toBinaryString(j));
            }
            if (o.a()) {
                this.logger.a(this.tag, "Waiting for refresh timer to manually fire request");
            }
            this.f14789t = true;
            return;
        }
        if (o.a()) {
            this.logger.a(this.tag, "No undesired viewability flags matched or forcing precache - scheduling viewability");
        }
        this.f14789t = false;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MaxAd maxAd) {
        this.f14792w = false;
        if (this.f14791v.compareAndSet(true, false)) {
            if (o.a()) {
                this.logger.a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
            return;
        }
        if (o.a()) {
            this.logger.a(this.tag, "Saving precache ad...");
        }
        s2 s2Var = (s2) maxAd;
        this.f14777f = s2Var;
        s2Var.g(this.f14778g);
        this.f14777f.f(this.f14779h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        boolean z3;
        synchronized (this.f14784o) {
            z3 = this.f14793x;
        }
        return z3;
    }
}
