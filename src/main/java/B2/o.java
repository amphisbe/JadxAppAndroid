package b2;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.f f10529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S1.b f10530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D6.e f10531c;

    static {
        androidx.work.r.e("WMFgUpdater");
    }

    public o(WorkDatabase workDatabase, S1.b bVar, a2.f fVar) {
        this.f10530b = bVar;
        this.f10529a = fVar;
        this.f10531c = workDatabase.u();
    }
}
