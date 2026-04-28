package k5;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import y6.u0;

/* JADX INFO: renamed from: k5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3770d implements PAGBannerAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3771e f33885a;

    public C3770d(C3771e c3771e) {
        this.f33885a = c3771e;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGBannerAd pAGBannerAd) {
        PAGBannerAd pAGBannerAd2 = pAGBannerAd;
        C3771e c3771e = this.f33885a;
        pAGBannerAd2.setAdInteractionListener(c3771e.f33889d);
        C3772f c3772f = c3771e.f33889d;
        c3772f.f33895f.addView(pAGBannerAd2.getBannerView());
        c3772f.f33894e = (MediationBannerAdCallback) c3772f.f33891b.onSuccess(c3772f);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String str) {
        AdError adErrorQ = u0.q(i7, str);
        Log.w(PangleMediationAdapter.TAG, adErrorQ.toString());
        this.f33885a.f33889d.f33891b.onFailure(adErrorQ);
    }
}
