package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C13297n implements InterfaceC2688kk {
    public static byte[] A06;
    public static String[] A07 = {"QubeI9WU03qBZcNvE4IUkWvlw0NRrBK6", "F1d068LLA73yClDAGmhas6o", "9YpbVeLOd0f6m", "7Ycu3nAZXESMUbUrutcG9271koISuOhT", "QjcyZL4t35rbWMpE5hp6oYgD7sVhkS0D", "M48I8dHdEQTg0rHaHaNT6qI1", "cVfJzOsNywAlxLknvQSr1dDTMZn5TIAU", "kJeh17rnzHgOQ2HfO7oDpw4wPPnH7lFe"};
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long[] A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C13297n A01(long j, long j9, C1545Gl c1545Gl, C4J c4j) {
        int iA0L;
        int i7 = c1545Gl.A04;
        int i9 = c1545Gl.A03;
        int iA0C = c4j.A0C();
        if ((iA0C & 1) != 1 || (iA0L = c4j.A0L()) == 0) {
            return null;
        }
        long jA0U = AbstractC12384a.A0U(iA0L, ((long) i7) * 1000000, i9);
        if ((iA0C & 6) != 6) {
            return new C13297n(j9, c1545Gl.A02, jA0U);
        }
        long jA0Q = c4j.A0Q();
        long[] jArr = new long[100];
        for (int i10 = 0; i10 < 100; i10++) {
            jArr[i10] = c4j.A0I();
        }
        if (j != -1 && j != j9 + jA0Q) {
            AnonymousClass44.A07(A02(27, 10, 78), A02(2, 25, 105) + j + A02(0, 2, 40) + (j9 + jA0Q));
        }
        return new C13297n(j9, c1545Gl.A02, jA0U, jA0Q, jArr);
    }

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A07[2] = "La6";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 30);
            i11++;
        }
    }

    public static void A03() {
        A06 = new byte[]{114, 102, -33, -48, -43, -50, -89, -21, -24, -5, -24, -89, -6, -16, 1, -20, -89, -12, -16, -6, -12, -24, -5, -22, -17, -63, -89, -60, -43, -38, -45, -65, -47, -47, -41, -47, -34};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final C1555Gv A8t(long j) {
        double d9;
        if (!AAa()) {
            return new C1555Gv(new C1557Gx(0L, this.A03 + ((long) this.A00)));
        }
        long jA0T = AbstractC12384a.A0T(j, 0L, this.A04);
        double d10 = (jA0T * 100.0d) / this.A04;
        if (d10 <= 0.0d) {
            d9 = 0.0d;
        } else if (d10 >= 100.0d) {
            d9 = 256.0d;
        } else {
            int i7 = (int) d10;
            double d11 = ((long[]) C3M.A02(this.A05))[i7];
            d9 = (((i7 == 99 ? 256.0d : r9[i7 + 1]) - d11) * (d10 - ((double) i7))) + d11;
        }
        return new C1555Gv(new C1557Gx(jA0T, this.A03 + AbstractC12384a.A0T(Math.round((d9 / 256.0d) * this.A02), this.A00, this.A02 - 1)));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2688kk
    public final long A99(long j) {
        long j9 = j - this.A03;
        if (!AAa() || j9 <= this.A00) {
            return 0L;
        }
        long[] jArr = (long[]) C3M.A02(this.A05);
        double d9 = (j9 * 256.0d) / this.A02;
        int iA0L = AbstractC12384a.A0L(jArr, (long) d9, true, true);
        long jA00 = A00(iA0L);
        long j10 = jArr[iA0L];
        long jA002 = A00(iA0L + 1);
        long j11 = iA0L == 99 ? 256L : jArr[iA0L + 1];
        String[] strArr = A07;
        if (strArr[0].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A07[6] = "PlWtaQzxKmV3LAe12cSeUsJTirSwbfkK";
        return Math.round((jA002 - jA00) * (j10 == j11 ? 0.0d : (d9 - j10) / (j11 - j10))) + jA00;
    }

    static {
        A03();
    }

    public C13297n(long j, int i7, long j9) {
        this(j, i7, j9, -1L, null);
    }

    public C13297n(long j, int i7, long j9, long j10, long[] jArr) {
        this.A03 = j;
        this.A00 = i7;
        this.A04 = j9;
        this.A05 = jArr;
        this.A02 = j10;
        this.A01 = j10 != -1 ? j + j10 : -1L;
    }

    private long A00(int i7) {
        return (this.A04 * ((long) i7)) / 100;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2688kk
    public final long A7b() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final long A7l() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1556Gw
    public final boolean AAa() {
        return this.A05 != null;
    }
}
