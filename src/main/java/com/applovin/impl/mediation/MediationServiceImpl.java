package com.applovin.impl.mediation;

import a5.RunnableC0701a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.applovin.impl.EnumC1097h;
import com.applovin.impl.a2;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b6;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.h3;
import com.applovin.impl.h6;
import com.applovin.impl.i3;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.p4;
import com.applovin.impl.p5;
import com.applovin.impl.q2;
import com.applovin.impl.q4;
import com.applovin.impl.r4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w4;
import com.applovin.impl.w5;
import com.applovin.impl.y1;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f14755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p4 f14756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f14757d = new AtomicReference();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14758a;

        static {
            int[] iArr = new int[MaxAdapter.InitializationStatus.values().length];
            f14758a = iArr;
            try {
                iArr[MaxAdapter.InitializationStatus.DOES_NOT_APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14758a[MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14758a[MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14758a[MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14758a[MaxAdapter.InitializationStatus.NOT_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14758a[MaxAdapter.InitializationStatus.INITIALIZING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public class b implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, a.InterfaceC0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q2 f14759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.InterfaceC0025a f14760b;

        public b(q2 q2Var, a.InterfaceC0025a interfaceC0025a) {
            this.f14759a = q2Var;
            this.f14760b = interfaceC0025a;
        }

        public void b(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            l2.b(this.f14760b, maxAd);
        }

        public void c(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            com.applovin.impl.sdk.o unused = MediationServiceImpl.this.f14755b;
            if (com.applovin.impl.sdk.o.a()) {
                MediationServiceImpl.this.f14755b.a("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.f14759a, this.f14760b);
            if (!((Boolean) MediationServiceImpl.this.f14754a.a(g3.f13964P7)).booleanValue() || this.f14759a.u().compareAndSet(false, true)) {
                MediationServiceImpl.this.f14754a.l().a(this.f14759a, g.c.SHOW);
                MediationServiceImpl.this.f14754a.u().b(this.f14759a, "DID_DISPLAY");
                MediationServiceImpl.this.f14754a.p().maybeSendAdEvent(this.f14759a, "DID_DISPLAY");
                if (maxAd.getFormat().isFullscreenAd()) {
                    MediationServiceImpl.this.f14754a.I().a(this.f14759a);
                }
                l2.c(this.f14760b, maxAd);
            }
        }

        public void d(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            l2.d(this.f14760b, maxAd);
        }

        public void e(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            MediationServiceImpl.this.f14754a.l().a(this.f14759a, g.c.HIDE);
            MediationServiceImpl.this.a(this.f14759a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new r(1, this, maxAd), maxAd instanceof t2 ? ((t2) maxAd).e0() : 0L);
        }

        public void f(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            this.f14759a.X();
            MediationServiceImpl.this.f14754a.l().a(this.f14759a, g.c.LOAD);
            MediationServiceImpl.this.b(this.f14759a);
            l2.f(this.f14760b, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            a(maxAd, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            b(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            a(maxAd, maxError, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            c(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            d(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            e(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            this.f14759a.X();
            MediationServiceImpl.this.b(this.f14759a, maxError, this.f14760b);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            f(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            a(maxAd, maxReward, (Bundle) null);
        }

        public void a(a.InterfaceC0025a interfaceC0025a) {
            this.f14760b = interfaceC0025a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.f14754a.I().b(maxAd);
            }
            l2.e(this.f14760b, maxAd);
        }

        public void a(MaxAd maxAd, Bundle bundle) {
            this.f14759a.a(bundle);
            MediationServiceImpl.this.f14754a.l().a(this.f14759a, g.c.CLICK);
            MediationServiceImpl.this.a(this.f14759a, this.f14760b);
            l2.a((MaxAdListener) this.f14760b, maxAd);
        }

        public void a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.f14759a.a(bundle);
            MediationServiceImpl.this.a(this.f14759a, maxError, this.f14760b);
            if (maxAd.getFormat() == MaxAdFormat.REWARDED && (maxAd instanceof t2)) {
                ((t2) maxAd).c0();
            }
        }

        public void a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.f14759a.a(bundle);
            l2.a(this.f14760b, maxAd, maxReward);
            MediationServiceImpl.this.f14754a.q0().a((w4) new b6((t2) maxAd, MediationServiceImpl.this.f14754a), r5.b.OTHER);
        }
    }

    public MediationServiceImpl(com.applovin.impl.sdk.k kVar) {
        this.f14754a = kVar;
        this.f14755b = kVar.O();
        this.f14756c = new p4(kVar);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    public void collectSignal(final String str, final MaxAdFormat maxAdFormat, final r4 r4Var, Context context, final q4.a aVar) {
        if (r4Var == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        q4 q4VarB = this.f14756c.b(r4Var, str, maxAdFormat);
        if (q4VarB != null) {
            aVar.a(q4.a(q4VarB));
            return;
        }
        final h hVarA = this.f14754a.T().a(r4Var, r4Var.z());
        if (hVarA == null) {
            aVar.a(q4.a(r4Var, new MaxErrorImpl("Could not load adapter")));
            return;
        }
        g4 g4Var = new g4("SignalCollection:" + r4Var.c());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Executor executor = g4.f13998i;
        g4Var.a(executor, new g4.b() { // from class: com.applovin.impl.mediation.i
            @Override // com.applovin.impl.g4.b
            public final void a(boolean z3, Object obj, Object obj2) {
                h hVar = hVarA;
                MaxAdFormat maxAdFormat2 = maxAdFormat;
                q4.a aVar2 = aVar;
                this.f15013a.a(jElapsedRealtime, hVar, str, r4Var, maxAdFormat2, aVar2, z3, (String) obj, (MaxError) obj2);
            }
        });
        w5.a(r4Var.m(), g4Var, new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + r4Var.c() + ") timed out collecting signal"), "MediationService", this.f14754a);
        Activity activityU0 = context instanceof Activity ? (Activity) context : this.f14754a.u0();
        MaxAdapterParametersImpl maxAdapterParametersImplA = MaxAdapterParametersImpl.a(r4Var, str, maxAdFormat);
        if (r4Var.v()) {
            g4 g4VarA = this.f14754a.S().a(r4Var, activityU0);
            g4VarA.a(executor, new j(this, g4Var, hVarA, maxAdapterParametersImplA, r4Var, activityU0, 0));
            g4VarA.a(executor, new k(this, hVarA, g4Var, 0));
            return;
        }
        if (r4Var.w()) {
            g4 g4VarA2 = this.f14754a.S().a(r4Var, activityU0);
            if (g4VarA2.d() && !r4Var.y()) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14755b.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVarA.g());
                }
                g4Var.a(new MaxErrorImpl("Could not initialize adapter: " + ((String) g4VarA2.a())));
                return;
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.a("MediationService", "Collecting signal for adapter: " + hVarA.g());
        }
        hVarA.a(maxAdapterParametersImplA, r4Var, activityU0, g4Var);
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof q2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14755b.d("MediationService", "Destroying " + maxAd);
            }
            q2 q2Var = (q2) maxAd;
            h hVarA = q2Var.A();
            if (hVarA != null) {
                hVarA.a();
                q2Var.t();
            }
            this.f14754a.j().c(q2Var.O());
            this.f14754a.l().a(q2Var, g.c.DESTROY);
        }
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.f14757d.getAndSet(null);
    }

    public void loadAd(String str, String str2, MaxAdFormat maxAdFormat, EnumC1097h enumC1097h, Map<String, Object> map, Map<String, Object> map2, Context context, a.InterfaceC0025a interfaceC0025a) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No Ad Unit ID specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (interfaceC0025a == null) {
            throw new IllegalArgumentException("No listener specified");
        }
        if (TextUtils.isEmpty(this.f14754a.V())) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Mediation provider is null. Please set the mediation provider in the AppLovinSdkInitializationConfiguration.Builder when initializing the AppLovinSDK.");
        }
        if (!this.f14754a.B0()) {
            com.applovin.impl.sdk.o.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        List<String> adUnitIds = this.f14754a.K() != null ? this.f14754a.K().getAdUnitIds() : null;
        boolean zStartsWith = str.startsWith("test_mode");
        if (adUnitIds != null && adUnitIds.size() > 0 && !adUnitIds.contains(str) && !zStartsWith) {
            if (a7.c(this.f14754a)) {
                String strG = AbstractC4549a.g("Ad Unit ID ", str, " has not been initialized. When you use selective init, any ad units that you do not explicitly specify are excluded from serving ads for the current session. For more information visit our docs: https://developers.applovin.com/en/max/android/overview/advanced-settings#selective-init");
                if (((Boolean) this.f14754a.a(l4.f14426X5)).booleanValue()) {
                    throw new RuntimeException(strG);
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14755b.b("MediationService", strG);
                }
            }
            this.f14754a.E().a(y1.f16357w0, "uninitialized_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), "uninitialized_ad_unit_id".concat(str));
        }
        this.f14754a.c();
        if (str.length() != 16 && !zStartsWith && !this.f14754a.i0().startsWith("05TMD")) {
            com.applovin.impl.sdk.o.h("MediationService", "Ad unit ID provided for " + maxAdFormat.getLabel() + " is invalid (" + str + "). Expected length: 16 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (this.f14754a.a(maxAdFormat)) {
            com.applovin.impl.sdk.o.h("MediationService", "Ad load failed due to disabled ad format " + maxAdFormat.getLabel());
            l2.a(interfaceC0025a, str, new MaxErrorImpl(-1, "Disabled ad format " + maxAdFormat.getLabel()));
            return;
        }
        this.f14754a.V0();
        l2.a((MaxAdRequestListener) interfaceC0025a, str, true);
        if (this.f14754a.R() != null) {
            this.f14754a.R().a(str, str2, maxAdFormat, enumC1097h, map, map2, context, interfaceC0025a);
        } else {
            this.f14754a.Q().a(str, str2, maxAdFormat, enumC1097h, map, map2, context, interfaceC0025a);
        }
    }

    public void loadThirdPartyMediatedAd(String str, q2 q2Var, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        g4 g4VarA;
        if (q2Var == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.a("MediationService", "Loading " + q2Var + "...");
        }
        this.f14754a.P().a(y1.f16312V, q2Var);
        this.f14754a.l().a(q2Var, g.c.LOADING);
        this.f14754a.u().b(q2Var, "WILL_LOAD");
        this.f14754a.p().maybeSendAdEvent(q2Var, "WILL_LOAD");
        h hVarA = this.f14754a.T().a(q2Var);
        if (hVarA == null) {
            String str2 = "Failed to load " + q2Var + ": adapter not loaded";
            com.applovin.impl.sdk.o.h("MediationService", str2);
            b(q2Var, new MaxErrorImpl(-5001, str2), interfaceC0025a);
            return;
        }
        MaxAdapterParametersImpl maxAdapterParametersImplA = MaxAdapterParametersImpl.a(q2Var);
        if (q2Var.V()) {
            g4VarA = this.f14754a.S().a(q2Var, activity);
        } else {
            if (q2Var.W()) {
                this.f14754a.S().a(q2Var, activity);
            }
            g4VarA = null;
        }
        g4 g4Var = g4VarA;
        q2 q2VarA = q2Var.a(hVarA);
        hVarA.a(str, q2VarA);
        q2VarA.Y();
        if (g4Var == null) {
            hVarA.a(str, maxAdapterParametersImplA, q2VarA, activity, new b(q2VarA, interfaceC0025a));
            return;
        }
        Executor executor = g4.f13998i;
        g4Var.a(executor, new k(this, q2Var, interfaceC0025a, 1));
        g4Var.a(executor, new l(this, hVarA, str, maxAdapterParametersImplA, q2VarA, activity, interfaceC0025a));
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object objA = this.f14754a.I().a();
            if (objA instanceof q2) {
                a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (q2) objA, true);
            }
        }
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, q2 q2Var) {
        a(maxError, q2Var, false);
    }

    public void processAdapterInitializationPostback(a3 a3Var, long j, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap map = new HashMap(2);
        map.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        map.put("{INIT_TIME_MS}", String.valueOf(j));
        a("minit", map, new MaxErrorImpl(str), a3Var);
        Map mapA = a2.a(a3Var);
        CollectionUtils.putStringIfValid("adapter_init_status", String.valueOf(initializationStatus.getCode()), mapA);
        CollectionUtils.putStringIfValid("error_message", str, mapA);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j), mapA);
        switch (a.f14758a[initializationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.f14754a.P().d(y1.f16305O, mapA);
                break;
            case 4:
                this.f14754a.P().d(y1.f16306P, mapA);
                break;
            case 5:
            case 6:
                this.f14754a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14754a.O().k("MediationService", "Adapter init postback called while the adapter is not fully initialized.");
                }
                this.f14754a.E().a(y1.f16321d, "adapterNotInitializedForPostback", mapA);
                break;
        }
    }

    public void processCallbackAdImpressionPostback(q2 q2Var, a.InterfaceC0025a interfaceC0025a) {
        if (q2Var.M().endsWith("cimp")) {
            this.f14754a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) interfaceC0025a, (MaxAd) q2Var);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f14754a.w0().e());
        if (!((Boolean) this.f14754a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mcimp", map, q2Var);
        this.f14754a.P().a(y1.f16317a0, q2Var);
    }

    public void processRawAdImpression(q2 q2Var, a.InterfaceC0025a interfaceC0025a) {
        this.f14754a.u().b(q2Var, "WILL_DISPLAY");
        this.f14754a.p().maybeSendAdEvent(q2Var, "WILL_DISPLAY");
        if (q2Var.M().endsWith("mimp")) {
            this.f14754a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) interfaceC0025a, (MaxAd) q2Var);
        }
        if (((Boolean) this.f14754a.a(l4.f14539n4)).booleanValue()) {
            this.f14754a.Y().a(h3.f14070d, i3.a(q2Var), Long.valueOf(System.currentTimeMillis() - this.f14754a.L()));
        }
        HashMap map = new HashMap(2);
        if (q2Var instanceof t2) {
            map.put("{TIME_TO_SHOW_MS}", String.valueOf(((t2) q2Var).i0()));
        }
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f14754a.w0().e());
        if (!((Boolean) this.f14754a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mimp", map, q2Var);
        this.f14754a.P().a(y1.f16316Z, q2Var);
    }

    public void processViewabilityAdImpressionPostback(y2 y2Var, long j, a.InterfaceC0025a interfaceC0025a) {
        if (y2Var.M().endsWith("vimp")) {
            this.f14754a.u().b(y2Var);
            l2.a((MaxAdRevenueListener) interfaceC0025a, (MaxAd) y2Var);
        }
        HashMap map = new HashMap(3);
        map.put("{VIEWABILITY_FLAGS}", String.valueOf(j));
        map.put("{USED_VIEWABILITY_TIMER}", String.valueOf(y2Var.j0()));
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f14754a.w0().e());
        if (!((Boolean) this.f14754a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mvimp", map, y2Var);
        this.f14754a.P().a(y1.f16318b0, y2Var);
    }

    public void processWaterfallInfoPostback(String str, MaxAdFormat maxAdFormat, MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl, MaxError maxError, long j, long j9) {
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j9), map);
        if (maxError != null) {
            map.putAll(a2.a(maxError));
        }
        this.f14754a.P().d(y1.f16315Y, map);
        if (CollectionUtils.isEmpty(maxAdWaterfallInfoImpl.getPostbackUrls())) {
            return;
        }
        HashMap map2 = new HashMap(8);
        CollectionUtils.putStringIfValid("mcode", maxAdWaterfallInfoImpl.getMCode(), map2);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map2);
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map2);
        CollectionUtils.putStringIfValid("name", maxAdWaterfallInfoImpl.getName(), map2);
        CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(j9), map2);
        CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(j), map2);
        CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(maxAdWaterfallInfoImpl.getLatencyMillis()), map2);
        List<MaxNetworkResponseInfo> networkResponses = maxAdWaterfallInfoImpl.getNetworkResponses();
        ArrayList arrayList = new ArrayList(networkResponses.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : networkResponses) {
            MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
            HashMap map3 = new HashMap(5);
            CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) maxNetworkResponseInfo).getBCode(), map3);
            map3.put("name", mediatedNetwork.getName());
            CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(maxNetworkResponseInfo.getLatencyMillis()), map3);
            map3.put("load_state", Integer.valueOf(maxNetworkResponseInfo.getAdLoadState().ordinal()));
            MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxNetworkResponseInfo.getError();
            if (maxErrorImpl != null) {
                HashMap map4 = new HashMap(4);
                map4.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, Integer.valueOf(maxErrorImpl.getCode()));
                map4.put("error_message", maxErrorImpl.getMessage());
                map4.put("third_party_sdk_error_code", Integer.valueOf(maxErrorImpl.getMediatedNetworkErrorCode()));
                map4.put("third_party_sdk_error_message", maxErrorImpl.getMediatedNetworkErrorMessage());
                map3.put("error_info", map4);
            }
            arrayList.add(map3);
        }
        map2.put("ads_info", arrayList);
        a("mwf_info", maxAdWaterfallInfoImpl.getPostbackUrls(), Collections.EMPTY_MAP, (Map) map2, (MaxError) null, (a3) null, false);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.f14757d.set(jSONObject);
    }

    public void showFullscreenAd(t2 t2Var, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != t2Var.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f14754a.I().a(true);
        h hVarB = b(t2Var);
        long jK0 = t2Var.k0();
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + jK0 + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC0701a(this, t2Var, hVarB, activity, interfaceC0025a, 2), jK0);
    }

    private h b(t2 t2Var) {
        h hVarA = t2Var.A();
        if (hVarA != null) {
            return hVarA;
        }
        this.f14754a.I().a(false);
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.k("MediationService", "Failed to show " + t2Var + ": adapter not found");
        }
        com.applovin.impl.sdk.o.h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + t2Var.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        a(t2Var);
        hVar.b(t2Var, activity);
        a(t2Var, interfaceC0025a);
    }

    public void showFullscreenAd(t2 t2Var, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity != null) {
            this.f14754a.I().a(true);
            h hVarB = b(t2Var);
            long jK0 = t2Var.k0();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14755b.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + jK0 + "ms...");
            }
            AppLovinSdkUtils.runOnUiThreadDelayed(new l(this, t2Var, hVarB, viewGroup, lifecycle, activity, interfaceC0025a), jK0);
            return;
        }
        throw new IllegalArgumentException("No activity specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        a(t2Var);
        hVar.a(t2Var, viewGroup, lifecycle, activity);
        a(t2Var, interfaceC0025a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        a(maxError, q2Var);
        destroyAd(q2Var);
        l2.a(maxAdListener, q2Var.getAdUnitId(), maxError);
    }

    private void a(t2 t2Var) {
        if (t2Var.getFormat() == MaxAdFormat.REWARDED) {
            this.f14754a.q0().a((w4) new h6(t2Var, this.f14754a), r5.b.OTHER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var) {
        this.f14754a.u().b(q2Var, "DID_LOAD");
        this.f14754a.p().maybeSendAdEvent(q2Var, "DID_LOAD");
        if (q2Var.M().endsWith("load")) {
            this.f14754a.u().b(q2Var);
        }
        HashMap map = new HashMap(3);
        long jG = q2Var.G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jG));
        if (q2Var.getFormat().isFullscreenAd()) {
            n.a aVarB = this.f14754a.I().b(q2Var.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarB.a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarB.b()));
        }
        a("load", map, q2Var);
        Map mapA = a2.a(q2Var);
        mapA.put("duration_ms", String.valueOf(jG));
        this.f14754a.P().d(y1.f16313W, mapA);
    }

    private void a(t2 t2Var, a.InterfaceC0025a interfaceC0025a) {
        this.f14754a.I().a(false);
        a(t2Var, (MaxAdListener) interfaceC0025a);
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.a("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpression(t2Var, interfaceC0025a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(q2 q2Var, a.InterfaceC0025a interfaceC0025a, String str) {
        String str2 = "Failed to load " + q2Var + ": adapter init failed with error: " + str;
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.k("MediationService", str2);
        }
        b(q2Var, new MaxErrorImpl(MaxAdapterError.NOT_INITIALIZED.getErrorCode(), "Adapter initialization failed"), interfaceC0025a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        hVar.a(str, maxAdapterParametersImpl, q2Var, activity, new b(q2Var, interfaceC0025a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, h hVar, String str, r4 r4Var, MaxAdFormat maxAdFormat, q4.a aVar, boolean z3, String str2, MaxError maxError) {
        q4 q4VarA;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (z3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14755b.a("MediationService", "Signal collection successful from: " + hVar.g() + " for Ad Unit ID: " + str + " with signal: \"" + str2 + "\"");
            }
            q4VarA = q4.a(r4Var, hVar, str2, j, jElapsedRealtime);
            this.f14756c.a(q4VarA, r4Var, str, maxAdFormat);
            HashMap map = new HashMap();
            CollectionUtils.putStringIfValid("network_name", r4Var.c(), map);
            CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), map);
            CollectionUtils.putStringIfValid("adapter_version", hVar.b(), map);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jElapsedRealtime), map);
            CollectionUtils.putStringIfValid("ad_format", String.valueOf(maxAdFormat.getLabel()), map);
            CollectionUtils.putStringIfValid("ad_unit_id", str, map);
            this.f14754a.P().d(y1.f16307Q, map);
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.f14755b.b("MediationService", "Signal collection failed from: " + hVar.g() + " for Ad Unit ID: " + str + " with error message: \"" + maxError.getMessage() + "\"");
            }
            q4VarA = q4.a(r4Var, hVar, maxError, j, jElapsedRealtime);
            a(q4VarA, r4Var, hVar);
        }
        aVar.a(q4VarA);
        hVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g4 g4Var, h hVar, MaxAdapterParametersImpl maxAdapterParametersImpl, r4 r4Var, Activity activity) {
        if (g4Var.c()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.a("MediationService", "Collecting signal for now-initialized adapter: " + hVar.g());
        }
        hVar.a(maxAdapterParametersImpl, r4Var, activity, g4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, g4 g4Var, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f14755b.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVar.g());
        }
        g4Var.a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_NOT_INITIALIZED, Z1.a.l("Could not initialize adapter: ", str)));
    }

    private void a(t2 t2Var, MaxAdListener maxAdListener) {
        Long l9 = (Long) this.f14754a.a(g3.r7);
        if (l9.longValue() <= 0) {
            return;
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new v(2, this, t2Var, l9, maxAdListener), l9.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, Long l9, MaxAdListener maxAdListener) {
        if (t2Var.u().get()) {
            return;
        }
        String str = "Ad (" + t2Var.k() + ") has not been displayed after " + l9 + "ms. Failing ad display...";
        com.applovin.impl.sdk.o.h("MediationService", str);
        a(t2Var, new MaxErrorImpl(-1, str), maxAdListener);
        this.f14754a.I().b(t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        this.f14754a.l().a(q2Var, g.c.SHOW_ERROR);
        this.f14754a.u().b(q2Var, "DID_FAIL_DISPLAY");
        this.f14754a.p().maybeSendAdEvent(q2Var, "DID_FAIL_DISPLAY");
        a(maxError, q2Var, true);
        if (q2Var.u().compareAndSet(false, true)) {
            l2.a(maxAdListener, q2Var, maxError);
        }
    }

    private void a(MaxError maxError, q2 q2Var) {
        HashMap map = new HashMap(3);
        long jG = q2Var.G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jG));
        if (q2Var.getFormat().isFullscreenAd()) {
            n.a aVarB = this.f14754a.I().b(q2Var.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarB.a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarB.b()));
        }
        a("mlerr", map, maxError, q2Var);
        Map mapA = a2.a(q2Var);
        mapA.putAll(a2.a(maxError));
        mapA.put("duration_ms", String.valueOf(jG));
        this.f14754a.P().d(y1.f16314X, mapA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var) {
        this.f14754a.u().b(q2Var, "DID_HIDE");
        this.f14754a.p().maybeSendAdEvent(q2Var, "DID_HIDE");
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f14754a.w0().e());
        if (!((Boolean) this.f14754a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mclose", map, q2Var);
        this.f14754a.P().a(y1.f16322d0, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var, a.InterfaceC0025a interfaceC0025a) {
        this.f14754a.u().b(q2Var, "DID_CLICKED");
        this.f14754a.u().b(q2Var, "DID_CLICK");
        this.f14754a.p().maybeSendAdEvent(q2Var, "DID_CLICK");
        if (q2Var.M().endsWith(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
            this.f14754a.u().b(q2Var);
            l2.a((MaxAdRevenueListener) interfaceC0025a, (MaxAd) q2Var);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.f14754a.w0().e());
        if (!((Boolean) this.f14754a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mclick", map, q2Var);
    }

    private void a(MaxError maxError, q2 q2Var, boolean z3) {
        a("mierr", Collections.EMPTY_MAP, maxError, q2Var, z3);
        if (!z3 || q2Var == null) {
            return;
        }
        this.f14754a.P().a(y1.f16320c0, q2Var, maxError);
    }

    private void a(q4 q4Var, r4 r4Var, h hVar) {
        long jB = q4Var.b();
        HashMap map = new HashMap(3);
        map.put("{LOAD_TIME_MS}", String.valueOf(jB));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", hVar.b(), map);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", hVar.i(), map);
        a("serr", map, q4Var.c(), r4Var);
        Map mapA = a2.a(q4Var.c());
        CollectionUtils.putStringIfValid("network_name", r4Var.c(), mapA);
        CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), mapA);
        CollectionUtils.putStringIfValid("adapter_version", hVar.b(), mapA);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jB), mapA);
        this.f14754a.P().d(y1.f16308R, mapA);
    }

    private void a(String str, Map map, a3 a3Var) {
        a(str, map, (MaxError) null, a3Var);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var) {
        a(str, map, maxError, a3Var, true);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var, boolean z3) {
        String strEmptyIfNull;
        Map map2 = CollectionUtils.map(map);
        String strEmptyIfNull2 = "";
        map2.put("{PLACEMENT}", z3 ? StringUtils.emptyIfNull(a3Var.getPlacement()) : "");
        if (!z3) {
            strEmptyIfNull = "";
        } else {
            strEmptyIfNull = StringUtils.emptyIfNull(a3Var.e());
        }
        map2.put("{CUSTOM_DATA}", strEmptyIfNull);
        if (a3Var instanceof q2) {
            q2 q2Var = (q2) a3Var;
            if (z3) {
                strEmptyIfNull2 = StringUtils.emptyIfNull(q2Var.getCreativeId());
            }
            map2.put("{CREATIVE_ID}", strEmptyIfNull2);
        }
        a(str, (List) null, map2, (Map) null, maxError, a3Var, z3);
    }

    private void a(String str, List list, Map map, Map map2, MaxError maxError, a3 a3Var, boolean z3) {
        this.f14754a.q0().a((w4) new p5(str, list, map, map2, maxError, a3Var, this.f14754a, z3), r5.b.OTHER);
    }
}
