package com.applovin.impl.mediation.debugger.ui.testmode;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.C1124v;
import com.applovin.impl.C1126w;
import com.applovin.impl.a7;
import com.applovin.impl.d3;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends d3 implements MaxRewardedAdListener, MaxAdViewAdListener, AdControlButton.a, MaxAdRevenueListener, C1124v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v2 f14908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f14909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaxAdView f14910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaxAdView f14911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MaxInterstitialAd f14912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MaxAppOpenAd f14913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MaxRewardedAd f14914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MaxAd f14915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MaxNativeAdLoader f14916i;
    private List j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AdControlButton f14917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AdControlButton f14918m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AdControlButton f14919n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AdControlButton f14920o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdControlButton f14921p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AdControlButton f14922q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f14923r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f14924s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FrameLayout f14925t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private FrameLayout f14926u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Switch f14927v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Switch f14928w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map f14929x;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a$a, reason: collision with other inner class name */
    public class C0026a extends MaxNativeAdListener {
        public C0026a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            a.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            a.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (a.this.f14915h != null) {
                a.this.f14916i.destroy(a.this.f14915h);
            }
            a.this.f14915h = maxAd;
            a.this.f14926u.removeAllViews();
            a.this.f14926u.addView(maxNativeAdView);
            a.this.onAdLoaded(maxAd);
        }
    }

    private void e() {
        List listR = this.f14908a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.REWARDED;
        if (!listR.contains(maxAdFormat)) {
            findViewById(R.id.rewarded_control_view).setVisibility(8);
            return;
        }
        String str = "test_mode_rewarded_" + this.f14908a.m();
        this.k = str;
        MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.f14909b.y0(), this);
        this.f14914g = maxRewardedAd;
        maxRewardedAd.setExtraParameter("disable_auto_retries", "true");
        this.f14914g.setListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(R.id.rewarded_control_button);
        this.f14921p = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f14921p.setFormat(maxAdFormat);
    }

    @Override // com.applovin.impl.d3
    public k getSdk() {
        return this.f14909b;
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        return (this.f14908a.x() == null || !this.f14908a.x().containsKey(maxAdFormat)) ? this.f14908a.m() : (String) this.f14908a.x().get(maxAdFormat);
    }

    public void initialize(v2 v2Var) {
        this.f14908a = v2Var;
        this.f14909b = v2Var.o();
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd maxAd) {
        a7.a("onAdClicked", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd maxAd) {
        a7.a("onAdCollapsed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        a(maxAd.getAdUnitId()).setControlState(AdControlButton.b.LOAD);
        a7.a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd maxAd) {
        a7.a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd maxAd) {
        a7.a("onAdExpanded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        a7.a("onAdHidden", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        AdControlButton adControlButtonA = a(str);
        adControlButtonA.setControlState(AdControlButton.b.LOAD);
        a7.a(maxError, adControlButtonA.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        AdControlButton adControlButtonA = a(maxAd.getAdUnitId());
        if (maxAd.getFormat().isAdViewAd() || maxAd.getFormat().equals(MaxAdFormat.NATIVE)) {
            adControlButtonA.setControlState(AdControlButton.b.LOAD);
        } else {
            adControlButtonA.setControlState(AdControlButton.b.SHOW);
        }
    }

    @Override // com.applovin.impl.C1124v.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f14910c.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.f14911d.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f14912e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f14913f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f14914g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f14916i.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a7.a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton.a
    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat format = adControlButton.getFormat();
        AdControlButton.b bVar = AdControlButton.b.LOAD;
        if (bVar != adControlButton.getControlState()) {
            if (AdControlButton.b.SHOW == adControlButton.getControlState()) {
                adControlButton.setControlState(bVar);
                b(format);
                return;
            }
            return;
        }
        adControlButton.setControlState(AdControlButton.b.LOADING);
        Map map = this.f14929x;
        if (map == null || map.get(format) == null) {
            a(format);
        } else {
            ((C1124v) this.f14929x.get(format)).a();
        }
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f14908a == null) {
            o.h("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        setContentView(R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.f14908a.g() + " Test Ads");
        this.j = this.f14909b.s0().b();
        a();
        c();
        b();
        e();
        d();
        findViewById(R.id.app_open_ad_control_view).setVisibility(8);
        this.f14923r = (Button) findViewById(R.id.show_mrec_button);
        this.f14924s = (Button) findViewById(R.id.show_native_button);
        if (this.f14908a.J() && this.f14908a.r().contains(MaxAdFormat.MREC)) {
            this.f14926u.setVisibility(8);
            this.f14923r.setBackgroundColor(-1);
            this.f14924s.setBackgroundColor(-3355444);
            final int i7 = 0;
            this.f14923r.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f14932b;

                {
                    this.f14932b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i7) {
                        case 0:
                            this.f14932b.a(view);
                            break;
                        case 1:
                            this.f14932b.b(view);
                            break;
                        case 2:
                            this.f14932b.c(view);
                            break;
                        default:
                            this.f14932b.d(view);
                            break;
                    }
                }
            });
            final int i9 = 1;
            this.f14924s.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f14932b;

                {
                    this.f14932b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i9) {
                        case 0:
                            this.f14932b.a(view);
                            break;
                        case 1:
                            this.f14932b.b(view);
                            break;
                        case 2:
                            this.f14932b.c(view);
                            break;
                        default:
                            this.f14932b.d(view);
                            break;
                    }
                }
            });
        } else {
            this.f14923r.setVisibility(8);
            this.f14924s.setVisibility(8);
        }
        this.f14927v = (Switch) findViewById(R.id.native_banner_switch);
        this.f14928w = (Switch) findViewById(R.id.native_mrec_switch);
        if (this.f14908a.K()) {
            final int i10 = 2;
            this.f14927v.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f14932b;

                {
                    this.f14932b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            this.f14932b.a(view);
                            break;
                        case 1:
                            this.f14932b.b(view);
                            break;
                        case 2:
                            this.f14932b.c(view);
                            break;
                        default:
                            this.f14932b.d(view);
                            break;
                    }
                }
            });
            final int i11 = 3;
            this.f14928w.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f14932b;

                {
                    this.f14932b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i11) {
                        case 0:
                            this.f14932b.a(view);
                            break;
                        case 1:
                            this.f14932b.b(view);
                            break;
                        case 2:
                            this.f14932b.c(view);
                            break;
                        default:
                            this.f14932b.d(view);
                            break;
                    }
                }
            });
        } else {
            this.f14927v.setVisibility(8);
            this.f14928w.setVisibility(8);
        }
        if (StringUtils.isValidString(this.f14908a.e()) && this.f14908a.d() != null && this.f14908a.d().size() > 0) {
            AdRegistration.getInstance(this.f14908a.e(), this);
            AdRegistration.enableTesting(true);
            AdRegistration.enableLogging(true);
            HashMap map = new HashMap(this.f14908a.d().size());
            for (MaxAdFormat maxAdFormat : this.f14908a.d().keySet()) {
                map.put(maxAdFormat, new C1124v((C1126w) this.f14908a.d().get(maxAdFormat), maxAdFormat, getApplicationContext(), this));
            }
            this.f14929x = map;
        }
        try {
            setRequestedOrientation(7);
        } catch (Throwable th) {
            o.c("AppLovinSdk", "Failed to set portrait orientation", th);
        }
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14909b.s0().a(this.j);
        MaxAdView maxAdView = this.f14910c;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxAdView maxAdView2 = this.f14911d;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f14912e;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f14914g;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f14916i;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f14915h;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f14916i.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        a7.a("onUserRewarded", maxAd, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        this.f14911d.removeAllViews();
        this.f14918m.setControlState(AdControlButton.b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.f14926u.setVisibility(0);
        this.f14925t.setVisibility(8);
        this.f14924s.setBackgroundColor(-1);
        this.f14923r.setBackgroundColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        this.f14910c.removeAllViews();
        this.f14917l.setControlState(AdControlButton.b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f14925t.setVisibility(0);
        this.f14926u.setVisibility(8);
        this.f14923r.setBackgroundColor(-1);
        this.f14924s.setBackgroundColor(-3355444);
    }

    private void d() {
        this.f14926u = (FrameLayout) findViewById(R.id.native_ad_view_container);
        if (this.f14908a.J()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native", this.f14909b.y0(), this);
            this.f14916i = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.f14916i.setNativeAdListener(new C0026a());
            this.f14916i.setRevenueListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.native_control_button);
            this.f14922q = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f14922q.setFormat(MaxAdFormat.NATIVE);
            return;
        }
        findViewById(R.id.native_control_view).setVisibility(8);
        this.f14926u.setVisibility(8);
    }

    @Override // com.applovin.impl.C1124v.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.f14911d.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.f14912e.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f14913f.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.f14914g.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.f14916i.setLocalExtraParameter("amazon_ad_error", adError);
            }
        } else {
            this.f14910c.setLocalExtraParameter("amazon_ad_error", adError);
        }
        a(maxAdFormat);
    }

    private void c() {
        this.f14925t = (FrameLayout) findViewById(R.id.mrec_ad_view_container);
        List listR = this.f14908a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        if (listR.contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView("test_mode_mrec", maxAdFormat, this.f14909b.y0(), this);
            this.f14911d = maxAdView;
            maxAdView.setExtraParameter("disable_auto_retries", "true");
            this.f14911d.setExtraParameter("disable_precache", "true");
            this.f14911d.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f14911d.stopAutoRefresh();
            this.f14911d.setListener(this);
            this.f14925t.addView(this.f14911d, new FrameLayout.LayoutParams(-1, -1));
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.mrec_control_button);
            this.f14918m = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f14918m.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.mrec_control_view).setVisibility(8);
        this.f14925t.setVisibility(8);
    }

    private void b() {
        List listR = this.f14908a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (listR.contains(maxAdFormat)) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.f14909b.y0(), this);
            this.f14912e = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f14912e.setListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.interstitial_control_button);
            this.f14919n = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f14919n.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.interstitial_control_view).setVisibility(8);
    }

    private void a() {
        MaxAdFormat maxAdFormat;
        String str;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.banner_ad_view_container);
        if (zIsTablet) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView) findViewById(R.id.banner_label)).setText("Leader");
            str = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            str = "test_mode_banner";
        }
        if (this.f14908a.r().contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView(str, maxAdFormat, this.f14909b.y0(), this);
            this.f14910c = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.f14910c.setExtraParameter("disable_auto_retries", "true");
            this.f14910c.setExtraParameter("disable_precache", "true");
            this.f14910c.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f14910c.stopAutoRefresh();
            this.f14910c.setListener(this);
            frameLayout.addView(this.f14910c, new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getWidth()), AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getHeight())));
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.banner_control_button);
            this.f14917l = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f14917l.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.banner_control_view).setVisibility(8);
        frameLayout.setVisibility(8);
    }

    private void b(MaxAdFormat maxAdFormat) {
        o.g("MaxDebuggerMultiAdActivity", "Showing test " + maxAdFormat.getDisplayName() + " Ad from " + this.f14908a.g());
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f14912e.showAd();
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f14913f.showAd();
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f14914g.showAd();
        }
    }

    private void a(MaxAdFormat maxAdFormat) {
        o.g("MaxDebuggerMultiAdActivity", "Loading test " + maxAdFormat.getDisplayName() + " Ad from " + this.f14908a.g());
        MaxAdFormat maxAdFormat2 = MaxAdFormat.BANNER;
        boolean z3 = false;
        boolean z7 = (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) && this.f14927v.isChecked();
        MaxAdFormat maxAdFormat3 = MaxAdFormat.MREC;
        if (maxAdFormat3 == maxAdFormat && this.f14928w.isChecked()) {
            z3 = true;
        }
        if (!z7 && !z3) {
            this.f14909b.s0().a(getTestModeNetwork(maxAdFormat));
        } else {
            this.f14909b.s0().a(this.f14908a.w());
        }
        if (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f14910c.loadAd();
            return;
        }
        if (maxAdFormat3 == maxAdFormat) {
            this.f14911d.loadAd();
            this.f14923r.callOnClick();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f14912e.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f14913f.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f14914g.loadAd();
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f14916i.loadAd();
            this.f14924s.callOnClick();
        }
    }

    private AdControlButton a(String str) {
        if (!str.equals("test_mode_banner") && !str.equals("test_mode_leader")) {
            if (str.equals("test_mode_mrec")) {
                return this.f14918m;
            }
            if (str.equals("test_mode_interstitial")) {
                return this.f14919n;
            }
            if (str.equals("test_mode_app_open")) {
                return this.f14920o;
            }
            if (str.equals(this.k)) {
                return this.f14921p;
            }
            if (str.equals("test_mode_native")) {
                return this.f14922q;
            }
            throw new IllegalArgumentException("Invalid test mode ad unit identifier provided ".concat(str));
        }
        return this.f14917l;
    }
}
