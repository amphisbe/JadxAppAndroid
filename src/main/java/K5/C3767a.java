package k5;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import y6.u0;

/* JADX INFO: renamed from: k5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3767a implements PAGAppOpenAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3768b f33874a;

    public C3767a(C3768b c3768b) {
        this.f33874a = c3768b;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
        C3768b c3768b = this.f33874a;
        C3769c c3769c = (C3769c) c3768b.f33878d;
        c3769c.f33883e = (MediationAppOpenAdCallback) c3769c.f33880b.onSuccess(c3769c);
        ((C3769c) c3768b.f33878d).f33884f = pAGAppOpenAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String str) {
        AdError adErrorQ = u0.q(i7, str);
        Log.w(PangleMediationAdapter.TAG, adErrorQ.toString());
        ((C3769c) this.f33874a.f33878d).f33880b.onFailure(adErrorQ);
    }
}
