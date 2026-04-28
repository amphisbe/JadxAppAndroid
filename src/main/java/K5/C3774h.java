package k5;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import d4.C3303a;
import j5.C3705a;
import j5.C3707c;

/* JADX INFO: renamed from: k5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3774h implements MediationInterstitialAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationInterstitialAdConfiguration f33897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f33898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j5.e f33899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3705a f33900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationInterstitialAdCallback f33901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PAGInterstitialAd f33902f;

    public C3774h(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C3707c c3707c, j5.e eVar, C3705a c3705a) {
        this.f33897a = mediationInterstitialAdConfiguration;
        this.f33898b = mediationAdLoadCallback;
        this.f33899c = eVar;
        this.f33900d = c3705a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public final void showAd(Context context) {
        this.f33902f.setAdInteractionListener(new C3303a(this, 12));
        if (context instanceof Activity) {
            this.f33902f.show((Activity) context);
        } else {
            this.f33902f.show(null);
        }
    }
}
