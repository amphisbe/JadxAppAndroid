package h1;

import A0.s;
import A0.t;
import A0.u;
import R0.AbstractC0619b;
import R0.G;
import R0.w;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import y0.C4654p;
import y0.C4655q;
import y0.H;

/* JADX INFO: renamed from: h1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3586k extends AbstractC3585j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f32577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f32579p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w f32580q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public G f32581r;

    @Override // h1.AbstractC3585j
    public final void a(long j) {
        this.f32572g = j;
        this.f32579p = j != 0;
        w wVar = this.f32580q;
        this.f32578o = wVar != null ? wVar.f6905e : 0;
    }

    @Override // h1.AbstractC3585j
    public final long b(u uVar) {
        byte b8 = uVar.f70c[0];
        if ((b8 & 1) == 1) {
            return -1L;
        }
        s sVar = this.f32577n;
        A0.b.h(sVar);
        boolean z3 = ((A0.e[]) sVar.f62d)[(b8 >> 1) & (255 >>> (8 - sVar.f59a))].f27a;
        w wVar = (w) sVar.f60b;
        int i7 = !z3 ? wVar.f6905e : wVar.f6906f;
        long j = this.f32579p ? (this.f32578o + i7) / 4 : 0;
        byte[] bArr = uVar.f70c;
        int length = bArr.length;
        int i9 = uVar.f69b + 4;
        if (length < i9) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i9);
            uVar.w(bArrCopyOf, bArrCopyOf.length);
        } else {
            uVar.x(i9);
        }
        byte[] bArr2 = uVar.f70c;
        int i10 = uVar.f69b;
        bArr2[i10 - 4] = (byte) (j & 255);
        bArr2[i10 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i10 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i10 - 1] = (byte) ((j >>> 24) & 255);
        this.f32579p = true;
        this.f32578o = i7;
        return j;
    }

    /* JADX WARN: Type inference failed for: r1v58, types: [byte[], java.io.Serializable] */
    @Override // h1.AbstractC3585j
    public final boolean c(u uVar, long j, androidx.viewpager.widget.b bVar) throws H {
        s sVar;
        int i7;
        int iH;
        boolean z3;
        if (this.f32577n != null) {
            ((C4655q) bVar.f10326b).getClass();
            return false;
        }
        w wVar = this.f32580q;
        int i9 = 4;
        if (wVar == null) {
            AbstractC0619b.v(1, uVar, false);
            uVar.h();
            int iO = uVar.o();
            int iH2 = uVar.h();
            int iF = uVar.f();
            if (iF <= 0) {
                iF = -1;
            }
            int iF2 = uVar.f();
            int i10 = iF2 <= 0 ? -1 : iF2;
            uVar.f();
            int iO2 = uVar.o();
            int iPow = (int) Math.pow(2.0d, iO2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (iO2 & 240) >> 4);
            uVar.o();
            ?? CopyOf = Arrays.copyOf(uVar.f70c, uVar.f69b);
            w wVar2 = new w();
            wVar2.f6901a = iO;
            wVar2.f6902b = iH2;
            wVar2.f6903c = iF;
            wVar2.f6904d = i10;
            wVar2.f6905e = iPow;
            wVar2.f6906f = iPow2;
            wVar2.f6907g = CopyOf;
            this.f32580q = wVar2;
        } else if (this.f32581r == null) {
            this.f32581r = AbstractC0619b.t(uVar, true, true);
        } else {
            int i11 = uVar.f69b;
            byte[] bArr = new byte[i11];
            System.arraycopy(uVar.f70c, 0, bArr, 0, i11);
            int i12 = 5;
            AbstractC0619b.v(5, uVar, false);
            int iO3 = uVar.o() + 1;
            t tVar = new t(uVar.f70c);
            tVar.q(uVar.f68a * 8);
            int i13 = 0;
            while (i13 < iO3) {
                if (tVar.h(24) != 5653314) {
                    int i14 = (tVar.f66d * 8) + tVar.f67e;
                    StringBuilder sb2 = new StringBuilder(66);
                    sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                    sb2.append(i14);
                    throw H.a(sb2.toString(), null);
                }
                int iH3 = tVar.h(16);
                int iH4 = tVar.h(24);
                long[] jArr = new long[iH4];
                long jFloor = 0;
                if (tVar.g()) {
                    int iH5 = tVar.h(i12) + 1;
                    int i15 = 0;
                    while (i15 < iH4) {
                        int iH6 = tVar.h(AbstractC0619b.l(iH4 - i15));
                        for (int i16 = 0; i16 < iH6 && i15 < iH4; i16++) {
                            jArr[i15] = iH5;
                            i15++;
                        }
                        iH5++;
                        i9 = 4;
                    }
                } else {
                    boolean zG = tVar.g();
                    int i17 = 0;
                    while (i17 < iH4) {
                        if (!zG) {
                            z3 = zG;
                            jArr[i17] = tVar.h(i12) + 1;
                        } else if (tVar.g()) {
                            z3 = zG;
                            jArr[i17] = tVar.h(i12) + 1;
                        } else {
                            z3 = zG;
                            jArr[i17] = 0;
                        }
                        i17++;
                        zG = z3;
                    }
                }
                int i18 = i9;
                int iH7 = tVar.h(i18);
                if (iH7 > 2) {
                    StringBuilder sb3 = new StringBuilder(53);
                    sb3.append("lookup type greater than 2 not decodable: ");
                    sb3.append(iH7);
                    throw H.a(sb3.toString(), null);
                }
                if (iH7 == 1 || iH7 == 2) {
                    tVar.q(32);
                    tVar.q(32);
                    int iH8 = tVar.h(i18) + 1;
                    tVar.q(1);
                    if (iH7 != 1) {
                        jFloor = ((long) iH4) * ((long) iH3);
                    } else if (iH3 != 0) {
                        jFloor = (long) Math.floor(Math.pow(iH4, 1.0d / ((double) iH3)));
                    }
                    tVar.q((int) (((long) iH8) * jFloor));
                }
                i13++;
                i12 = 5;
                i9 = 4;
            }
            int i19 = 6;
            int iH9 = tVar.h(6) + 1;
            for (int i20 = 0; i20 < iH9; i20++) {
                if (tVar.h(16) != 0) {
                    throw H.a("placeholder of time domain transforms not zeroed out", null);
                }
            }
            int i21 = 1;
            int iH10 = tVar.h(6) + 1;
            int i22 = 0;
            while (true) {
                int i23 = 3;
                if (i22 < iH10) {
                    int iH11 = tVar.h(16);
                    if (iH11 == 0) {
                        int i24 = 8;
                        tVar.q(8);
                        tVar.q(16);
                        tVar.q(16);
                        tVar.q(6);
                        tVar.q(8);
                        int iH12 = tVar.h(4) + 1;
                        int i25 = 0;
                        while (i25 < iH12) {
                            tVar.q(i24);
                            i25++;
                            i24 = 8;
                        }
                    } else {
                        if (iH11 != i21) {
                            StringBuilder sb4 = new StringBuilder(52);
                            sb4.append("floor type greater than 1 not decodable: ");
                            sb4.append(iH11);
                            throw H.a(sb4.toString(), null);
                        }
                        int iH13 = tVar.h(5);
                        int[] iArr = new int[iH13];
                        int i26 = -1;
                        for (int i27 = 0; i27 < iH13; i27++) {
                            int iH14 = tVar.h(4);
                            iArr[i27] = iH14;
                            if (iH14 > i26) {
                                i26 = iH14;
                            }
                        }
                        int i28 = i26 + 1;
                        int[] iArr2 = new int[i28];
                        int i29 = 0;
                        while (i29 < i28) {
                            iArr2[i29] = tVar.h(i23) + 1;
                            int iH15 = tVar.h(2);
                            int i30 = 8;
                            if (iH15 > 0) {
                                tVar.q(8);
                            }
                            int i31 = 0;
                            for (int i32 = 1; i31 < (i32 << iH15); i32 = 1) {
                                tVar.q(i30);
                                i31++;
                                i30 = 8;
                            }
                            i29++;
                            i23 = 3;
                        }
                        tVar.q(2);
                        int iH16 = tVar.h(4);
                        int i33 = 0;
                        int i34 = 0;
                        for (int i35 = 0; i35 < iH13; i35++) {
                            i33 += iArr2[iArr[i35]];
                            while (i34 < i33) {
                                tVar.q(iH16);
                                i34++;
                            }
                        }
                    }
                    i22++;
                    i19 = 6;
                    i21 = 1;
                } else {
                    int i36 = 1;
                    int iH17 = tVar.h(i19) + 1;
                    int i37 = 0;
                    while (i37 < iH17) {
                        if (tVar.h(16) > 2) {
                            throw H.a("residueType greater than 2 is not decodable", null);
                        }
                        tVar.q(24);
                        tVar.q(24);
                        tVar.q(24);
                        int iH18 = tVar.h(i19) + i36;
                        int i38 = 8;
                        tVar.q(8);
                        int[] iArr3 = new int[iH18];
                        for (int i39 = 0; i39 < iH18; i39++) {
                            iArr3[i39] = ((tVar.g() ? tVar.h(5) : 0) * 8) + tVar.h(3);
                        }
                        int i40 = 0;
                        while (i40 < iH18) {
                            int i41 = 0;
                            while (i41 < i38) {
                                if ((iArr3[i40] & (1 << i41)) != 0) {
                                    tVar.q(i38);
                                }
                                i41++;
                                i38 = 8;
                            }
                            i40++;
                            i38 = 8;
                        }
                        i37++;
                        i19 = 6;
                        i36 = 1;
                    }
                    int iH19 = tVar.h(i19) + 1;
                    for (int i42 = 0; i42 < iH19; i42++) {
                        int iH20 = tVar.h(16);
                        if (iH20 != 0) {
                            StringBuilder sb5 = new StringBuilder(52);
                            sb5.append("mapping type other than 0 not supported: ");
                            sb5.append(iH20);
                            Log.e("VorbisUtil", sb5.toString());
                        } else {
                            if (tVar.g()) {
                                i7 = 1;
                                iH = tVar.h(4) + 1;
                            } else {
                                i7 = 1;
                                iH = 1;
                            }
                            boolean zG2 = tVar.g();
                            int i43 = wVar.f6901a;
                            if (zG2) {
                                int iH21 = tVar.h(8) + i7;
                                for (int i44 = 0; i44 < iH21; i44++) {
                                    int i45 = i43 - 1;
                                    tVar.q(AbstractC0619b.l(i45));
                                    tVar.q(AbstractC0619b.l(i45));
                                }
                            }
                            if (tVar.h(2) != 0) {
                                throw H.a("to reserved bits must be zero after mapping coupling steps", null);
                            }
                            if (iH > 1) {
                                for (int i46 = 0; i46 < i43; i46++) {
                                    tVar.q(4);
                                }
                            }
                            for (int i47 = 0; i47 < iH; i47++) {
                                tVar.q(8);
                                tVar.q(8);
                                tVar.q(8);
                            }
                        }
                    }
                    int iH22 = tVar.h(6);
                    int i48 = iH22 + 1;
                    A0.e[] eVarArr = new A0.e[i48];
                    for (int i49 = 0; i49 < i48; i49++) {
                        boolean zG3 = tVar.g();
                        tVar.h(16);
                        tVar.h(16);
                        tVar.h(8);
                        eVarArr[i49] = new A0.e(zG3);
                    }
                    if (!tVar.g()) {
                        throw H.a("framing bit after modes not set as expected", null);
                    }
                    sVar = new s(AbstractC0619b.l(iH22), wVar, bArr, eVarArr);
                }
            }
        }
        sVar = null;
        this.f32577n = sVar;
        if (sVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        w wVar3 = (w) sVar.f60b;
        arrayList.add((byte[]) wVar3.f6907g);
        arrayList.add((byte[]) sVar.f61c);
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.AUDIO_VORBIS;
        c4654p.f39143f = wVar3.f6904d;
        c4654p.f39144g = wVar3.f6903c;
        c4654p.f39159x = wVar3.f6901a;
        c4654p.f39160y = wVar3.f6902b;
        c4654p.f39148m = arrayList;
        bVar.f10326b = new C4655q(c4654p);
        return true;
    }

    @Override // h1.AbstractC3585j
    public final void d(boolean z3) {
        super.d(z3);
        if (z3) {
            this.f32577n = null;
            this.f32580q = null;
            this.f32581r = null;
        }
        this.f32578o = 0;
        this.f32579p = false;
    }
}
