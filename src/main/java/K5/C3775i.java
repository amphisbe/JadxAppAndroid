package k5;

import android.net.Uri;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import y6.u0;

/* JADX INFO: renamed from: k5.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3775i implements PAGNativeAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3768b f33903a;

    public C3775i(C3768b c3768b) {
        this.f33903a = c3768b;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGNativeAd pAGNativeAd) {
        PAGNativeAd pAGNativeAd2 = pAGNativeAd;
        C3768b c3768b = this.f33903a;
        k kVar = (k) c3768b.f33878d;
        kVar.f33912g = pAGNativeAd2;
        PAGNativeAdData nativeAdData = pAGNativeAd2.getNativeAdData();
        kVar.setHeadline(nativeAdData.getTitle());
        kVar.setBody(nativeAdData.getDescription());
        kVar.setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            kVar.setIcon(new j(Uri.parse(nativeAdData.getIcon().getImageUrl())));
        }
        kVar.setOverrideClickHandling(true);
        kVar.setMediaView(nativeAdData.getMediaView());
        kVar.setAdChoicesContent(nativeAdData.getAdLogoView());
        k kVar2 = (k) c3768b.f33878d;
        kVar2.f33911f = (MediationNativeAdCallback) kVar2.f33907b.onSuccess(kVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String str) {
        AdError adErrorQ = u0.q(i7, str);
        Log.w(PangleMediationAdapter.TAG, adErrorQ.toString());
        ((k) this.f33903a.f33878d).f33907b.onFailure(adErrorQ);
    }
}
