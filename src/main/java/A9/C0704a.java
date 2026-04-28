package a9;

import D6.b;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import m.AbstractC3879d;

/* JADX INFO: renamed from: a9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0704a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f9118a;

    public final AdRequest a(String str) {
        return str.isEmpty() ? b().build() : b().setAdString(str).build();
    }

    public final AdRequest.Builder b() {
        return new AdRequest.Builder().setRequestAgent(this.f9118a.f1479b).addNetworkExtrasBundle(AdMobAdapter.class, AbstractC3879d.h("query_info_type", "requester_type_5"));
    }
}
