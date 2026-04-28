package L0;

/* JADX INFO: renamed from: L0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0544p extends AbstractC0540l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f5203e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5205d;

    public C0544p(y0.X x3, Object obj, Object obj2) {
        super(x3);
        this.f5204c = obj;
        this.f5205d = obj2;
    }

    @Override // L0.AbstractC0540l, y0.X
    public final int b(Object obj) {
        Object obj2;
        if (f5203e.equals(obj) && (obj2 = this.f5205d) != null) {
            obj = obj2;
        }
        return this.f5189b.b(obj);
    }

    @Override // L0.AbstractC0540l, y0.X
    public final y0.V f(int i7, y0.V v10, boolean z3) {
        this.f5189b.f(i7, v10, z3);
        if (A0.A.a(v10.f39002b, this.f5205d) && z3) {
            v10.f39002b = f5203e;
        }
        return v10;
    }

    @Override // L0.AbstractC0540l, y0.X
    public final Object l(int i7) {
        Object objL = this.f5189b.l(i7);
        return A0.A.a(objL, this.f5205d) ? f5203e : objL;
    }

    @Override // L0.AbstractC0540l, y0.X
    public final y0.W m(int i7, y0.W w9, long j) {
        this.f5189b.m(i7, w9, j);
        if (A0.A.a(w9.f39011a, this.f5204c)) {
            w9.f39011a = y0.W.f39008q;
        }
        return w9;
    }
}
