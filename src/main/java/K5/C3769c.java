package k5;

import R0.G;
import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import j5.C3705a;
import j5.C3707c;

/* JADX INFO: renamed from: k5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3769c implements MediationAppOpenAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationAppOpenAdConfiguration f33879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f33880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j5.e f33881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3705a f33882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationAppOpenAdCallback f33883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PAGAppOpenAd f33884f;

    public C3769c(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C3707c c3707c, j5.e eVar, C3705a c3705a) {
        this.f33879a = mediationAppOpenAdConfiguration;
        this.f33880b = mediationAdLoadCallback;
        this.f33881c = eVar;
        this.f33882d = c3705a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public final void showAd(Context context) {
        this.f33884f.setAdInteractionListener(new G(this, 21));
        if (context instanceof Activity) {
            this.f33884f.show((Activity) context);
        } else {
            this.f33884f.show(null);
        }
    }
}
