package F0;

import L0.C0539k;
import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import java.util.UUID;
import n3.C4015c;
import y0.AbstractC4645g;
import y0.C4641c;

/* JADX INFO: renamed from: F0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0465l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4015c f2811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B8.c f2812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0539k f2813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N0.j f2814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0462i f2815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O0.e f2816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G0.w f2817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Looper f2818i;
    public final C4641c j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final S f2820m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0461h f2821n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f2822o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f2823p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2824q;

    public C0465l(Context context) {
        O0.e eVar;
        C4015c c4015c = new C4015c(context);
        C0539k c0539k = new C0539k(context, new R0.l());
        N0.j jVar = new N0.j(context);
        C0462i c0462i = new C0462i();
        h6.N n10 = O0.e.f6009n;
        synchronized (O0.e.class) {
            try {
                if (O0.e.f6016u == null) {
                    J0.c cVar = new J0.c(context);
                    O0.e.f6016u = new O0.e((Context) cVar.f4192c, (HashMap) cVar.f4193d, cVar.f4191b, (B8.c) cVar.f4194e, cVar.f4190a);
                }
                eVar = O0.e.f6016u;
            } catch (Throwable th) {
                throw th;
            }
        }
        B8.c cVar2 = A0.c.f22W7;
        G0.w wVar = new G0.w(cVar2);
        this.f2810a = context;
        this.f2811b = c4015c;
        this.f2813d = c0539k;
        this.f2814e = jVar;
        this.f2815f = c0462i;
        this.f2816g = eVar;
        this.f2817h = wVar;
        Looper looperMyLooper = Looper.myLooper();
        this.f2818i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.j = C4641c.f39055f;
        this.k = 1;
        this.f2819l = true;
        this.f2820m = S.f2703c;
        UUID uuid = AbstractC4645g.f39107a;
        this.f2821n = new C0461h(A0.A.v(20L), A0.A.v(500L), 0.999f);
        this.f2812c = cVar2;
        this.f2822o = 500L;
        this.f2823p = 2000L;
    }
}
