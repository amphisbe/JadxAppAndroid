package com.facebook.ads.redexgen.core;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1439Cj {
    public static String[] A07 = {"1TUPUvqjuckMieKxy618dXqeho2I2nXO", "1tw", "Rv8BHxt03y9lIrpcW4kHhbfWsqmFKBVK", "r8Px", "D2vXeeTjlCXB4Odv", "hN", "uuD40", "TpLNmCJV5wG1YwTXf3toM93vl9iWeWk7"};
    public long A00;
    public C2768mG A01;
    public C2768mG A02;
    public C2768mG A03;
    public final int A04;
    public final C4J A05 = new C4J(32);
    public final EO A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C2768mG A04(C2768mG c2768mG, C2848nY c2848nY, C1441Cl c1441Cl, C4J c4j) {
        int iA0M;
        long j = c1441Cl.A01;
        c4j.A0d(1);
        C2768mG c2768mGA03 = A03(c2768mG, j, c4j.A0l(), 1);
        long j9 = j + 1;
        byte b8 = c4j.A0l()[0];
        boolean z3 = (b8 & ByteCompanionObject.MIN_VALUE) != 0;
        int i7 = b8 & ByteCompanionObject.MAX_VALUE;
        C5N c5n = c2848nY.A05;
        if (c5n.A04 == null) {
            c5n.A04 = new byte[16];
        } else {
            Arrays.fill(c5n.A04, (byte) 0);
        }
        C2768mG c2768mGA032 = A03(c2768mGA03, j9, c5n.A04, i7);
        long j10 = j9 + ((long) i7);
        if (z3) {
            c4j.A0d(2);
            c2768mGA032 = A03(c2768mGA032, j10, c4j.A0l(), 2);
            j10 += 2;
            iA0M = c4j.A0M();
        } else {
            iA0M = 1;
            if (A07[7].charAt(5) == 'i') {
                throw new RuntimeException();
            }
            A07[7] = "Hpyz1f8ALnZx1iP9R6alck8MxH3P54oK";
        }
        int[] iArr = c5n.A06;
        if (iArr == null || iArr.length < iA0M) {
            iArr = new int[iA0M];
        }
        int[] iArr2 = c5n.A07;
        if (iArr2 == null || iArr2.length < iA0M) {
            iArr2 = new int[iA0M];
        }
        if (z3) {
            int i9 = iA0M * 6;
            c4j.A0d(i9);
            c2768mGA032 = A03(c2768mGA032, j10, c4j.A0l(), i9);
            j10 += (long) i9;
            c4j.A0f(0);
            for (int i10 = 0; i10 < iA0M; i10++) {
                iArr[i10] = c4j.A0M();
                iArr2[i10] = c4j.A0L();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c1441Cl.A00 - ((int) (j10 - c1441Cl.A01));
        }
        C1559Gz c1559Gz = (C1559Gz) AbstractC12384a.A0f(c1441Cl.A02);
        c5n.A02(iA0M, iArr, iArr2, c1559Gz.A03, c5n.A04, c1559Gz.A01, c1559Gz.A02, c1559Gz.A00);
        int i11 = (int) (j10 - c1441Cl.A01);
        c1441Cl.A01 += (long) i11;
        if (A07[0].charAt(1) == 'T') {
            A07[0] = "nTpP9ibfF3cbwjVbkTA4UIhNPpZui5fl";
            c1441Cl.A00 -= i11;
            return c2768mGA032;
        }
        String[] strArr = A07;
        strArr[3] = "b8i1";
        strArr[6] = "bRWrT";
        c1441Cl.A00 -= i11;
        return c2768mGA032;
    }

    public C1439Cj(EO eo) {
        this.A06 = eo;
        this.A04 = eo.A8A();
        this.A01 = new C2768mG(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
    }

    private int A00(int i7) {
        if (this.A03.A03 == null) {
            this.A03.A03(this.A06.A41(), new C2768mG(this.A03.A00, this.A04));
        }
        return Math.min(i7, (int) (this.A03.A00 - this.A00));
    }

    public static C2768mG A01(C2768mG c2768mG, long j) {
        while (j >= c2768mG.A00) {
            c2768mG = c2768mG.A02;
        }
        return c2768mG;
    }

    public static C2768mG A02(C2768mG c2768mG, long j, ByteBuffer byteBuffer, int i7) {
        C2768mG c2768mGA01 = A01(c2768mG, j);
        while (i7 > 0) {
            int remaining = (int) (c2768mGA01.A00 - j);
            int iMin = Math.min(i7, remaining);
            byte[] bArr = c2768mGA01.A03.A01;
            int remaining2 = c2768mGA01.A00(j);
            byteBuffer.put(bArr, remaining2, iMin);
            i7 -= iMin;
            j += (long) iMin;
            if (j == c2768mGA01.A00) {
                c2768mGA01 = c2768mGA01.A02;
            }
        }
        return c2768mGA01;
    }

    public static C2768mG A03(C2768mG c2768mG, long j, byte[] bArr, int i7) {
        C2768mG c2768mGA01 = A01(c2768mG, j);
        int i9 = i7;
        while (i9 > 0) {
            int iMin = Math.min(i9, (int) (c2768mGA01.A00 - j));
            byte[] bArr2 = c2768mGA01.A03.A01;
            int toCopy = c2768mGA01.A00(j);
            int remaining = i7 - i9;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i9 -= iMin;
            j += (long) iMin;
            if (j == c2768mGA01.A00) {
                c2768mGA01 = c2768mGA01.A02;
            }
        }
        return c2768mGA01;
    }

    public static C2768mG A05(C2768mG c2768mG, C2848nY c2848nY, C1441Cl c1441Cl, C4J c4j) {
        if (c2848nY.A0E()) {
            c2768mG = A04(c2768mG, c2848nY, c1441Cl, c4j);
        }
        if (c2848nY.A03()) {
            c4j.A0d(4);
            C2768mG c2768mGA03 = A03(c2768mG, c1441Cl.A01, c4j.A0l(), 4);
            int iA0L = c4j.A0L();
            c1441Cl.A01 += 4;
            c1441Cl.A00 -= 4;
            c2848nY.A0C(iA0L);
            C2768mG c2768mGA02 = A02(c2768mGA03, c1441Cl.A01, c2848nY.A02, iA0L);
            c1441Cl.A01 += (long) iA0L;
            c1441Cl.A00 -= iA0L;
            c2848nY.A0D(c1441Cl.A00);
            return A02(c2768mGA02, c1441Cl.A01, c2848nY.A03, c1441Cl.A00);
        }
        c2848nY.A0C(c1441Cl.A00);
        return A02(c2768mG, c1441Cl.A01, c2848nY.A02, c1441Cl.A00);
    }

    private void A06(int i7) {
        this.A00 += (long) i7;
        if (this.A00 == this.A03.A00) {
            this.A03 = this.A03.A02;
        }
    }

    private void A07(C2768mG c2768mG) {
        if (c2768mG.A03 == null) {
            return;
        }
        this.A06.AGu(c2768mG);
        c2768mG.A01();
    }

    public final int A08(AnonymousClass20 anonymousClass20, int i7, boolean z3) throws IOException {
        int i9 = anonymousClass20.read(this.A03.A03.A01, this.A03.A00(this.A00), A00(i7));
        if (i9 == -1) {
            if (z3) {
                return -1;
            }
            throw new EOFException();
        }
        A06(i9);
        return i9;
    }

    public final long A09() {
        return this.A00;
    }

    public final void A0A() {
        A07(this.A01);
        this.A01.A02(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
        this.A00 = 0L;
        this.A06.AJi();
    }

    public final void A0B() {
        this.A02 = this.A01;
    }

    public final void A0C(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A01.A00) {
            this.A06.AGt(this.A01.A03);
            this.A01 = this.A01.A01();
        }
        long j9 = this.A02.A01;
        long j10 = this.A01.A01;
        String[] strArr = A07;
        if (strArr[3].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[3] = "kTcq";
        strArr2[6] = "Dj6YZ";
        if (j9 < j10) {
            this.A02 = this.A01;
        }
    }

    public final void A0D(C4J c4j, int i7) {
        while (i7 > 0) {
            int iA00 = A00(i7);
            byte[] bArr = this.A03.A03.A01;
            int bytesAppended = this.A03.A00(this.A00);
            c4j.A0k(bArr, bytesAppended, iA00);
            i7 -= iA00;
            A06(iA00);
        }
    }

    public final void A0E(C2848nY c2848nY, C1441Cl c1441Cl) {
        A05(this.A02, c2848nY, c1441Cl, this.A05);
    }

    public final void A0F(C2848nY c2848nY, C1441Cl c1441Cl) {
        this.A02 = A05(this.A02, c2848nY, c1441Cl, this.A05);
    }
}
