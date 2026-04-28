package Pb;

/* JADX INFO: renamed from: Pb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0598f extends dc.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6584b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598f(D0.m mVar, dc.H h9, G1.b bVar) {
        super(h9);
        this.f6586d = mVar;
        this.f6585c = bVar;
    }

    @Override // dc.o, dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f6584b) {
            case 0:
                C0599g c0599g = (C0599g) this.f6585c;
                D0.m mVar = (D0.m) this.f6586d;
                synchronized (c0599g) {
                    if (mVar.f1201b) {
                        return;
                    }
                    mVar.f1201b = true;
                    super.close();
                    ((G1.b) ((D0.m) this.f6586d).f1202c).b();
                    return;
                }
            default:
                synchronized (((lc.d) ((D0.m) this.f6586d).f1205f)) {
                    try {
                        D0.m mVar2 = (D0.m) this.f6586d;
                        if (mVar2.f1201b) {
                            return;
                        }
                        mVar2.f1201b = true;
                        super.close();
                        ((G1.b) this.f6585c).b();
                        return;
                    } finally {
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598f(C0599g c0599g, D0.m mVar, dc.H h9) {
        super(h9);
        this.f6585c = c0599g;
        this.f6586d = mVar;
    }
}
