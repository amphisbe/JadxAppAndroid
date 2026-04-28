package N0;

import h6.B;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5867b;

    public d(C4655q c4655q, int i7) {
        this.f5866a = (c4655q.f39172d & 1) != 0;
        this.f5867b = j.F0(i7, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        return B.f32654a.c(this.f5867b, dVar.f5867b).c(this.f5866a, dVar.f5866a).e();
    }
}
