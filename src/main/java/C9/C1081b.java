package c9;

import A0.o;
import P4.f;
import X8.d;
import a9.C0704a;
import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import n3.C4015c;
import qc.c;

/* JADX INFO: renamed from: c9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1081b extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0704a f12223c;

    public final AdFormat P(d dVar) {
        int iOrdinal = dVar.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? AdFormat.UNKNOWN : AdFormat.BANNER : AdFormat.REWARDED : AdFormat.INTERSTITIAL;
    }

    @Override // P4.f
    public final void t(Context context, String str, d dVar, o oVar, C4015c c4015c) {
        AdRequest adRequestBuild = this.f12223c.b().build();
        c cVar = new c(26, oVar, c4015c);
        C1080a c1080a = new C1080a(0);
        c1080a.f12221b = str;
        c1080a.f12222c = cVar;
        QueryInfo.generate(context, P(dVar), adRequestBuild, c1080a);
    }

    @Override // P4.f
    public final void u(Context context, d dVar, o oVar, C4015c c4015c) {
        int iOrdinal = dVar.ordinal();
        t(context, iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "" : "gmaScarBiddingBannerSignal" : "gmaScarBiddingRewardedSignal" : "gmaScarBiddingInterstitialSignal", dVar, oVar, c4015c);
    }
}
