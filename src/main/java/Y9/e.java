package Y9;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8659a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8660b;

    static {
        Integer num = T9.a.f7605a;
        f8660b = (num == null || num.intValue() >= 34) ? new Z9.a() : new b();
    }

    public abstract int a(int i7);

    public abstract int b();

    public int c(int i7) {
        return d(0, i7);
    }

    public int d(int i7, int i9) {
        int iB;
        int i10;
        int iA;
        if (i9 <= i7) {
            throw new IllegalArgumentException(T8.a.d(Integer.valueOf(i7), Integer.valueOf(i9)).toString());
        }
        int i11 = i9 - i7;
        if (i11 > 0 || i11 == Integer.MIN_VALUE) {
            if (((-i11) & i11) == i11) {
                iA = a(31 - Integer.numberOfLeadingZeros(i11));
            } else {
                do {
                    iB = b() >>> 1;
                    i10 = iB % i11;
                } while ((i11 - 1) + (iB - i10) < 0);
                iA = i10;
            }
            return i7 + iA;
        }
        while (true) {
            int iB2 = b();
            if (i7 <= iB2 && iB2 < i9) {
                return iB2;
            }
        }
    }

    public long e() {
        return (((long) b()) << 32) + ((long) b());
    }

    public long f(long j, long j9) {
        long jE;
        long j10;
        long jA;
        int iB;
        if (j9 <= j) {
            throw new IllegalArgumentException(T8.a.d(Long.valueOf(j), Long.valueOf(j9)).toString());
        }
        long j11 = j9 - j;
        if (j11 > 0) {
            if (((-j11) & j11) == j11) {
                int i7 = (int) j11;
                int i9 = (int) (j11 >>> 32);
                if (i7 != 0) {
                    iB = a(31 - Integer.numberOfLeadingZeros(i7));
                } else if (i9 == 1) {
                    iB = b();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i9))) << 32) + (((long) b()) & 4294967295L);
                }
                jA = ((long) iB) & 4294967295L;
            } else {
                do {
                    jE = e() >>> 1;
                    j10 = jE % j11;
                } while ((j11 - 1) + (jE - j10) < 0);
                jA = j10;
            }
            return j + jA;
        }
        while (true) {
            long jE2 = e();
            if (j <= jE2 && jE2 < j9) {
                return jE2;
            }
        }
    }
}
