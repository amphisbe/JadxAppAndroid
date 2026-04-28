package k5;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import y6.u0;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements PAGRewardedAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3768b f33913a;

    public l(C3768b c3768b) {
        this.f33913a = c3768b;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        C3768b c3768b = this.f33913a;
        m mVar = (m) c3768b.f33878d;
        mVar.f33918e = (MediationRewardedAdCallback) mVar.f33915b.onSuccess(mVar);
        ((m) c3768b.f33878d).f33919f = pAGRewardedAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String str) {
        AdError adErrorQ = u0.q(i7, str);
        Log.w(PangleMediationAdapter.TAG, adErrorQ.toString());
        ((m) this.f33913a.f33878d).f33915b.onFailure(adErrorQ);
    }
}
