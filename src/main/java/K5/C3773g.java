package k5;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import y6.u0;

/* JADX INFO: renamed from: k5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3773g implements PAGInterstitialAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3768b f33896a;

    public C3773g(C3768b c3768b) {
        this.f33896a = c3768b;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
        C3768b c3768b = this.f33896a;
        C3774h c3774h = (C3774h) c3768b.f33878d;
        c3774h.f33901e = (MediationInterstitialAdCallback) c3774h.f33898b.onSuccess(c3774h);
        ((C3774h) c3768b.f33878d).f33902f = pAGInterstitialAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String str) {
        AdError adErrorQ = u0.q(i7, str);
        Log.w(PangleMediationAdapter.TAG, adErrorQ.toString());
        ((C3774h) this.f33896a.f33878d).f33898b.onFailure(adErrorQ);
    }
}
