package b9;

import a9.C0704a;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC0982a implements X8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11809h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Context context, X8.c cVar, C0704a c0704a, com.unity3d.scar.adapter.common.c cVar2, int i7) {
        super(context, cVar, c0704a, cVar2, 0);
        this.f11809h = i7;
    }

    @Override // b9.AbstractC0982a
    public final void b(AdRequest adRequest) {
        switch (this.f11809h) {
            case 0:
                InterstitialAd.load(this.f11796c, this.f11797d.f8486c, adRequest, ((i) ((AbstractC0983b) this.f11800g)).f11816d);
                break;
            default:
                RewardedAd.load(this.f11796c, this.f11797d.f8486c, adRequest, ((k) ((AbstractC0983b) this.f11800g)).f11822d);
                break;
        }
    }

    @Override // X8.a
    public final void show(Activity activity) {
        switch (this.f11809h) {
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
                    ((RewardedAd) obj2).show(activity, ((k) ((AbstractC0983b) this.f11800g)).f11823e);
                }
                break;
        }
    }
}
