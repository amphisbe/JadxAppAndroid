package y0;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h0 f39116e = new h0(0, 1.0f, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f39120d;

    public h0(int i7, float f5, int i9, int i10) {
        this.f39117a = i7;
        this.f39118b = i9;
        this.f39119c = i10;
        this.f39120d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f39117a == h0Var.f39117a && this.f39118b == h0Var.f39118b && this.f39119c == h0Var.f39119c && this.f39120d == h0Var.f39120d;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f39120d) + ((((((217 + this.f39117a) * 31) + this.f39118b) * 31) + this.f39119c) * 31);
    }
}
