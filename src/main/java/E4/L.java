package E4;

import android.app.Activity;
import d.AbstractActivityC3295p;

/* JADX INFO: loaded from: classes2.dex */
public final class L implements y2.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f2178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.a f2181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P9.j f2182e;

    /* JADX WARN: Multi-variable type inference failed */
    public L(AbstractActivityC3295p abstractActivityC3295p, String str, String str2, W9.a aVar, W9.l lVar) {
        this.f2178a = abstractActivityC3295p;
        this.f2179b = str;
        this.f2180c = str2;
        this.f2181d = aVar;
        this.f2182e = (P9.j) lVar;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [P9.j, W9.l] */
    @Override // y2.s
    public final void a(Activity activity) {
        y2.t.f39290g.f39293b.remove(this);
        ?? r42 = this.f2182e;
        com.facebook.appevents.g.w(this.f2178a, new K(this.f2179b, this.f2180c, this.f2181d, r42, null));
    }
}
