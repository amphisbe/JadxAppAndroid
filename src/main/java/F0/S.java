package F0;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S f2703c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2705b;

    static {
        S s3 = new S(0L, 0L);
        new S(Long.MAX_VALUE, Long.MAX_VALUE);
        new S(Long.MAX_VALUE, 0L);
        new S(0L, Long.MAX_VALUE);
        f2703c = s3;
    }

    public S(long j, long j9) {
        A0.b.e(j >= 0);
        A0.b.e(j9 >= 0);
        this.f2704a = j;
        this.f2705b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || S.class != obj.getClass()) {
            return false;
        }
        S s3 = (S) obj;
        return this.f2704a == s3.f2704a && this.f2705b == s3.f2705b;
    }

    public final int hashCode() {
        return (((int) this.f2704a) * 31) + ((int) this.f2705b);
    }
}
