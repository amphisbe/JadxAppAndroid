package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.applovin.impl.a3;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.q2;
import com.applovin.impl.r4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.vungle.ads.internal.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f14988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a3 f14989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f14990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MaxAdapter f14991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f14992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q2 f14993i;
    private View j;
    private MaxNativeAd k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MaxNativeAdView f14994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ViewGroup f14995m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MaxAdapterResponseParameters f14997o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f15001s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f14985a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f14996n = new b(this, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f14998p = new AtomicBoolean(true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f14999q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f15000r = new AtomicBoolean(false);

    public class a implements MaxSignalCollectionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r4 f15002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g4 f15003b;

        public a(r4 r4Var, g4 g4Var) {
            this.f15002a = r4Var;
            this.f15003b = g4Var;
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollected(String str) {
            if (this.f15002a.x() && TextUtils.isEmpty(str)) {
                this.f15003b.a(new MaxErrorImpl("Signal is not a valid string"));
            } else {
                this.f15003b.b(str);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollectionFailed(String str) {
            this.f15003b.a(new MaxErrorImpl(str));
        }
    }

    public class b implements MaxInterstitialAdapterListener, MaxAppOpenAdapterListener, MaxRewardedAdapterListener, MaxAdViewAdapterListener, MaxNativeAdAdapterListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediationServiceImpl.b f15005a;

        private b() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked() {
            onAdViewAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAdViewAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded() {
            onAdViewAdExpanded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden() {
            onAdViewAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": adview ad ad failed to load with error: " + maxAdapterError);
            }
            a("onAdViewAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view) {
            onAdViewAdLoaded(view, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked() {
            onAppOpenAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAppOpenAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden() {
            onAppOpenAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": app open ad failed to load with error: " + maxAdapterError);
            }
            a("onAppOpenAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded() {
            onAppOpenAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked() {
            onInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden() {
            onInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad failed to load with error " + maxAdapterError);
            }
            a("onInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded() {
            onInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked() {
            onNativeAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdDisplayed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": native ad displayed with extra info: " + bundle);
            }
            a("onNativeAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": native ad ad failed to load with error: " + maxAdapterError);
            }
            a("onNativeAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": native ad loaded with extra info: " + bundle);
            }
            h.this.k = maxNativeAd;
            c("onNativeAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked() {
            onRewardedAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden() {
            onRewardedAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            a("onRewardedAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded() {
            onRewardedAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onUserRewarded(MaxReward maxReward) {
            onUserRewarded(maxReward, null);
        }

        public /* synthetic */ b(h hVar, a aVar) {
            this();
        }

        private void b(String str, Bundle bundle) {
            if (h.this.f14993i.w().compareAndSet(false, true)) {
                a(str, this.f15005a, new s(this, bundle, 2));
            }
        }

        private void c(String str, Bundle bundle) {
            if (!h.this.f14993i.w().get()) {
                h.this.f15000r.set(true);
                a(str, this.f15005a, new s(this, bundle, 0));
                return;
            }
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.b("MediationAdapterWrapper", h.this.f14990f + ": blocking ad loaded callback for " + h.this.f14993i + " since onAdHidden() has been called");
            }
            h.this.f14986b.u().a(h.this.f14993i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Bundle bundle) {
            this.f15005a.a(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(Bundle bundle) {
            this.f15005a.a(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(Bundle bundle) {
            this.f15005a.a(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(Bundle bundle) {
            this.f15005a.c(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(Bundle bundle) {
            this.f15005a.c(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Bundle bundle) {
            this.f15005a.e(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(Bundle bundle) {
            if (h.this.f14999q.compareAndSet(false, true)) {
                this.f15005a.f(h.this.f14993i, bundle);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad clicked with extra info: " + bundle);
            }
            a("onAdViewAdClicked", this.f15005a, new s(this, bundle, 3));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad collapsed");
            }
            a("onAdViewAdCollapsed", this.f15005a, new u(this, 0));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": adview ad failed to display with error: " + maxAdapterError);
            }
            a("onAdViewAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad displayed with extra info: " + bundle);
            }
            a("onAdViewAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad expanded");
            }
            a("onAdViewAdExpanded", this.f15005a, new s(this, bundle, 9));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad hidden with extra info: " + bundle);
            }
            b("onAdViewAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": adview ad loaded with extra info: " + bundle);
            }
            h.this.j = view;
            c("onAdViewAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": app open ad clicked with extra info: " + bundle);
            }
            a("onAppOpenAdClicked", this.f15005a, new s(this, bundle, 8));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": app open ad display failed with error: " + maxAdapterError);
            }
            a("onAppOpenAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": app open ad displayed with extra info: " + bundle);
            }
            a("onAppOpenAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": app open ad hidden with extra info: " + bundle);
            }
            b("onAppOpenAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": app open ad loaded with extra info: " + bundle);
            }
            c("onAppOpenAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad clicked with extra info: " + bundle);
            }
            a("onInterstitialAdClicked", this.f15005a, new s(this, bundle, 7));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad failed to display with error " + maxAdapterError);
            }
            a("onInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad displayed with extra info: " + bundle);
            }
            a("onInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad hidden with extra info " + bundle);
            }
            b("onInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": interstitial ad loaded with extra info: " + bundle);
            }
            c("onInterstitialAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": native ad clicked");
            }
            a("onNativeAdClicked", this.f15005a, new s(this, bundle, 1));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad clicked with extra info: " + bundle);
            }
            a("onRewardedAdClicked", this.f15005a, new s(this, bundle, 4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.k("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad display failed with error: " + maxAdapterError);
            }
            a("onRewardedAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad displayed with extra info: " + bundle);
            }
            a("onRewardedAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad hidden with extra info: " + bundle);
            }
            b("onRewardedAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded(Bundle bundle) {
            com.applovin.impl.sdk.o unused = h.this.f14987c;
            if (com.applovin.impl.sdk.o.a()) {
                h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": rewarded ad loaded with extra info: " + bundle);
            }
            c("onRewardedAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onUserRewarded(MaxReward maxReward, Bundle bundle) {
            if (h.this.f14993i instanceof t2) {
                t2 t2Var = (t2) h.this.f14993i;
                if (t2Var.m0().compareAndSet(false, true)) {
                    com.applovin.impl.sdk.o unused = h.this.f14987c;
                    if (com.applovin.impl.sdk.o.a()) {
                        h.this.f14987c.d("MediationAdapterWrapper", h.this.f14990f + ": user was rewarded: " + maxReward);
                    }
                    a("onUserRewarded", this.f15005a, new v(0, this, t2Var, maxReward, bundle));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Bundle bundle) {
            this.f15005a.d(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(MediationServiceImpl.b bVar) {
            if (bVar != null) {
                this.f15005a = bVar;
                return;
            }
            throw new IllegalArgumentException("No listener specified");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Bundle bundle) {
            this.f15005a.a(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, MaxError maxError) {
            if (h.this.f14993i.w().get()) {
                com.applovin.impl.sdk.o unused = h.this.f14987c;
                if (com.applovin.impl.sdk.o.a()) {
                    h.this.f14987c.b("MediationAdapterWrapper", h.this.f14990f + ": blocking ad load failed callback for " + h.this.f14993i + " since onAdHidden() has been called");
                }
                h.this.f14986b.u().a(h.this.f14993i, str);
                return;
            }
            a(str, this.f15005a, new r(0, this, maxError));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxError maxError) {
            if (h.this.f14999q.compareAndSet(false, true)) {
                this.f15005a.onAdLoadFailed(h.this.f14992h, maxError);
            }
        }

        private void a(String str, Bundle bundle) {
            if (h.this.f14993i.w().get()) {
                com.applovin.impl.sdk.o unused = h.this.f14987c;
                if (com.applovin.impl.sdk.o.a()) {
                    h.this.f14987c.b("MediationAdapterWrapper", h.this.f14990f + ": blocking ad displayed callback for " + h.this.f14993i + " since onAdHidden() has been called");
                }
                h.this.f14986b.u().a(h.this.f14993i, str);
                return;
            }
            if (!((Boolean) h.this.f14986b.a(g3.f13964P7)).booleanValue()) {
                if (h.this.f14993i.u().compareAndSet(false, true)) {
                    a(str, this.f15005a, new s(this, bundle, 6));
                    return;
                }
                return;
            }
            a(str, this.f15005a, new s(this, bundle, 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, MaxError maxError, Bundle bundle) {
            if (h.this.f14993i.w().get()) {
                com.applovin.impl.sdk.o unused = h.this.f14987c;
                if (com.applovin.impl.sdk.o.a()) {
                    h.this.f14987c.b("MediationAdapterWrapper", h.this.f14990f + ": blocking ad display failed callback for " + h.this.f14993i + " since onAdHidden() has been called");
                }
                h.this.f14986b.u().a(h.this.f14993i, str);
                return;
            }
            a(str, this.f15005a, new t(0, this, maxError, bundle));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxError maxError, Bundle bundle) {
            this.f15005a.a(h.this.f14993i, maxError, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(t2 t2Var, MaxReward maxReward, Bundle bundle) {
            this.f15005a.a(t2Var, maxReward, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Bundle bundle) {
            this.f15005a.a(h.this.f14993i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            this.f15005a.onAdCollapsed(h.this.f14993i);
        }

        private void a(String str, MaxAdListener maxAdListener, Runnable runnable) {
            h.this.f14985a.post(new v(1, this, runnable, maxAdListener, str));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Runnable runnable, MaxAdListener maxAdListener, String str) {
            try {
                runnable.run();
            } catch (Throwable th) {
                com.applovin.impl.sdk.o.c("MediationAdapterWrapper", AbstractC4549a.h("Failed to forward call (", str, ") to ", maxAdListener != null ? maxAdListener.getClass().getName() : null), th);
                h.this.f14986b.E().a("MediationAdapterWrapper", str, th, CollectionUtils.hashMap("adapter_class", h.this.f14989e.b()));
            }
        }
    }

    public static class c implements MaxAdapter.OnCompletionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f15007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a3 f15008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f15009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final MaxAdapter.OnCompletionListener f15010d;

        public c(com.applovin.impl.sdk.k kVar, a3 a3Var, long j, MaxAdapter.OnCompletionListener onCompletionListener) {
            this.f15007a = kVar;
            this.f15008b = a3Var;
            this.f15009c = j;
            this.f15010d = onCompletionListener;
        }

        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
        public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new t(1, this, initializationStatus, str), this.f15008b.h());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxAdapter.InitializationStatus initializationStatus, String str) {
            this.f15007a.S().a(this.f15008b, SystemClock.elapsedRealtime() - this.f15009c, initializationStatus, str);
            MaxAdapter.OnCompletionListener onCompletionListener = this.f15010d;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(initializationStatus, str);
            }
        }
    }

    public class d extends w4 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final WeakReference f15011g;

        public /* synthetic */ d(h hVar, a aVar) {
            this();
        }

        private void b(q2 q2Var) {
            if (q2Var != null) {
                this.f16225a.Z().a(q2Var);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f14999q.get()) {
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, h.this.f14990f + " is timing out " + h.this.f14993i + "...");
            }
            b(h.this.f14993i);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5101, "Adapter timed out");
            b bVar = (b) this.f15011g.get();
            if (bVar != null) {
                bVar.a(this.f16226b, maxErrorImpl);
            }
        }

        private d() {
            super("TaskTimeoutMediatedAd", h.this.f14986b);
            this.f15011g = new WeakReference(h.this.f14996n);
        }
    }

    public h(a3 a3Var, MaxAdapter maxAdapter, boolean z3, com.applovin.impl.sdk.k kVar) {
        if (a3Var == null) {
            throw new IllegalArgumentException("No adapter name specified");
        }
        if (maxAdapter == null) {
            throw new IllegalArgumentException("No adapter specified");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f14988d = a3Var.c();
        this.f14991g = maxAdapter;
        this.f14986b = kVar;
        this.f14987c = kVar.O();
        this.f14989e = a3Var;
        this.f14990f = maxAdapter.getClass().getSimpleName();
        this.f15001s = z3;
    }

    public String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("MediationAdapterWrapper{adapterTag='"), this.f14990f, "'}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        a("destroy");
        MaxAdapter maxAdapter = this.f14991g;
        if (maxAdapter != null) {
            this.f14991g = null;
            maxAdapter.onDestroy();
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f14987c.k("MediationAdapterWrapper", "Mediation adapter '" + this.f14990f + "' is already destroyed");
        }
        this.j = null;
        this.k = null;
        this.f14994l = null;
        this.f14995m = null;
    }

    public ViewGroup h() {
        return this.f14995m;
    }

    public String i() {
        MaxAdapter maxAdapter = this.f14991g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getSdkVersion();
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.f14988d, th);
            this.f14986b.E().a("MediationAdapterWrapper", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, th, CollectionUtils.hashMap("adapter_class", this.f14989e.b()));
            a(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION);
            this.f14986b.T().a(this.f14989e.b(), TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, this.f14993i);
            return null;
        }
    }

    public boolean j() {
        return this.f14999q.get() && this.f15000r.get();
    }

    public boolean k() {
        return this.f14998p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxAppOpenAdapter) this.f14991g).loadAppOpenAd(maxAdapterResponseParameters, activity, this.f14996n);
    }

    public MediationServiceImpl.b c() {
        return this.f14996n.f15005a;
    }

    public View d() {
        return this.j;
    }

    public MaxNativeAd e() {
        return this.k;
    }

    public MaxNativeAdView f() {
        return this.f14994l;
    }

    public String g() {
        return this.f14988d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedAdapter) this.f14991g).loadRewardedAd(maxAdapterResponseParameters, activity, this.f14996n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MediationAdapterBase) this.f14991g).loadNativeAd(maxAdapterResponseParameters, activity, this.f14996n);
    }

    public void a(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        b(MobileAdsBridgeBase.initializeMethodName, new v(3, this, onCompletionListener, maxAdapterInitializationParameters, activity));
    }

    public void b(q2 q2Var, final Activity activity) {
        Runnable runnable;
        if (a(q2Var, activity)) {
            if (q2Var.getFormat() == MaxAdFormat.INTERSTITIAL) {
                final int i7 = 0;
                runnable = new Runnable(this) { // from class: com.applovin.impl.mediation.p

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15049b;

                    {
                        this.f15049b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                this.f15049b.a(activity);
                                break;
                            case 1:
                                this.f15049b.b(activity);
                                break;
                            default:
                                this.f15049b.c(activity);
                                break;
                        }
                    }
                };
            } else if (q2Var.getFormat() == MaxAdFormat.APP_OPEN) {
                final int i9 = 1;
                runnable = new Runnable(this) { // from class: com.applovin.impl.mediation.p

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15049b;

                    {
                        this.f15049b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f15049b.a(activity);
                                break;
                            case 1:
                                this.f15049b.b(activity);
                                break;
                            default:
                                this.f15049b.c(activity);
                                break;
                        }
                    }
                };
            } else if (q2Var.getFormat() == MaxAdFormat.REWARDED) {
                final int i10 = 2;
                runnable = new Runnable(this) { // from class: com.applovin.impl.mediation.p

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15049b;

                    {
                        this.f15049b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                this.f15049b.a(activity);
                                break;
                            case 1:
                                this.f15049b.b(activity);
                                break;
                            default:
                                this.f15049b.c(activity);
                                break;
                        }
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + q2Var + ": " + q2Var.getFormat() + " is not a supported ad format");
            }
            a(runnable, q2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapter.OnCompletionListener onCompletionListener, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (com.applovin.impl.sdk.o.a()) {
            this.f14987c.a("MediationAdapterWrapper", "Initializing " + this.f14990f + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.f14989e.r());
        }
        this.f14991g.initialize(maxAdapterInitializationParameters, activity, new c(this.f14986b, this.f14989e, jElapsedRealtime, onCompletionListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Activity activity) {
        ((MaxRewardedAdapter) this.f14991g).showRewardedAd(this.f14997o, activity, this.f14996n);
    }

    public void a(String str, q2 q2Var) {
        this.f14992h = str;
        this.f14993i = q2Var;
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        this.f14994l = maxNativeAdView;
    }

    public void a(ViewGroup viewGroup) {
        this.f14995m = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Activity activity) {
        ((MaxAppOpenAdapter) this.f14991g).showAppOpenAd(this.f14997o, activity, this.f14996n);
    }

    public void a(String str, final MaxAdapterResponseParameters maxAdapterResponseParameters, q2 q2Var, final Activity activity, MediationServiceImpl.b bVar) {
        Object vVar;
        if (q2Var != null) {
            if (!this.f14998p.get()) {
                String str2 = "Mediation adapter '" + this.f14990f + "' was disabled due to earlier failures. Loading ads with this adapter is disabled.";
                com.applovin.impl.sdk.o.h("MediationAdapterWrapper", str2);
                bVar.onAdLoadFailed(str, new MaxErrorImpl(-1, str2));
                return;
            }
            this.f14997o = maxAdapterResponseParameters;
            this.f14996n.a(bVar);
            MaxAdFormat format = q2Var.getFormat();
            if (format == MaxAdFormat.INTERSTITIAL) {
                final int i7 = 0;
                vVar = new Runnable(this) { // from class: com.applovin.impl.mediation.o

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15045b;

                    {
                        this.f15045b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                this.f15045b.a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f15045b.b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f15045b.c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f15045b.d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.APP_OPEN) {
                final int i9 = 1;
                vVar = new Runnable(this) { // from class: com.applovin.impl.mediation.o

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15045b;

                    {
                        this.f15045b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f15045b.a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f15045b.b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f15045b.c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f15045b.d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.REWARDED) {
                final int i10 = 2;
                vVar = new Runnable(this) { // from class: com.applovin.impl.mediation.o

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15045b;

                    {
                        this.f15045b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                this.f15045b.a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f15045b.b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f15045b.c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f15045b.d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.NATIVE) {
                final int i11 = 3;
                vVar = new Runnable(this) { // from class: com.applovin.impl.mediation.o

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15045b;

                    {
                        this.f15045b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                this.f15045b.a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f15045b.b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f15045b.c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f15045b.d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format.isAdViewAd()) {
                vVar = new v(4, this, maxAdapterResponseParameters, format, activity);
            } else {
                throw new IllegalStateException("Failed to load " + q2Var + ": " + q2Var.getFormat() + " is not a supported ad format");
            }
            a(Constants.LOAD_AD, format, new t(2, this, q2Var, vVar));
            return;
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxRewardedAdViewAdapter) this.f14991g).showRewardedAd(this.f14997o, viewGroup, lifecycle, activity, this.f14996n);
    }

    public String b() {
        MaxAdapter maxAdapter = this.f14991g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getAdapterVersion();
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("MediationAdapterWrapper", "Failed to get adapter version for " + this.f14988d, th);
            this.f14986b.E().a("MediationAdapterWrapper", "adapter_version", th, CollectionUtils.hashMap("adapter_class", this.f14989e.b()));
            a("adapter_version");
            this.f14986b.T().a(this.f14989e.b(), "adapter_version", this.f14993i);
            return null;
        }
    }

    private void b(String str, Runnable runnable) {
        a(str, (MaxAdFormat) null, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxInterstitialAdapter) this.f14991g).loadInterstitialAd(maxAdapterResponseParameters, activity, this.f14996n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        ((MaxAdViewAdapter) this.f14991g).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, this.f14996n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(q2 q2Var, Runnable runnable) {
        a(this.f14989e, q2Var);
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start loading ad for " + this.f14988d + " due to: " + th;
            com.applovin.impl.sdk.o.h("MediationAdapterWrapper", str);
            this.f14996n.a(Constants.LOAD_AD, new MaxErrorImpl(-1, str));
            this.f14986b.E().a("MediationAdapterWrapper", Constants.LOAD_AD, th, CollectionUtils.hashMap("adapter_class", this.f14989e.b()));
            a(Constants.LOAD_AD);
            this.f14986b.T().a(this.f14989e.b(), Constants.LOAD_AD, this.f14993i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity) {
        ((MaxInterstitialAdapter) this.f14991g).showInterstitialAd(this.f14997o, activity, this.f14996n);
    }

    public void a(q2 q2Var, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity) {
        Runnable runnable;
        if (a(q2Var, activity)) {
            if (q2Var.getFormat() == MaxAdFormat.INTERSTITIAL) {
                final int i7 = 0;
                runnable = new Runnable(this) { // from class: com.applovin.impl.mediation.q

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15052b;

                    {
                        this.f15052b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                this.f15052b.a(viewGroup, lifecycle, activity);
                                break;
                            default:
                                this.f15052b.b(viewGroup, lifecycle, activity);
                                break;
                        }
                    }
                };
            } else if (q2Var.getFormat() == MaxAdFormat.REWARDED) {
                final int i9 = 1;
                runnable = new Runnable(this) { // from class: com.applovin.impl.mediation.q

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h f15052b;

                    {
                        this.f15052b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f15052b.a(viewGroup, lifecycle, activity);
                                break;
                            default:
                                this.f15052b.b(viewGroup, lifecycle, activity);
                                break;
                        }
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + q2Var + ": " + q2Var.getFormat() + " is not a supported ad format");
            }
            a(runnable, q2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxInterstitialAdViewAdapter) this.f14991g).showInterstitialAd(this.f14997o, viewGroup, lifecycle, activity, this.f14996n);
    }

    private boolean a(q2 q2Var, Activity activity) {
        if (q2Var != null) {
            if (q2Var.A() == null) {
                com.applovin.impl.sdk.o.h("MediationAdapterWrapper", "Adapter has been garbage collected");
                this.f14996n.a("ad_show", new MaxErrorImpl(-1, "Adapter has been garbage collected"), (Bundle) null);
                return false;
            }
            if (q2Var.A() == this) {
                if (activity == null && MaxAdFormat.APP_OPEN != q2Var.getFormat()) {
                    throw new IllegalArgumentException("No activity specified");
                }
                if (!this.f14998p.get()) {
                    String str = "Mediation adapter '" + this.f14990f + "' is disabled. Showing ads with this adapter is disabled.";
                    com.applovin.impl.sdk.o.h("MediationAdapterWrapper", str);
                    this.f14996n.a("ad_show", new MaxErrorImpl(-1, str), (Bundle) null);
                    return false;
                }
                if (j()) {
                    return true;
                }
                throw new IllegalStateException(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Mediation adapter '"), this.f14990f, "' does not have an ad loaded. Please load an ad first"));
            }
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    private void a(Runnable runnable, q2 q2Var) {
        a("show_ad", q2Var.getFormat(), new r(4, this, runnable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start displaying ad for " + this.f14988d + " due to: " + th;
            com.applovin.impl.sdk.o.h("MediationAdapterWrapper", str);
            this.f14996n.a("show_ad", new MaxErrorImpl(-1, str), (Bundle) null);
            this.f14986b.E().a("MediationAdapterWrapper", "show_ad", th, CollectionUtils.hashMap("adapter_class", this.f14989e.b()));
            a("show_ad");
            this.f14986b.T().a(this.f14989e.b(), "show_ad", this.f14993i);
        }
    }

    public void a(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, r4 r4Var, Activity activity, g4 g4Var) {
        if (g4Var != null) {
            if (!this.f14998p.get()) {
                com.applovin.impl.sdk.o.h("MediationAdapterWrapper", "Mediation adapter '" + this.f14990f + "' is disabled. Signal collection ads with this adapter is disabled.");
                g4Var.a(new MaxErrorImpl(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("The adapter ("), this.f14990f, ") is disabled")));
                return;
            }
            MaxAdapter maxAdapter = this.f14991g;
            if (maxAdapter instanceof MaxSignalProvider) {
                b("collect_signal", new j(this, (MaxSignalProvider) maxAdapter, maxAdapterSignalCollectionParameters, activity, r4Var, g4Var));
                return;
            } else {
                g4Var.a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_NOT_SUPPORTED, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("The adapter ("), this.f14990f, ") does not support signal collection")));
                return;
            }
        }
        throw new IllegalArgumentException("No callback specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, r4 r4Var, g4 g4Var) {
        try {
            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new a(r4Var, g4Var));
        } catch (Throwable th) {
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl("Failed signal collection for " + this.f14988d + " due to: " + th);
            com.applovin.impl.sdk.o.h("MediationAdapterWrapper", maxErrorImpl.getMessage());
            g4Var.a(maxErrorImpl);
            this.f14986b.E().a("MediationAdapterWrapper", "collect_signal", th, CollectionUtils.hashMap("adapter_class", this.f14989e.b()));
            a("collect_signal");
            this.f14986b.T().a(this.f14989e.b(), "collect_signal", this.f14993i);
        }
        if (!g4Var.c() && r4Var.m() == 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14987c.a("MediationAdapterWrapper", "Failing signal collection " + r4Var + " since it has 0 timeout");
            }
            g4Var.a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("The adapter ("), this.f14990f, ") has 0 timeout")));
        }
    }

    public void a() {
        if (this.f15001s) {
            return;
        }
        b("destroy", new u(this, 1));
    }

    private void a(a3 a3Var, q2 q2Var) {
        a(new d(this, null), a3Var, q2Var);
    }

    private void a(w4 w4Var, a3 a3Var, q2 q2Var) {
        long jM = a3Var.m();
        if (jM <= 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f14987c;
                StringBuilder sb2 = new StringBuilder("Non-positive timeout set for ");
                if (q2Var != null) {
                    a3Var = q2Var;
                }
                sb2.append(a3Var);
                sb2.append(", not scheduling a timeout");
                oVar.a("MediationAdapterWrapper", sb2.toString());
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar2 = this.f14987c;
            StringBuilder sbR = AbstractC3879d.r(jM, "Setting timeout ", "ms for ");
            if (q2Var != null) {
                a3Var = q2Var;
            }
            sbR.append(a3Var);
            oVar2.a("MediationAdapterWrapper", sbR.toString());
        }
        this.f14986b.q0().a(w4Var, r5.b.TIMEOUT, jM);
    }

    private void a(String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14987c.d("MediationAdapterWrapper", Z1.a.m(new StringBuilder("Marking "), this.f14990f, " as disabled due to: ", str));
        }
        this.f14998p.set(false);
    }

    private void a(String str, MaxAdFormat maxAdFormat, Runnable runnable) {
        t tVar = new t(3, this, str, runnable);
        if (a(str, maxAdFormat)) {
            this.f14985a.post(tVar);
            return;
        }
        StringBuilder sbC = AbstractC4428f.c(str, ":");
        sbC.append(this.f14989e.c());
        f6 f6Var = new f6(this.f14986b, sbC.toString(), tVar);
        if (((Boolean) this.f14986b.a(l4.f14420X)).booleanValue()) {
            this.f14986b.q0().a(f6Var, this.f14989e);
        } else {
            this.f14986b.q0().a(f6Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        try {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14987c.a("MediationAdapterWrapper", this.f14990f + ": running " + str + "...");
            }
            runnable.run();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14987c.a("MediationAdapterWrapper", this.f14990f + ": finished " + str + "");
            }
        } catch (Throwable th) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Failed operation ", str, " for ");
            sbK.append(this.f14988d);
            com.applovin.impl.sdk.o.c("MediationAdapterWrapper", sbK.toString(), th);
            a("fail_" + str);
            if (!str.equals("destroy")) {
                this.f14986b.T().a(this.f14989e.b(), str, this.f14993i);
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("is_wrapper", "true");
            CollectionUtils.putStringIfValid("adapter_class", this.f14989e.b(), mapHashMap);
            this.f14986b.E().a("MediationAdapterWrapper", str, th, mapHashMap);
        }
    }

    private boolean a(String str, MaxAdFormat maxAdFormat) {
        Boolean boolZ;
        Boolean boolB0;
        Boolean boolA0;
        MaxAdapter maxAdapter = this.f14991g;
        if (maxAdapter == null) {
            return this.f14989e.r();
        }
        if (MobileAdsBridgeBase.initializeMethodName.equals(str)) {
            Boolean boolShouldInitializeOnUiThread = maxAdapter.shouldInitializeOnUiThread();
            if (boolShouldInitializeOnUiThread != null) {
                return boolShouldInitializeOnUiThread.booleanValue();
            }
        } else if ("collect_signal".equals(str)) {
            Boolean boolShouldCollectSignalsOnUiThread = maxAdapter.shouldCollectSignalsOnUiThread();
            if (boolShouldCollectSignalsOnUiThread != null) {
                return boolShouldCollectSignalsOnUiThread.booleanValue();
            }
        } else if (Constants.LOAD_AD.equals(str) && maxAdFormat != null) {
            q2 q2Var = this.f14993i;
            if (q2Var != null && (boolA0 = q2Var.a0()) != null) {
                return boolA0.booleanValue();
            }
            Boolean boolShouldLoadAdsOnUiThread = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (boolShouldLoadAdsOnUiThread != null) {
                return boolShouldLoadAdsOnUiThread.booleanValue();
            }
        } else if ("show_ad".equals(str) && maxAdFormat != null) {
            q2 q2Var2 = this.f14993i;
            if (q2Var2 != null && (boolB0 = q2Var2.b0()) != null) {
                return boolB0.booleanValue();
            }
            Boolean boolShouldShowAdsOnUiThread = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat);
            if (boolShouldShowAdsOnUiThread != null) {
                return boolShouldShowAdsOnUiThread.booleanValue();
            }
        } else if ("destroy".equals(str)) {
            q2 q2Var3 = this.f14993i;
            if (q2Var3 != null && (boolZ = q2Var3.Z()) != null) {
                return boolZ.booleanValue();
            }
            Boolean boolShouldDestroyOnUiThread = maxAdapter.shouldDestroyOnUiThread();
            if (boolShouldDestroyOnUiThread != null) {
                return boolShouldDestroyOnUiThread.booleanValue();
            }
            return true;
        }
        return this.f14989e.r();
    }
}
