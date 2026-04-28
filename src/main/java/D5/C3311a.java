package d5;

import com.facebook.ads.AudienceNetworkAds;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;

/* JADX INFO: renamed from: d5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3311a implements AudienceNetworkAds.InitListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C3311a f31030d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31031a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31032b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f31033c = new ArrayList();

    @Override // com.facebook.ads.AudienceNetworkAds.InitListener
    public final void onInitialized(AudienceNetworkAds.InitResult initResult) {
        this.f31031a = false;
        this.f31032b = initResult.isSuccess();
        ArrayList<C3312b> arrayList = this.f31033c;
        for (C3312b c3312b : arrayList) {
            if (initResult.isSuccess()) {
                c3312b.f31034a.onInitializationSucceeded();
            } else {
                c3312b.f31034a.onInitializationFailed(new AdError(104, initResult.getMessage(), FacebookMediationAdapter.ERROR_DOMAIN).getMessage());
            }
        }
        arrayList.clear();
    }
}
