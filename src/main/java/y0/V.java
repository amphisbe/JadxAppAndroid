package y0;

/* JADX INFO: loaded from: classes.dex */
public final class V implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f39001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f39002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C4640b f39007g = C4640b.f39044f;

    public final long a(int i7, int i9) {
        C4639a c4639aA = this.f39007g.a(i7);
        if (c4639aA.f39036b != -1) {
            return c4639aA.f39039e[i9];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        int i7;
        C4639a c4639aA;
        int i9;
        C4640b c4640b = this.f39007g;
        long j9 = this.f39004d;
        c4640b.getClass();
        if (j == Long.MIN_VALUE) {
            return -1;
        }
        if (j9 != -9223372036854775807L && j >= j9) {
            return -1;
        }
        int i10 = c4640b.f39050d;
        while (true) {
            i7 = c4640b.f39047a;
            if (i10 >= i7 || ((c4640b.a(i10).f39035a == Long.MIN_VALUE || c4640b.a(i10).f39035a > j) && ((i9 = (c4639aA = c4640b.a(i10)).f39036b) == -1 || c4639aA.a(-1) < i9))) {
                break;
            }
            i10++;
        }
        if (i10 < i7) {
            return i10;
        }
        return -1;
    }

    public final int c(int i7) {
        return this.f39007g.a(i7).a(-1);
    }

    public final boolean d(int i7) {
        return this.f39007g.a(i7).f39041g;
    }

    public final void e(Integer num, Object obj, int i7, long j, long j9, C4640b c4640b, boolean z3) {
        this.f39001a = num;
        this.f39002b = obj;
        this.f39003c = i7;
        this.f39004d = j;
        this.f39005e = j9;
        this.f39007g = c4640b;
        this.f39006f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !V.class.equals(obj.getClass())) {
            return false;
        }
        V v10 = (V) obj;
        return A0.A.a(this.f39001a, v10.f39001a) && A0.A.a(this.f39002b, v10.f39002b) && this.f39003c == v10.f39003c && this.f39004d == v10.f39004d && this.f39005e == v10.f39005e && this.f39006f == v10.f39006f && A0.A.a(this.f39007g, v10.f39007g);
    }

    public final int hashCode() {
        Integer num = this.f39001a;
        int iHashCode = (217 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj = this.f39002b;
        int iHashCode2 = (((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.f39003c) * 31;
        long j = this.f39004d;
        int i7 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j9 = this.f39005e;
        return this.f39007g.hashCode() + ((((i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f39006f ? 1 : 0)) * 31);
    }
}
