package D0;

import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeSet f1210b = new TreeSet(new q());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1211c;

    public r(long j) {
        this.f1209a = j;
    }

    public final void a(u uVar, long j) {
        while (this.f1211c + j > this.f1209a && !this.f1210b.isEmpty()) {
            h hVar = (h) this.f1210b.first();
            synchronized (uVar) {
                uVar.l(hVar);
            }
        }
    }

    public final void b(u uVar, v vVar) {
        this.f1210b.add(vVar);
        this.f1211c += vVar.f1177c;
        a(uVar, 0L);
    }
}
