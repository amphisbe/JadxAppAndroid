package I3;

import N3.d;
import android.app.Activity;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.example.shortsky.ad.model.AdInfoModel;
import j8.InterfaceC3710a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdInfoModel f3912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N3.a f3913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3914d;

    @Override // N3.d
    public final void a(Activity context, N3.a aVar) {
        switch (this.f3911a) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                if (((InterfaceC3710a) this.f3914d) == null || this.f3912b == null) {
                    aVar.q(this.f3912b, "mInterstitialAd == null || mAdInfo == null");
                    break;
                } else if (!context.isFinishing() && !context.isDestroyed()) {
                    this.f3913c = aVar;
                    InterfaceC3710a interfaceC3710a = (InterfaceC3710a) this.f3914d;
                    if (interfaceC3710a != null && interfaceC3710a.isReady()) {
                        InterfaceC3710a interfaceC3710a2 = (InterfaceC3710a) this.f3914d;
                        if (interfaceC3710a2 != null) {
                            interfaceC3710a2.show(context);
                        }
                    } else {
                        aVar.q(this.f3912b, "not ready");
                        this.f3914d = null;
                        this.f3912b = null;
                        this.f3913c = null;
                    }
                    break;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                if (((MaxInterstitialAd) this.f3914d) == null || this.f3912b == null) {
                    aVar.q(this.f3912b, "mInterstitialAd == null || mAdInfo == null");
                    break;
                } else if (!context.isFinishing() && !context.isDestroyed()) {
                    this.f3913c = aVar;
                    MaxInterstitialAd maxInterstitialAd = (MaxInterstitialAd) this.f3914d;
                    if (maxInterstitialAd != null && maxInterstitialAd.isReady()) {
                        MaxInterstitialAd maxInterstitialAd2 = (MaxInterstitialAd) this.f3914d;
                        if (maxInterstitialAd2 != null) {
                            AdInfoModel adInfoModel = this.f3912b;
                            maxInterstitialAd2.showAd(adInfoModel != null ? adInfoModel.getPosition() : null, context);
                        }
                    } else {
                        N3.a aVar2 = this.f3913c;
                        if (aVar2 != null) {
                            aVar2.q(this.f3912b, "not ready");
                        }
                        this.f3914d = null;
                        this.f3912b = null;
                        this.f3913c = null;
                    }
                    break;
                }
                break;
        }
    }
}
