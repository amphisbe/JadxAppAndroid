package r1;

import android.util.Log;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: r1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4336v implements InterfaceC4314F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4322h f36838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.t f36839b = new A0.t(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36840c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A0.y f36842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36846i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36847l;

    public C4336v(InterfaceC4322h interfaceC4322h) {
        this.f36838a = interfaceC4322h;
    }

    @Override // r1.InterfaceC4314F
    public final void a(int i7, A0.u uVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        A0.b.h(this.f36842e);
        int i13 = i7 & 1;
        InterfaceC4322h interfaceC4322h = this.f36838a;
        int i14 = -1;
        int i15 = 3;
        int i16 = 2;
        if (i13 != 0) {
            int i17 = this.f36840c;
            if (i17 != 0 && i17 != 1) {
                if (i17 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i17 != 3) {
                        throw new IllegalStateException();
                    }
                    int i18 = this.j;
                    if (i18 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i18);
                        sb2.append(" more bytes");
                        Log.w("PesReader", sb2.toString());
                    }
                    interfaceC4322h.packetFinished();
                }
            }
            this.f36840c = 1;
            this.f36841d = 0;
        }
        int i19 = i7;
        while (uVar.a() > 0) {
            int i20 = this.f36840c;
            if (i20 != 0) {
                A0.t tVar = this.f36839b;
                if (i20 == 1) {
                    i11 = i15;
                    if (c(uVar, tVar.f64b, 9)) {
                        tVar.n(0);
                        int iH = tVar.h(24);
                        if (iH != 1) {
                            AbstractC4549a.m(41, iH, "Unexpected start code prefix: ", "PesReader");
                            this.j = -1;
                            i12 = 0;
                            i10 = -1;
                            i9 = 2;
                        } else {
                            tVar.q(8);
                            int iH2 = tVar.h(16);
                            tVar.q(5);
                            this.k = tVar.g();
                            i9 = 2;
                            tVar.q(2);
                            this.f36843f = tVar.g();
                            this.f36844g = tVar.g();
                            tVar.q(6);
                            int iH3 = tVar.h(8);
                            this.f36846i = iH3;
                            if (iH2 == 0) {
                                this.j = -1;
                                i10 = -1;
                            } else {
                                int i21 = (iH2 - 3) - iH3;
                                this.j = i21;
                                if (i21 < 0) {
                                    AbstractC4549a.m(47, i21, "Found negative packet payload size: ", "PesReader");
                                    i10 = -1;
                                    this.j = -1;
                                } else {
                                    i10 = -1;
                                }
                            }
                            i12 = 2;
                        }
                        this.f36840c = i12;
                        this.f36841d = 0;
                    } else {
                        i10 = -1;
                        i9 = 2;
                    }
                } else if (i20 == i16) {
                    if (c(uVar, tVar.f64b, Math.min(10, this.f36846i)) && c(uVar, null, this.f36846i)) {
                        tVar.n(0);
                        this.f36847l = -9223372036854775807L;
                        if (this.f36843f) {
                            tVar.q(4);
                            long jH = ((long) tVar.h(i15)) << 30;
                            tVar.q(1);
                            long jH2 = ((long) (tVar.h(15) << 15)) | jH;
                            tVar.q(1);
                            long jH3 = jH2 | ((long) tVar.h(15));
                            tVar.q(1);
                            if (!this.f36845h && this.f36844g) {
                                tVar.q(4);
                                long jH4 = ((long) tVar.h(3)) << 30;
                                tVar.q(1);
                                long jH5 = jH4 | ((long) (tVar.h(15) << 15));
                                tVar.q(1);
                                long jH6 = jH5 | ((long) tVar.h(15));
                                tVar.q(1);
                                this.f36842e.b(jH6);
                                this.f36845h = true;
                            }
                            this.f36847l = this.f36842e.b(jH3);
                        }
                        i19 |= this.k ? 4 : 0;
                        interfaceC4322h.c(i19, this.f36847l);
                        this.f36840c = 3;
                        this.f36841d = 0;
                        i15 = 3;
                        i14 = -1;
                        i16 = 2;
                    } else {
                        i11 = i15;
                        i9 = i16;
                        i10 = -1;
                    }
                } else {
                    if (i20 != i15) {
                        throw new IllegalStateException();
                    }
                    int iA = uVar.a();
                    int i22 = this.j;
                    int i23 = i22 == i14 ? 0 : iA - i22;
                    if (i23 > 0) {
                        iA -= i23;
                        uVar.x(uVar.f68a + iA);
                    }
                    interfaceC4322h.a(uVar);
                    int i24 = this.j;
                    if (i24 != i14) {
                        int i25 = i24 - iA;
                        this.j = i25;
                        if (i25 == 0) {
                            interfaceC4322h.packetFinished();
                            this.f36840c = 1;
                            this.f36841d = 0;
                        }
                    }
                    i9 = i16;
                    int i26 = i15;
                    i10 = i14;
                    i11 = i26;
                }
            } else {
                i9 = i16;
                int i27 = i15;
                i10 = i14;
                i11 = i27;
                uVar.z(uVar.a());
            }
            i16 = i9;
            int i28 = i10;
            i15 = i11;
            i14 = i28;
        }
    }

    @Override // r1.InterfaceC4314F
    public final void b(A0.y yVar, R0.p pVar, C4313E c4313e) {
        this.f36842e = yVar;
        this.f36838a.b(pVar, c4313e);
    }

    public final boolean c(A0.u uVar, byte[] bArr, int i7) {
        int iMin = Math.min(uVar.a(), i7 - this.f36841d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            uVar.z(iMin);
        } else {
            uVar.c(bArr, this.f36841d, iMin);
        }
        int i9 = this.f36841d + iMin;
        this.f36841d = i9;
        return i9 == i7;
    }

    @Override // r1.InterfaceC4314F
    public final void seek() {
        this.f36840c = 0;
        this.f36841d = 0;
        this.f36845h = false;
        this.f36838a.seek();
    }
}
