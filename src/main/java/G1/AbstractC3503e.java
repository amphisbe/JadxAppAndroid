package g1;

import A0.A;
import A0.u;
import C1.w;
import R0.AbstractC0619b;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import y0.G;
import y0.H;

/* JADX INFO: renamed from: g1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3503e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f32041a;

    static {
        int i7 = A.f7a;
        f32041a = "OpusHead".getBytes(g6.d.f32332c);
    }

    public static Pair a(int i7, u uVar) {
        uVar.y(i7 + 12);
        uVar.z(1);
        b(uVar);
        uVar.z(2);
        int iO = uVar.o();
        if ((iO & 128) != 0) {
            uVar.z(2);
        }
        if ((iO & 64) != 0) {
            uVar.z(uVar.t());
        }
        if ((iO & 32) != 0) {
            uVar.z(2);
        }
        uVar.z(1);
        b(uVar);
        String strB = G.b(uVar.o());
        if (MimeTypes.AUDIO_MPEG.equals(strB) || MimeTypes.AUDIO_DTS.equals(strB) || MimeTypes.AUDIO_DTS_HD.equals(strB)) {
            return Pair.create(strB, null);
        }
        uVar.z(12);
        uVar.z(1);
        int iB = b(uVar);
        byte[] bArr = new byte[iB];
        uVar.c(bArr, 0, iB);
        return Pair.create(strB, bArr);
    }

    public static int b(u uVar) {
        int iO = uVar.o();
        int i7 = iO & 127;
        while ((iO & 128) == 128) {
            iO = uVar.o();
            i7 = (i7 << 7) | (iO & 127);
        }
        return i7;
    }

    public static Pair c(u uVar, int i7, int i9) throws H {
        Integer num;
        p pVar;
        Pair pairCreate;
        int i10;
        int i11;
        byte[] bArr;
        int i12 = uVar.f68a;
        while (i12 - i7 < i9) {
            uVar.y(i12);
            int iD = uVar.d();
            AbstractC0619b.c("childAtomSize must be positive", iD > 0);
            if (uVar.d() == 1936289382) {
                int i13 = i12 + 8;
                int i14 = 0;
                int i15 = -1;
                String strM = null;
                Integer numValueOf = null;
                while (i13 - i12 < iD) {
                    uVar.y(i13);
                    int iD2 = uVar.d();
                    int iD3 = uVar.d();
                    if (iD3 == 1718775137) {
                        numValueOf = Integer.valueOf(uVar.d());
                    } else if (iD3 == 1935894637) {
                        uVar.z(4);
                        strM = uVar.m(4, g6.d.f32332c);
                    } else if (iD3 == 1935894633) {
                        i15 = i13;
                        i14 = iD2;
                    }
                    i13 += iD2;
                }
                if (C.CENC_TYPE_cenc.equals(strM) || C.CENC_TYPE_cbc1.equals(strM) || C.CENC_TYPE_cens.equals(strM) || C.CENC_TYPE_cbcs.equals(strM)) {
                    AbstractC0619b.c("frma atom is mandatory", numValueOf != null);
                    AbstractC0619b.c("schi atom is mandatory", i15 != -1);
                    int i16 = i15 + 8;
                    while (true) {
                        if (i16 - i15 >= i14) {
                            num = numValueOf;
                            pVar = null;
                            break;
                        }
                        uVar.y(i16);
                        int iD4 = uVar.d();
                        if (uVar.d() == 1952804451) {
                            int iN = w.n(uVar.d());
                            uVar.z(1);
                            if (iN == 0) {
                                uVar.z(1);
                                i10 = 0;
                                i11 = 0;
                            } else {
                                int iO = uVar.o();
                                int i17 = (iO & 240) >> 4;
                                i10 = iO & 15;
                                i11 = i17;
                            }
                            boolean z3 = uVar.o() == 1;
                            int iO2 = uVar.o();
                            byte[] bArr2 = new byte[16];
                            uVar.c(bArr2, 0, 16);
                            if (z3 && iO2 == 0) {
                                int iO3 = uVar.o();
                                byte[] bArr3 = new byte[iO3];
                                uVar.c(bArr3, 0, iO3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            pVar = new p(z3, strM, iO2, bArr2, i11, i10, bArr);
                        } else {
                            i16 += iD4;
                        }
                    }
                    AbstractC0619b.c("tenc atom is mandatory", pVar != null);
                    int i18 = A.f7a;
                    pairCreate = Pair.create(num, pVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i12 += iD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static g1.r d(g1.o r40, g1.C3499a r41, R0.t r42) throws y0.H {
        /*
            Method dump skipped, instruction units count: 1414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.AbstractC3503e.d(g1.o, g1.a, R0.t):g1.r");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00da, code lost:
    
        r13 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05b1 A[PHI: r1 r7 r8 r10 r39 r41 r47 r57
  0x05b1: PHI (r1v29 java.lang.String) = (r1v18 java.lang.String), (r1v24 java.lang.String), (r1v18 java.lang.String), (r1v18 java.lang.String) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r7v56 int) = (r7v44 int), (r7v44 int), (r7v54 int), (r7v44 int) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r8v108 java.lang.String) = (r8v78 java.lang.String), (r8v78 java.lang.String), (r8v93 java.lang.String), (r8v109 java.lang.String) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r10v48 int) = (r10v35 int), (r10v35 int), (r10v46 int), (r10v35 int) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r39v7 java.util.List) = (r39v1 java.util.List), (r39v1 java.util.List), (r39v1 java.util.List), (r39v8 java.util.List) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r41v6 java.lang.String) = (r41v2 java.lang.String), (r41v2 java.lang.String), (r41v2 java.lang.String), (r41v7 java.lang.String) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r47v25 java.lang.String) = (r47v10 java.lang.String), (r47v10 java.lang.String), (r47v11 java.lang.String), (r47v26 java.lang.String) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]
  0x05b1: PHI (r57v12 y0.q) = (r57v4 y0.q), (r57v4 y0.q), (r57v4 y0.q), (r57v13 y0.q) binds: [B:412:0x0813, B:414:0x0821, B:375:0x06e9, B:331:0x05b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0bc9  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0c59  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList e(g1.C3499a r60, R0.t r61, long r62, y0.C4650l r64, boolean r65, boolean r66, g6.e r67) throws y0.H {
        /*
            Method dump skipped, instruction units count: 3261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.AbstractC3503e.e(g1.a, R0.t, long, y0.l, boolean, boolean, g6.e):java.util.ArrayList");
    }
}
