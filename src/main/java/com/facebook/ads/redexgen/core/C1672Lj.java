package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1672Lj {
    public static byte[] A0W;
    public static String[] A0X = {"lVJcyHuE1PJb579Sb1LAAlg5vS4NZYMV", "qyLkbqfl0JpOOnDgJdZjiTPjgkzmhXwK", "qCNdEz7ripOZNNb3yCY8Ki49zW8UWRt4", "Cjqz4QIw8w0k6KevPFem8GYP4yUKgFOK", "ptM4eVx6M57F8Ll6MNcW2L659ErB2sOY", "McIwIiSAB", "OKPGVpQZykPiX00cv", "DTBK8GKi"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final long A0A;
    public final long A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final long A0G;
    public final C1670Lh A0H;
    public final C1671Li A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final Map<String, String> A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0W, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            byte b8 = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 89);
            if (A0X[4].charAt(24) == 'w') {
                throw new RuntimeException();
            }
            A0X[3] = "PXVGXjtmkErHxa13ZrhtcOEvw3ek";
            bArrCopyOfRange[i11] = b8;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0W = new byte[]{72, 68};
    }

    static {
        A01();
    }

    public C1672Lj() {
        this(A00(0, 0, 39), -1L, false, -1, -1, -1, -1, false, false, -1, -1L, new C1671Li(), -1L, false, -1, -1, -1L, -1L, -1, null, -1, null, null, C1670Lh.A02, -1, false, A00(0, 0, 39), A00(0, 0, 39), A00(0, 0, 39), null, -1L, -1L);
    }

    public C1672Lj(C1672Lj c1672Lj) {
        this(c1672Lj, c1672Lj.A0N);
    }

    public C1672Lj(C1672Lj c1672Lj, String str) {
        this(c1672Lj.A0M, c1672Lj.A0A, c1672Lj.A0T, c1672Lj.A08, c1672Lj.A07, c1672Lj.A00, c1672Lj.A09, c1672Lj.A0V, c1672Lj.A0S, c1672Lj.A05, c1672Lj.A0C, c1672Lj.A0I, c1672Lj.A0F, c1672Lj.A0U, c1672Lj.A06, c1672Lj.A02, c1672Lj.A0E, c1672Lj.A0B, c1672Lj.A01, c1672Lj.A0Q, c1672Lj.A04, c1672Lj.A0K, c1672Lj.A0J, c1672Lj.A0H, c1672Lj.A03, c1672Lj.A0R, c1672Lj.A0O, c1672Lj.A0L, c1672Lj.A0P, str, -1L, -1L);
    }

    public C1672Lj(String str, long j, boolean z3, int i7, int i9, int i10, int i11, boolean z7, boolean z10, int i12, long j9, C1671Li c1671Li, long j10, boolean z11, int i13, int i14, long j11, long j12, int i15, Map<String, String> map, int i16, String str2, String str3, C1670Lh c1670Lh, int i17, boolean z12, String str4, String str5, String str6, String str7, long j13, long j14) {
        this.A0Q = new HashMap();
        this.A0M = str;
        this.A0A = j;
        this.A0T = z3;
        this.A08 = i7;
        this.A07 = i9;
        this.A00 = i10;
        this.A09 = i11;
        this.A0V = z7;
        this.A0S = z10;
        this.A05 = i12;
        this.A0C = j9;
        this.A0I = c1671Li;
        this.A0F = j10;
        this.A0U = z11;
        this.A06 = i13;
        this.A02 = i14;
        this.A0E = j11;
        this.A0B = j12;
        this.A01 = i15;
        this.A04 = i16;
        this.A0J = str3;
        this.A0K = str2;
        if (map != null) {
            this.A0Q.putAll(map);
        }
        this.A0H = c1670Lh;
        this.A03 = i17;
        this.A0R = z12;
        this.A0O = str4;
        this.A0L = str5;
        this.A0P = str6;
        this.A0N = str7;
        this.A0G = j13;
        this.A0D = j14;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(this.A0M);
        String strA00 = A00(0, 2, 61);
        return sbAppend.append(strA00).append(this.A0A).append(strA00).append(this.A0T).append(strA00).append(this.A08).append(strA00).append(this.A07).append(strA00).append(this.A00).append(strA00).append(this.A09).append(strA00).append(this.A0V).append(strA00).append(this.A0S).append(strA00).append(this.A05).append(strA00).append(this.A0E).append(strA00).append(this.A0B).append(strA00).append(this.A01).append(strA00).append(this.A04).append(strA00).append(this.A06).append(strA00).append(this.A02).append(strA00).append(this.A03).append(strA00).append(this.A0R).append(strA00).append(this.A0O).toString();
    }
}
