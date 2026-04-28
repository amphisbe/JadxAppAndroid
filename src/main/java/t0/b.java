package T0;

import A0.A;
import A0.t;
import A0.u;
import A4.i;
import B8.d;
import L0.K;
import R0.AbstractC0619b;
import R0.B;
import R0.E;
import R0.k;
import R0.n;
import R0.o;
import R0.q;
import R0.r;
import R0.s;
import b1.C0835j;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import y0.F;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K f7417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E f7418f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f7420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f7421i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f7422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f7424n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f7413a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f7414b = new u(new byte[32768], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7415c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7416d = new q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7419g = 0;

    @Override // R0.n
    public final int b(o oVar, q qVar) throws H, EOFException, InterruptedIOException {
        F f5;
        s sVar;
        F f10;
        B rVar;
        d dVar;
        long j;
        boolean z3;
        long j9;
        boolean zB;
        boolean z7 = true;
        int i7 = this.f7419g;
        F f11 = null;
        if (i7 == 0) {
            ((k) oVar).f6871f = 0;
            k kVar = (k) oVar;
            long peekPosition = kVar.getPeekPosition();
            F fV = new i(23).v(kVar, !this.f7415c ? null : C0835j.f10471b);
            if (fV != null && fV.f38973a.length != 0) {
                f11 = fV;
            }
            kVar.skipFully((int) (kVar.getPeekPosition() - peekPosition));
            this.f7420h = f11;
            this.f7419g = 1;
            return 0;
        }
        byte[] bArr = this.f7413a;
        if (i7 == 1) {
            ((k) oVar).peekFully(bArr, 0, bArr.length, false);
            ((k) oVar).f6871f = 0;
            this.f7419g = 2;
            return 0;
        }
        int i9 = 24;
        int i10 = 3;
        if (i7 == 2) {
            byte[] bArr2 = new byte[4];
            ((k) oVar).readFully(bArr2, 0, 4, false);
            if ((((((long) bArr2[2]) & 255) << 8) | ((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | (((long) bArr2[3]) & 255)) != 1716281667) {
                throw H.a("Failed to read FLAC stream marker.", null);
            }
            this.f7419g = 3;
            return 0;
        }
        if (i7 == 3) {
            s sVar2 = this.f7421i;
            boolean z10 = false;
            while (!z10) {
                ((k) oVar).f6871f = 0;
                byte[] bArr3 = new byte[4];
                t tVar = new t(bArr3, 4);
                k kVar2 = (k) oVar;
                kVar2.peekFully(bArr3, 0, 4, false);
                boolean zG = tVar.g();
                int iH = tVar.h(i);
                int iH2 = tVar.h(i9) + 4;
                if (iH == 0) {
                    byte[] bArr4 = new byte[38];
                    kVar2.readFully(bArr4, 0, 38, false);
                    sVar2 = new s(bArr4, 4);
                } else {
                    if (sVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iH == i10) {
                        u uVar = new u(iH2);
                        kVar2.readFully(uVar.f70c, 0, iH2, false);
                        sVar = new s(sVar2.f6880a, sVar2.f6881b, sVar2.f6882c, sVar2.f6883d, sVar2.f6884e, sVar2.f6886g, sVar2.f6887h, sVar2.j, AbstractC0619b.s(uVar), sVar2.f6889l);
                    } else {
                        F fA = sVar2.f6889l;
                        if (iH == 4) {
                            u uVar2 = new u(iH2);
                            kVar2.readFully(uVar2.f70c, 0, iH2, false);
                            uVar2.z(4);
                            F fA2 = s.a(Arrays.asList((String[]) AbstractC0619b.t(uVar2, false, false).f6803b), Collections.emptyList());
                            if (fA == null) {
                                f10 = fA2;
                            } else {
                                if (fA2 != null) {
                                    fA = fA.a(fA2.f38973a);
                                }
                                f10 = fA;
                            }
                            sVar = new s(sVar2.f6880a, sVar2.f6881b, sVar2.f6882c, sVar2.f6883d, sVar2.f6884e, sVar2.f6886g, sVar2.f6887h, sVar2.j, sVar2.k, f10);
                        } else if (iH == 6) {
                            u uVar3 = new u(iH2);
                            kVar2.readFully(uVar3.f70c, 0, iH2, false);
                            uVar3.z(4);
                            int iD = uVar3.d();
                            String strM = uVar3.m(uVar3.d(), g6.d.f32330a);
                            String strM2 = uVar3.m(uVar3.d(), g6.d.f32332c);
                            int iD2 = uVar3.d();
                            int iD3 = uVar3.d();
                            int iD4 = uVar3.d();
                            int iD5 = uVar3.d();
                            int iD6 = uVar3.d();
                            byte[] bArr5 = new byte[iD6];
                            uVar3.c(bArr5, 0, iD6);
                            F fA3 = s.a(Collections.emptyList(), Collections.singletonList(new Z0.a(iD, strM, strM2, iD2, iD3, iD4, iD5, bArr5)));
                            if (fA == null) {
                                f5 = fA3;
                            } else {
                                if (fA3 != null) {
                                    fA = fA.a(fA3.f38973a);
                                }
                                f5 = fA;
                            }
                            sVar = new s(sVar2.f6880a, sVar2.f6881b, sVar2.f6882c, sVar2.f6883d, sVar2.f6884e, sVar2.f6886g, sVar2.f6887h, sVar2.j, sVar2.k, f5);
                        } else {
                            kVar2.skipFully(iH2);
                        }
                    }
                    sVar2 = sVar;
                }
                int i11 = A.f7a;
                this.f7421i = sVar2;
                z10 = zG;
                i9 = 24;
                i10 = 3;
                i = 7;
            }
            this.f7421i.getClass();
            this.j = Math.max(this.f7421i.f6882c, 6);
            E e2 = this.f7418f;
            int i12 = A.f7a;
            e2.a(this.f7421i.d(bArr, this.f7420h));
            this.f7419g = 4;
            return 0;
        }
        long jU = 0;
        if (i7 == 4) {
            ((k) oVar).f6871f = 0;
            byte[] bArr6 = new byte[2];
            k kVar3 = (k) oVar;
            kVar3.peekFully(bArr6, 0, 2, false);
            int i13 = (bArr6[1] & 255) | ((bArr6[0] & 255) << 8);
            if ((i13 >> 2) != 16382) {
                kVar3.f6871f = 0;
                throw H.a("First frame does not start with sync code.", null);
            }
            kVar3.f6871f = 0;
            this.k = i13;
            K k = this.f7417e;
            int i14 = A.f7a;
            long j10 = kVar3.f6869d;
            this.f7421i.getClass();
            s sVar3 = this.f7421i;
            if (sVar3.k != null) {
                rVar = new r(sVar3, j10);
            } else {
                long j11 = kVar3.f6868c;
                if (j11 == -1 || sVar3.j <= 0) {
                    rVar = new r(sVar3.c());
                } else {
                    int i15 = this.k;
                    F0.r rVar2 = new F0.r(sVar3, 10);
                    d dVar2 = new d(sVar3, i15);
                    long jC = sVar3.c();
                    int i16 = sVar3.f6882c;
                    int i17 = sVar3.f6883d;
                    if (i17 > 0) {
                        dVar = dVar2;
                        j = ((((long) i17) + ((long) i16)) / 2) + 1;
                    } else {
                        dVar = dVar2;
                        int i18 = sVar3.f6881b;
                        int i19 = sVar3.f6880a;
                        j = (((((i19 != i18 || i19 <= 0) ? 4096L : i19) * ((long) sVar3.f6886g)) * ((long) sVar3.f6887h)) / 8) + 64;
                    }
                    a aVar = new a(rVar2, dVar, jC, sVar3.j, j10, j11, j, Math.max(6, i16));
                    this.f7422l = aVar;
                    rVar = aVar.f7409a;
                }
            }
            k.h(rVar);
            this.f7419g = 5;
            return 0;
        }
        if (i7 != 5) {
            throw new IllegalStateException();
        }
        this.f7418f.getClass();
        this.f7421i.getClass();
        a aVar2 = this.f7422l;
        if (aVar2 != null && aVar2.f7411c != null) {
            return aVar2.b((k) oVar, qVar);
        }
        if (this.f7424n == -1) {
            s sVar4 = this.f7421i;
            ((k) oVar).f6871f = 0;
            k kVar4 = (k) oVar;
            kVar4.c(1, false);
            byte[] bArr7 = new byte[1];
            kVar4.peekFully(bArr7, 0, 1, false);
            boolean z11 = (bArr7[0] & 1) == 1;
            kVar4.c(2, false);
            i = z11 ? 7 : 6;
            u uVar4 = new u(i);
            byte[] bArr8 = uVar4.f70c;
            int i20 = 0;
            while (i20 < i) {
                int iE = kVar4.e(i20, i - i20, bArr8);
                if (iE == -1) {
                    break;
                }
                i20 += iE;
            }
            uVar4.x(i20);
            kVar4.f6871f = 0;
            try {
                jU = uVar4.u();
                if (!z11) {
                    jU *= (long) sVar4.f6881b;
                }
            } catch (NumberFormatException unused) {
                z7 = false;
            }
            if (!z7) {
                throw H.a(null, null);
            }
            this.f7424n = jU;
            return 0;
        }
        u uVar5 = this.f7414b;
        int i21 = uVar5.f69b;
        if (i21 < 32768) {
            int i22 = ((k) oVar).read(uVar5.f70c, i21, 32768 - i21);
            z3 = i22 == -1;
            if (!z3) {
                uVar5.x(i21 + i22);
            } else if (uVar5.a() == 0) {
                long j12 = this.f7424n * 1000000;
                s sVar5 = this.f7421i;
                int i23 = A.f7a;
                this.f7418f.d(j12 / ((long) sVar5.f6884e), 1, this.f7423m, 0, null);
                return -1;
            }
        } else {
            z3 = false;
        }
        int i24 = uVar5.f68a;
        int i25 = this.f7423m;
        int i26 = this.j;
        if (i25 < i26) {
            uVar5.z(Math.min(i26 - i25, uVar5.a()));
        }
        this.f7421i.getClass();
        int i27 = uVar5.f68a;
        while (true) {
            int i28 = uVar5.f69b - 16;
            q qVar2 = this.f7416d;
            if (i27 <= i28) {
                uVar5.y(i27);
                if (AbstractC0619b.b(uVar5, this.f7421i, this.k, qVar2)) {
                    uVar5.y(i27);
                    j9 = qVar2.f6876a;
                    break;
                }
                i27++;
            } else {
                if (z3) {
                    while (true) {
                        int i29 = uVar5.f69b;
                        if (i27 > i29 - this.j) {
                            uVar5.y(i29);
                            break;
                        }
                        uVar5.y(i27);
                        try {
                            zB = AbstractC0619b.b(uVar5, this.f7421i, this.k, qVar2);
                        } catch (IndexOutOfBoundsException unused2) {
                            zB = false;
                        }
                        if (uVar5.f68a > uVar5.f69b) {
                            zB = false;
                        }
                        if (zB) {
                            uVar5.y(i27);
                            j9 = qVar2.f6876a;
                            break;
                        }
                        i27++;
                    }
                } else {
                    uVar5.y(i27);
                }
                j9 = -1;
            }
        }
        int i30 = uVar5.f68a - i24;
        uVar5.y(i24);
        this.f7418f.c(i30, uVar5);
        int i31 = i30 + this.f7423m;
        this.f7423m = i31;
        if (j9 != -1) {
            long j13 = this.f7424n * 1000000;
            s sVar6 = this.f7421i;
            int i32 = A.f7a;
            this.f7418f.d(j13 / ((long) sVar6.f6884e), 1, i31, 0, null);
            this.f7423m = 0;
            this.f7424n = j9;
        }
        if (uVar5.a() >= 16) {
            return 0;
        }
        int iA = uVar5.a();
        byte[] bArr9 = uVar5.f70c;
        System.arraycopy(bArr9, uVar5.f68a, bArr9, 0, iA);
        uVar5.y(0);
        uVar5.x(iA);
        return 0;
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        k kVar = (k) oVar;
        F fV = new i(23).v(kVar, C0835j.f10471b);
        if (fV != null) {
            int length = fV.f38973a.length;
        }
        byte[] bArr = new byte[4];
        kVar.peekFully(bArr, 0, 4, false);
        return ((((long) bArr[3]) & 255) | ((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8))) == 1716281667;
    }

    @Override // R0.n
    public final void d(K k) {
        this.f7417e = k;
        this.f7418f = k.track(0, 1);
        k.endTracks();
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        if (j == 0) {
            this.f7419g = 0;
        } else {
            a aVar = this.f7422l;
            if (aVar != null) {
                aVar.d(j9);
            }
        }
        this.f7424n = j9 != 0 ? -1L : 0L;
        this.f7423m = 0;
        this.f7414b.v(0);
    }
}
