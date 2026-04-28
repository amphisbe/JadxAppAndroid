package g9;

import A0.o;
import P4.f;
import X8.d;
import android.content.Context;
import android.os.Bundle;
import c9.C1080a;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import e9.C3378a;
import n3.C4015c;
import qc.c;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3378a f32387c;

    @Override // P4.f
    public final void t(Context context, String str, d dVar, o oVar, C4015c c4015c) {
        C3378a c3378a = this.f32387c;
        c3378a.getClass();
        AdRequest.Builder requestAgent = new AdRequest.Builder().setRequestAgent(c3378a.f31471a.f1479b);
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_5");
        AdRequest adRequestBuild = requestAgent.addNetworkExtrasBundle(AdMobAdapter.class, bundle).build();
        c cVar = new c(26, oVar, c4015c);
        C1080a c1080a = new C1080a(1);
        c1080a.f12221b = str;
        c1080a.f12222c = cVar;
        int iOrdinal = dVar.ordinal();
        QueryInfo.generate(context, iOrdinal != 1 ? iOrdinal != 2 ? AdFormat.INTERSTITIAL : AdFormat.BANNER : AdFormat.REWARDED, adRequestBuild, c1080a);
    }

    @Override // P4.f
    public final void u(Context context, d dVar, o oVar, C4015c c4015c) {
        int iOrdinal = dVar.ordinal();
        t(context, iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "" : "gmaScarBiddingBannerSignal" : "gmaScarBiddingRewardedSignal" : "gmaScarBiddingInterstitialSignal", dVar, oVar, c4015c);
    }
}
