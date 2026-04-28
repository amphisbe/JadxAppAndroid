package Z8;

import C1.p;
import P4.f;
import a9.C0704a;
import android.content.Context;
import b9.i;
import b9.k;
import com.google.android.gms.ads.AdView;
import com.unity3d.scar.adapter.common.c;
import com.unity3d.scar.adapter.common.e;
import com.unity3d.services.ads.gmascar.handlers.ScarBannerAdHandler;
import com.unity3d.services.ads.gmascar.handlers.ScarInterstitialAdHandler;
import com.unity3d.services.ads.gmascar.handlers.ScarRewardedAdHandler;
import com.unity3d.services.banners.BannerView;
import e9.C3378a;
import f9.C3474a;
import f9.C3475b;
import f9.C3476c;
import f9.d;
import java.util.concurrent.ConcurrentHashMap;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f8915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f8916b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X8.a f8917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f8918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8920f;

    public a(c cVar, int i7) {
        this.f8919e = i7;
        this.f8918d = cVar;
    }

    @Override // com.unity3d.scar.adapter.common.e
    public final void a(Context context, X8.c cVar, ScarInterstitialAdHandler scarInterstitialAdHandler) {
        switch (this.f8919e) {
            case 0:
                b9.f fVar = new b9.f(context, cVar, (C0704a) this.f8920f, this.f8918d, 0);
                fVar.f11800g = new i(scarInterstitialAdHandler, fVar);
                AbstractC3777b.A(new C6.c(12, this, fVar, cVar));
                break;
            default:
                C3476c c3476c = new C3476c(context, cVar, (C3378a) this.f8920f, this.f8918d, 0);
                c3476c.f11800g = new d(scarInterstitialAdHandler, c3476c);
                AbstractC3777b.A(new C6.c(16, this, c3476c, cVar));
                break;
        }
    }

    @Override // com.unity3d.scar.adapter.common.e
    public final void b(Context context, BannerView bannerView, X8.c cVar, int i7, int i9, ScarBannerAdHandler scarBannerAdHandler) {
        switch (this.f8919e) {
            case 0:
                b9.c cVar2 = new b9.c(context, cVar, (C0704a) this.f8920f, this.f8918d, 0);
                cVar2.f11802h = bannerView;
                cVar2.f11803i = i7;
                cVar2.j = i9;
                cVar2.k = new AdView(context);
                cVar2.f11800g = new b9.e(scarBannerAdHandler, cVar2);
                AbstractC3777b.A(new p(cVar2, 11));
                break;
            default:
                C3474a c3474a = new C3474a(context, cVar, (C3378a) this.f8920f, this.f8918d, 1);
                c3474a.f31918h = bannerView;
                c3474a.f31919i = i7;
                c3474a.j = i9;
                c3474a.k = new AdView(context);
                c3474a.f11800g = new C3475b(scarBannerAdHandler, c3474a);
                AbstractC3777b.A(new p(c3474a, 18));
                break;
        }
    }

    @Override // com.unity3d.scar.adapter.common.e
    public final void c(Context context, X8.c cVar, ScarRewardedAdHandler scarRewardedAdHandler) {
        switch (this.f8919e) {
            case 0:
                b9.f fVar = new b9.f(context, cVar, (C0704a) this.f8920f, this.f8918d, 1);
                fVar.f11800g = new k(scarRewardedAdHandler, fVar);
                AbstractC3777b.A(new C6.c(13, this, fVar, cVar));
                break;
            default:
                C3476c c3476c = new C3476c(context, cVar, (C3378a) this.f8920f, this.f8918d, 1);
                c3476c.f11800g = new f9.e(scarRewardedAdHandler, c3476c);
                AbstractC3777b.A(new C6.c(17, this, c3476c, cVar));
                break;
        }
    }
}
