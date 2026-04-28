package k5;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import j5.C3705a;
import j5.C3707c;

/* JADX INFO: renamed from: k5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3772f implements MediationBannerAd, PAGBannerAdInteractionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationBannerAdConfiguration f33890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f33891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j5.e f33892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3705a f33893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationBannerAdCallback f33894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f33895f;

    public C3772f(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C3707c c3707c, j5.e eVar, C3705a c3705a) {
        this.f33890a = mediationBannerAdConfiguration;
        this.f33891b = mediationAdLoadCallback;
        this.f33892c = eVar;
        this.f33893d = c3705a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public final View getView() {
        return this.f33895f;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public final void onAdClicked() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f33894e;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public final void onAdDismissed() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public final void onAdShowed() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f33894e;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }
}
