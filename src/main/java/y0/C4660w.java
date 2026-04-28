package y0;

/* JADX INFO: renamed from: y0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4660w implements InterfaceC4644f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4660w f39212f = new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f39215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f39216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39217e;

    public C4660w(long j, long j9, long j10, float f5, float f10) {
        this.f39213a = j;
        this.f39214b = j9;
        this.f39215c = j10;
        this.f39216d = f5;
        this.f39217e = f10;
    }

    public final C4659v a() {
        C4659v c4659v = new C4659v();
        c4659v.f39207a = this.f39213a;
        c4659v.f39208b = this.f39214b;
        c4659v.f39209c = this.f39215c;
        c4659v.f39210d = this.f39216d;
        c4659v.f39211e = this.f39217e;
        return c4659v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4660w)) {
            return false;
        }
        C4660w c4660w = (C4660w) obj;
        return this.f39213a == c4660w.f39213a && this.f39214b == c4660w.f39214b && this.f39215c == c4660w.f39215c && this.f39216d == c4660w.f39216d && this.f39217e == c4660w.f39217e;
    }

    public final int hashCode() {
        long j = this.f39213a;
        long j9 = this.f39214b;
        int i7 = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f39215c;
        int i9 = (i7 + ((int) ((j10 >>> 32) ^ j10))) * 31;
        float f5 = this.f39216d;
        int iFloatToIntBits = (i9 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f10 = this.f39217e;
        return iFloatToIntBits + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }
}
