package b1;

import A0.A;
import A0.t;
import A0.u;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import y0.F;

/* JADX INFO: renamed from: b1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0835j extends fc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B4.b f10471b = new B4.b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0833h f10472a;

    public C0835j(InterfaceC0833h interfaceC0833h) {
        this.f10472a = interfaceC0833h;
    }

    public static C0826a G(u uVar, int i7, int i9) {
        int iX;
        String strH;
        int iO = uVar.o();
        String strU = U(iO);
        int i10 = i7 - 1;
        byte[] bArr = new byte[i10];
        uVar.c(bArr, 0, i10);
        if (i9 == 2) {
            String strValueOf = String.valueOf(M4.l.H(new String(bArr, 0, 3, "ISO-8859-1")));
            strH = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strH)) {
                strH = "image/jpeg";
            }
            iX = 2;
        } else {
            iX = X(bArr, 0);
            strH = M4.l.H(new String(bArr, 0, iX, "ISO-8859-1"));
            if (strH.indexOf(47) == -1) {
                strH = strH.length() != 0 ? "image/".concat(strH) : new String("image/");
            }
        }
        int i11 = bArr[iX + 1] & 255;
        int i12 = iX + 2;
        int iW = W(bArr, i12, iO);
        String str = new String(bArr, i12, iW - i12, strU);
        int iT = T(iO) + iW;
        return new C0826a(strH, str, i11, i10 <= iT ? A.f12f : Arrays.copyOfRange(bArr, iT, i10));
    }

    public static C0829d H(u uVar, int i7, int i9, boolean z3, int i10, InterfaceC0833h interfaceC0833h) {
        int i11 = uVar.f68a;
        int iX = X(uVar.f70c, i11);
        String str = new String(uVar.f70c, i11, iX - i11, "ISO-8859-1");
        uVar.y(iX + 1);
        int iD = uVar.d();
        int iD2 = uVar.d();
        long jP = uVar.p();
        long j = jP == 4294967295L ? -1L : jP;
        long jP2 = uVar.p();
        long j9 = jP2 == 4294967295L ? -1L : jP2;
        ArrayList arrayList = new ArrayList();
        int i12 = i11 + i7;
        while (uVar.f68a < i12) {
            k kVarK = K(i9, uVar, z3, i10, interfaceC0833h);
            if (kVarK != null) {
                arrayList.add(kVarK);
            }
        }
        return new C0829d(str, iD, iD2, j, j9, (k[]) arrayList.toArray(new k[0]));
    }

    public static C0830e I(u uVar, int i7, int i9, boolean z3, int i10, InterfaceC0833h interfaceC0833h) {
        int i11 = uVar.f68a;
        int iX = X(uVar.f70c, i11);
        String str = new String(uVar.f70c, i11, iX - i11, "ISO-8859-1");
        uVar.y(iX + 1);
        int iO = uVar.o();
        boolean z7 = (iO & 2) != 0;
        boolean z10 = (iO & 1) != 0;
        int iO2 = uVar.o();
        String[] strArr = new String[iO2];
        for (int i12 = 0; i12 < iO2; i12++) {
            int i13 = uVar.f68a;
            int iX2 = X(uVar.f70c, i13);
            strArr[i12] = new String(uVar.f70c, i13, iX2 - i13, "ISO-8859-1");
            uVar.y(iX2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = i11 + i7;
        while (uVar.f68a < i14) {
            k kVarK = K(i9, uVar, z3, i10, interfaceC0833h);
            if (kVarK != null) {
                arrayList.add(kVarK);
            }
        }
        return new C0830e(str, z7, z10, strArr, (k[]) arrayList.toArray(new k[0]));
    }

    public static C0831f J(int i7, u uVar) {
        if (i7 < 4) {
            return null;
        }
        int iO = uVar.o();
        String strU = U(iO);
        byte[] bArr = new byte[3];
        uVar.c(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i9 = i7 - 4;
        byte[] bArr2 = new byte[i9];
        uVar.c(bArr2, 0, i9);
        int iW = W(bArr2, 0, iO);
        String str2 = new String(bArr2, 0, iW, strU);
        int iT = T(iO) + iW;
        return new C0831f(str, str2, O(bArr2, iT, W(bArr2, iT, iO), strU));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d9 A[Catch: all -> 0x010d, UnsupportedEncodingException -> 0x0110, TryCatch #1 {UnsupportedEncodingException -> 0x0110, blocks: (B:90:0x0107, B:159:0x01eb, B:95:0x0116, B:102:0x012c, B:104:0x0134, B:112:0x014e, B:121:0x0166, B:132:0x0181, B:139:0x0193, B:145:0x01a2, B:150:0x01ba, B:156:0x01d4, B:157:0x01d9), top: B:174:0x00fd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static b1.k K(int r18, A0.u r19, boolean r20, int r21, b1.InterfaceC0833h r22) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.C0835j.K(int, A0.u, boolean, int, b1.h):b1.k");
    }

    public static C0832g L(int i7, u uVar) {
        int iO = uVar.o();
        String strU = U(iO);
        int i9 = i7 - 1;
        byte[] bArr = new byte[i9];
        uVar.c(bArr, 0, i9);
        int iX = X(bArr, 0);
        String str = new String(bArr, 0, iX, "ISO-8859-1");
        int i10 = iX + 1;
        int iW = W(bArr, i10, iO);
        String strO = O(bArr, i10, iW, strU);
        int iT = T(iO) + iW;
        int iW2 = W(bArr, iT, iO);
        String strO2 = O(bArr, iT, iW2, strU);
        int iT2 = T(iO) + iW2;
        return new C0832g(str, strO, strO2, i9 <= iT2 ? A.f12f : Arrays.copyOfRange(bArr, iT2, i9));
    }

    public static m M(int i7, u uVar) {
        int iT = uVar.t();
        int iQ = uVar.q();
        int iQ2 = uVar.q();
        int iO = uVar.o();
        int iO2 = uVar.o();
        t tVar = new t();
        tVar.m(uVar.f70c, uVar.f69b);
        tVar.n(uVar.f68a * 8);
        int i9 = ((i7 - 10) * 8) / (iO + iO2);
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int iH = tVar.h(iO);
            int iH2 = tVar.h(iO2);
            iArr[i10] = iH;
            iArr2[i10] = iH2;
        }
        return new m(iT, iQ, iQ2, iArr, iArr2);
    }

    public static n N(int i7, u uVar) {
        byte[] bArr = new byte[i7];
        uVar.c(bArr, 0, i7);
        int iX = X(bArr, 0);
        String str = new String(bArr, 0, iX, "ISO-8859-1");
        int i9 = iX + 1;
        return new n(str, i7 <= i9 ? A.f12f : Arrays.copyOfRange(bArr, i9, i7));
    }

    public static String O(byte[] bArr, int i7, int i9, String str) {
        return (i9 <= i7 || i9 > bArr.length) ? "" : new String(bArr, i7, i9 - i7, str);
    }

    public static o P(int i7, u uVar, String str) {
        if (i7 < 1) {
            return null;
        }
        int iO = uVar.o();
        String strU = U(iO);
        int i9 = i7 - 1;
        byte[] bArr = new byte[i9];
        uVar.c(bArr, 0, i9);
        return new o(str, null, new String(bArr, 0, W(bArr, 0, iO), strU));
    }

    public static o Q(int i7, u uVar) {
        if (i7 < 1) {
            return null;
        }
        int iO = uVar.o();
        String strU = U(iO);
        int i9 = i7 - 1;
        byte[] bArr = new byte[i9];
        uVar.c(bArr, 0, i9);
        int iW = W(bArr, 0, iO);
        String str = new String(bArr, 0, iW, strU);
        int iT = T(iO) + iW;
        return new o("TXXX", str, O(bArr, iT, W(bArr, iT, iO), strU));
    }

    public static p R(int i7, u uVar, String str) {
        byte[] bArr = new byte[i7];
        uVar.c(bArr, 0, i7);
        return new p(str, null, new String(bArr, 0, X(bArr, 0), "ISO-8859-1"));
    }

    public static p S(int i7, u uVar) {
        if (i7 < 1) {
            return null;
        }
        int iO = uVar.o();
        String strU = U(iO);
        int i9 = i7 - 1;
        byte[] bArr = new byte[i9];
        uVar.c(bArr, 0, i9);
        int iW = W(bArr, 0, iO);
        String str = new String(bArr, 0, iW, strU);
        int iT = T(iO) + iW;
        return new p("WXXX", str, O(bArr, iT, X(bArr, iT), "ISO-8859-1"));
    }

    public static int T(int i7) {
        return (i7 == 0 || i7 == 3) ? 1 : 2;
    }

    public static String U(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : C.UTF16_NAME;
    }

    public static String V(int i7, int i9, int i10, int i11, int i12) {
        return i7 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static int W(byte[] bArr, int i7, int i9) {
        int iX = X(bArr, i7);
        if (i9 == 0 || i9 == 3) {
            return iX;
        }
        while (iX < bArr.length - 1) {
            if ((iX - i7) % 2 == 0 && bArr[iX + 1] == 0) {
                return iX;
            }
            iX = X(bArr, iX + 1);
        }
        return bArr.length;
    }

    public static int X(byte[] bArr, int i7) {
        while (i7 < bArr.length) {
            if (bArr[i7] == 0) {
                return i7;
            }
            i7++;
        }
        return bArr.length;
    }

    public static int Y(int i7, u uVar) {
        byte[] bArr = uVar.f70c;
        int i9 = uVar.f68a;
        int i10 = i9;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= i9 + i7) {
                return i7;
            }
            if ((bArr[i10] & 255) == 255 && bArr[i11] == 0) {
                System.arraycopy(bArr, i10 + 2, bArr, i11, (i7 - (i10 - i9)) - 2);
                i7--;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Z(A0.u r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.f68a
        L6:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L23
            int r7 = r18.d()     // Catch: java.lang.Throwable -> L20
            long r8 = r18.p()     // Catch: java.lang.Throwable -> L20
            int r10 = r18.t()     // Catch: java.lang.Throwable -> L20
            goto L2d
        L20:
            r0 = move-exception
            goto Lb0
        L23:
            int r7 = r18.q()     // Catch: java.lang.Throwable -> L20
            int r8 = r18.q()     // Catch: java.lang.Throwable -> L20
            long r8 = (long) r8
            r10 = r6
        L2d:
            r11 = 0
            if (r7 != 0) goto L3b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3b
            if (r10 != 0) goto L3b
            r1.y(r2)
            return r4
        L3b:
            r7 = 4
            if (r0 != r7) goto L6c
            if (r21 != 0) goto L6c
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4c
            r1.y(r2)
            return r6
        L4c:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6c:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L74
            r3 = r4
            goto L75
        L74:
            r3 = r6
        L75:
            r7 = r10 & 1
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            r4 = r6
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L7a
            goto L8c
        L8a:
            r3 = r6
            r4 = r3
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L99
            r1.y(r2)
            return r6
        L99:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La6
            r1.y(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.z(r3)     // Catch: java.lang.Throwable -> L20
            goto L6
        Lac:
            r1.y(r2)
            return r4
        Lb0:
            r1.y(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.C0835j.Z(A0.u, int, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final y0.F F(int r13, byte[] r14) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.C0835j.F(int, byte[]):y0.F");
    }

    @Override // fc.a
    public final F k(W0.a aVar, ByteBuffer byteBuffer) {
        return F(byteBuffer.limit(), byteBuffer.array());
    }
}
