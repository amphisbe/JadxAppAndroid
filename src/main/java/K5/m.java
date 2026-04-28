package k5;

import R0.G;
import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import j5.C3705a;
import j5.C3707c;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements MediationRewardedAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationRewardedAdConfiguration f33914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f33915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j5.e f33916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3705a f33917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationRewardedAdCallback f33918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PAGRewardedAd f33919f;

    public m(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C3707c c3707c, j5.e eVar, C3705a c3705a) {
        this.f33914a = mediationRewardedAdConfiguration;
        this.f33915b = mediationAdLoadCallback;
        this.f33916c = eVar;
        this.f33917d = c3705a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        this.f33919f.setAdInteractionListener(new G(this, 22));
        if (context instanceof Activity) {
            this.f33919f.show((Activity) context);
        } else {
            this.f33919f.show(null);
        }
    }
}
