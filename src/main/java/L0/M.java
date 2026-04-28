package L0;

import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class M implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0.n f5079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F0.r f5080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R1.q f5081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z5.e f5082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5083e;

    public M(C0.n nVar, R0.l lVar) {
        F0.r rVar = new F0.r(lVar, 4);
        this.f5079a = nVar;
        this.f5080b = rVar;
        this.f5081c = new R1.q(17);
        this.f5082d = new Z5.e(10);
        this.f5083e = 1048576;
    }

    @Override // L0.B
    public final AbstractC0529a a(C4663z c4663z) {
        c4663z.f39223b.getClass();
        c4663z.f39223b.getClass();
        return new N(c4663z, this.f5079a, this.f5080b, this.f5081c.D(c4663z), this.f5082d, this.f5083e);
    }
}
