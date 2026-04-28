package com.applovin.impl;

import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.C1105l;
import com.applovin.impl.C1124v;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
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
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1103k extends d3 implements AdControlButton.a, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, C1124v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f14186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C1107m f14187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v7 f14188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1105l f14189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MaxAdView f14190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MaxInterstitialAd f14191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MaxAppOpenAd f14192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MaxRewardedAd f14193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MaxNativeAdView f14194i;
    private MaxNativeAdLoader j;
    private MaxAd k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private DialogC1115q f14195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f14196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ListView f14197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f14198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdControlButton f14199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f14200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C1124v f14201r;

    /* JADX INFO: renamed from: com.applovin.impl.k$a */
    public class a extends MaxNativeAdListener {
        public a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AbstractActivityC1103k.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AbstractActivityC1103k.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (AbstractActivityC1103k.this.k != null) {
                AbstractActivityC1103k.this.j.destroy(AbstractActivityC1103k.this.k);
            }
            AbstractActivityC1103k.this.k = maxAd;
            if (maxNativeAdView != null) {
                AbstractActivityC1103k.this.f14194i = maxNativeAdView;
            } else {
                AbstractActivityC1103k abstractActivityC1103k = AbstractActivityC1103k.this;
                com.applovin.impl.sdk.k unused = AbstractActivityC1103k.this.f14186a;
                abstractActivityC1103k.f14194i = new MaxNativeAdView(MaxNativeAdView.MEDIUM_TEMPLATE_1, com.applovin.impl.sdk.k.o());
                AbstractActivityC1103k.this.j.render(AbstractActivityC1103k.this.f14194i, maxAd);
            }
            AbstractActivityC1103k.this.onAdLoaded(maxAd);
        }
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f14186a;
    }

    public void initialize(C1107m c1107m, C1109n c1109n, v7 v7Var, com.applovin.impl.sdk.k kVar) {
        List listA;
        this.f14186a = kVar;
        this.f14187b = c1107m;
        this.f14188c = v7Var;
        this.f14196m = kVar.s0().b();
        C1105l c1105l = new C1105l(c1107m, c1109n, v7Var, this);
        this.f14189d = c1105l;
        c1105l.a(new Y.b(this, kVar, c1107m, c1109n));
        b();
        if (c1107m.f().f()) {
            if ((v7Var != null && !v7Var.b().d().D()) || (listA = kVar.U().a(c1107m.c())) == null || listA.isEmpty()) {
                return;
            }
            this.f14201r = new C1124v(listA, c1107m.a(), getApplicationContext(), this);
        }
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
        this.f14199p.setControlState(AdControlButton.b.LOAD);
        this.f14200q.setText("");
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
        this.f14199p.setControlState(AdControlButton.b.LOAD);
        this.f14200q.setText("");
        if (204 == maxError.getCode()) {
            a7.a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", this);
            return;
        }
        a7.a("", "Failed to load with error code: " + maxError.getCode(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        this.f14200q.setText(maxAd.getNetworkName() + " ad loaded");
        this.f14199p.setControlState(AdControlButton.b.SHOW);
        if (maxAd.getFormat().isAdViewAd()) {
            a(this.f14190e, maxAd.getFormat().getSize());
        } else if (MaxAdFormat.NATIVE == this.f14187b.a()) {
            a(this.f14194i, MaxAdFormat.MREC.getSize());
        }
    }

    @Override // com.applovin.impl.C1124v.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.f14190e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f14191f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f14192g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f14193h.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.j.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a7.a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton.a
    public void onClick(AdControlButton adControlButton) {
        if (this.f14186a.s0().c()) {
            a7.a("Not Supported", "Ad loads are not supported while Test Mode is enabled. Please restart the app.", this);
            return;
        }
        if (this.f14189d.j() != this.f14187b.f()) {
            a7.a("Not Supported", "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", this);
            return;
        }
        MaxAdFormat maxAdFormatA = this.f14187b.a();
        AdControlButton.b bVar = AdControlButton.b.LOAD;
        if (bVar == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.b.LOADING);
            C1124v c1124v = this.f14201r;
            if (c1124v != null) {
                c1124v.a();
                return;
            } else {
                a(maxAdFormatA);
                return;
            }
        }
        if (AdControlButton.b.SHOW == adControlButton.getControlState()) {
            if (!maxAdFormatA.isAdViewAd() && maxAdFormatA != MaxAdFormat.NATIVE) {
                adControlButton.setControlState(bVar);
            }
            b(maxAdFormatA);
        }
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.f14189d.k());
        this.f14197n = (ListView) findViewById(R.id.listView);
        this.f14198o = findViewById(R.id.ad_presenter_view);
        this.f14199p = (AdControlButton) findViewById(R.id.ad_control_button);
        this.f14200q = (TextView) findViewById(R.id.status_textview);
        this.f14197n.setAdapter((ListAdapter) this.f14189d);
        this.f14200q.setText(a());
        this.f14200q.setTypeface(Typeface.DEFAULT_BOLD);
        this.f14199p.setOnClickListener(this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer(10, 0.0f, -10, 855638016);
        shapeDrawable.setShape(new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.f14198o.setBackground(layerDrawable);
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f14188c != null) {
            this.f14186a.s0().a(this.f14196m);
        }
        MaxAdView maxAdView = this.f14190e;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f14191f;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxAppOpenAd maxAppOpenAd = this.f14192g;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f14193h;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.j;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.k;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.j.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        a7.a("onUserRewarded", maxAd, this);
    }

    private void b() {
        String strC = this.f14187b.c();
        if (this.f14187b.a().isAdViewAd()) {
            MaxAdView maxAdView = new MaxAdView(strC, this.f14187b.a(), this.f14186a.y0(), this);
            this.f14190e = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.f14190e.setExtraParameter("disable_auto_retries", "true");
            this.f14190e.setExtraParameter("disable_precache", "true");
            this.f14190e.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f14190e.stopAutoRefresh();
            this.f14190e.setListener(this);
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f14187b.a()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(strC, this.f14186a.y0(), this);
            this.f14191f = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f14191f.setListener(this);
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f14187b.a()) {
            MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(strC, this.f14186a.y0());
            this.f14192g = maxAppOpenAd;
            maxAppOpenAd.setExtraParameter("disable_auto_retries", "true");
            this.f14192g.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED == this.f14187b.a()) {
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(strC, this.f14186a.y0(), this);
            this.f14193h = maxRewardedAd;
            maxRewardedAd.setExtraParameter("disable_auto_retries", "true");
            this.f14193h.setListener(this);
            return;
        }
        if (MaxAdFormat.NATIVE == this.f14187b.a()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(strC, this.f14186a.y0(), this);
            this.j = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.j.setNativeAdListener(new a());
            this.j.setRevenueListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.k kVar, C1107m c1107m, C1109n c1109n, d2 d2Var, j2 j2Var) {
        if (j2Var instanceof C1105l.b) {
            AbstractC1089d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new Y.b(j2Var, c1107m, c1109n, kVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(j2 j2Var, C1107m c1107m, C1109n c1109n, com.applovin.impl.sdk.k kVar, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c1107m, c1109n, ((C1105l.b) j2Var).v(), kVar);
    }

    @Override // com.applovin.impl.C1124v.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.f14190e.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f14191f.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f14192g.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f14193h.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.j.setLocalExtraParameter("amazon_ad_error", adError);
        }
        a(maxAdFormat);
    }

    private void a(MaxAdFormat maxAdFormat) {
        StringBuilder sb2 = new StringBuilder("Loading live ");
        sb2.append(maxAdFormat.getDisplayName());
        sb2.append(" Ad from ");
        v7 v7Var = this.f14188c;
        sb2.append(v7Var != null ? v7Var.b().a() : this.f14189d.j().c());
        com.applovin.impl.sdk.o.g("MaxDebuggerAdUnitDetailActivity", sb2.toString());
        if (this.f14188c != null) {
            this.f14186a.s0().a(this.f14188c.b().b());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.f14190e.setPlacement("[Mediation Debugger Live Ad]");
            this.f14190e.loadAd();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f14187b.a()) {
            this.f14191f.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f14187b.a()) {
            this.f14192g.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == this.f14187b.a()) {
            this.f14193h.loadAd();
        } else if (MaxAdFormat.NATIVE == this.f14187b.a()) {
            this.j.setPlacement("[Mediation Debugger Live Ad]");
            this.j.loadAd();
        } else {
            a7.a("Live ads currently unavailable for ad format", this);
        }
    }

    private void a(ViewGroup viewGroup, AppLovinSdkUtils.Size size) {
        if (this.f14195l != null) {
            return;
        }
        DialogC1115q dialogC1115q = new DialogC1115q(viewGroup, size, this);
        this.f14195l = dialogC1115q;
        dialogC1115q.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.S
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f13447a.a(dialogInterface);
            }
        });
        this.f14195l.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.f14195l = null;
    }

    private String a() {
        if (this.f14186a.s0().c()) {
            return "Not supported while Test Mode is enabled";
        }
        if (this.f14189d.j() != this.f14187b.f()) {
            return "This waterfall is not targeted for the current device";
        }
        return "Tap to load an ad";
    }

    private void b(MaxAdFormat maxAdFormat) {
        StringBuilder sb2 = new StringBuilder("Showing live ");
        sb2.append(maxAdFormat.getDisplayName());
        sb2.append(" Ad from ");
        v7 v7Var = this.f14188c;
        sb2.append(v7Var != null ? v7Var.b().a() : this.f14189d.j().c());
        com.applovin.impl.sdk.o.g("MaxDebuggerAdUnitDetailActivity", sb2.toString());
        if (maxAdFormat.isAdViewAd()) {
            a(this.f14190e, maxAdFormat.getSize());
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f14187b.a()) {
            this.f14191f.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f14187b.a()) {
            this.f14192g.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.REWARDED == this.f14187b.a()) {
            this.f14193h.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.NATIVE == this.f14187b.a()) {
            a(this.f14194i, MaxAdFormat.MREC.getSize());
        }
    }
}
