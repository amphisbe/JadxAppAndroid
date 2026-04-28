package k5;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import j5.C3705a;
import j5.C3707c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends UnifiedNativeAdMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationNativeAdConfiguration f33906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f33907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3707c f33908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j5.e f33909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3705a f33910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediationNativeAdCallback f33911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PAGNativeAd f33912g;

    public k(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C3707c c3707c, j5.e eVar, C3705a c3705a) {
        this.f33906a = mediationNativeAdConfiguration;
        this.f33907b = mediationAdLoadCallback;
        this.f33908c = c3707c;
        this.f33909d = eVar;
        this.f33910e = c3705a;
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public final void trackViews(View view, Map map, Map map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        View view2 = (View) map3.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.f33912g.registerViewForInteraction((ViewGroup) view, new ArrayList(map3.values()), arrayList, (View) null, new Z6.a(this, 21));
        getAdChoicesContent().setOnClickListener(new I5.h(this, 3));
    }
}
