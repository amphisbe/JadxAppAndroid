package f9;

import android.app.Activity;
import android.content.Context;
import b9.AbstractC0982a;
import b9.AbstractC0983b;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import e9.C3378a;

/* JADX INFO: renamed from: f9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3476c extends AbstractC0982a implements X8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f31923h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3476c(Context context, X8.c cVar, C3378a c3378a, com.unity3d.scar.adapter.common.c cVar2, int i7) {
        super(context, cVar, c3378a, cVar2, 1);
        this.f31923h = i7;
    }

    @Override // b9.AbstractC0982a
    public final void b(AdRequest adRequest) {
        switch (this.f31923h) {
            case 0:
                InterstitialAd.load(this.f11796c, this.f11797d.f8486c, adRequest, ((d) ((AbstractC0983b) this.f11800g)).f31926d);
                break;
            default:
                RewardedAd.load(this.f11796c, this.f11797d.f8486c, adRequest, ((e) ((AbstractC0983b) this.f11800g)).f31930d);
                break;
        }
    }

    @Override // X8.a
    public final void show(Activity activity) {
        switch (this.f31923h) {
            case 0:
                Object obj = this.f11795b;
                if (obj == null) {
                    this.f11798e.handleError(com.unity3d.scar.adapter.common.a.a(this.f11797d));
                } else {
                    ((InterstitialAd) obj).show(activity);
                }
                break;
            default:
                Object obj2 = this.f11795b;
                if (obj2 == null) {
                    this.f11798e.handleError(com.unity3d.scar.adapter.common.a.a(this.f11797d));
                } else {
                    ((RewardedAd) obj2).show(activity, ((e) ((AbstractC0983b) this.f11800g)).f31931e);
                }
                break;
        }
    }
}
