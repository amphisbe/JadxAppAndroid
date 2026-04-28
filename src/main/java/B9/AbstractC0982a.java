package b9;

import a9.C0704a;
import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import e9.C3378a;

/* JADX INFO: renamed from: b9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0982a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X8.c f11797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.unity3d.scar.adapter.common.c f11798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f11800g;

    public /* synthetic */ AbstractC0982a(Context context, X8.c cVar, Object obj, com.unity3d.scar.adapter.common.c cVar2, int i7) {
        this.f11794a = i7;
        this.f11796c = context;
        this.f11797d = cVar;
        this.f11799f = obj;
        this.f11798e = cVar2;
    }

    public final void a(X8.b bVar) {
        AdRequest adRequestBuild;
        switch (this.f11794a) {
            case 0:
                AdRequest adRequestA = ((C0704a) this.f11799f).a(this.f11797d.f8487d);
                if (bVar != null) {
                    ((AbstractC0983b) this.f11800g).f11801a = bVar;
                }
                b(adRequestA);
                break;
            default:
                String str = this.f11797d.f8487d;
                C3378a c3378a = (C3378a) this.f11799f;
                c3378a.getClass();
                if (str.isEmpty()) {
                    AdRequest.Builder requestAgent = new AdRequest.Builder().setRequestAgent(c3378a.f31471a.f1479b);
                    Bundle bundle = new Bundle();
                    bundle.putString("query_info_type", "requester_type_5");
                    adRequestBuild = requestAgent.addNetworkExtrasBundle(AdMobAdapter.class, bundle).build();
                } else {
                    AdRequest.Builder requestAgent2 = new AdRequest.Builder().setRequestAgent(c3378a.f31471a.f1479b);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("query_info_type", "requester_type_5");
                    adRequestBuild = requestAgent2.addNetworkExtrasBundle(AdMobAdapter.class, bundle2).setAdString(str).build();
                }
                if (bVar != null) {
                    ((AbstractC0983b) this.f11800g).f11801a = bVar;
                }
                b(adRequestBuild);
                break;
        }
    }

    public abstract void b(AdRequest adRequest);
}
