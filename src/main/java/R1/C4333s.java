package r1;

import R0.AbstractC0619b;
import R0.C0618a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import y0.C4654p;
import y0.C4655q;
import y0.H;

/* JADX INFO: renamed from: r1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4333s implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.u f36805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.t f36806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R0.E f36807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4655q f36809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36812i;
    public int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f36815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f36816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f36818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f36819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f36820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f36821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f36822u;

    public C4333s(String str) {
        this.f36804a = str;
        A0.u uVar = new A0.u(1024);
        this.f36805b = uVar;
        byte[] bArr = uVar.f70c;
        this.f36806c = new A0.t(bArr, bArr.length);
        this.k = -9223372036854775807L;
    }

    @Override // r1.InterfaceC4322h
    public final void a(A0.u uVar) throws H {
        int iH;
        boolean zG;
        A0.b.h(this.f36807d);
        while (uVar.a() > 0) {
            int i7 = this.f36810g;
            if (i7 != 0) {
                if (i7 != 1) {
                    A0.u uVar2 = this.f36805b;
                    A0.t tVar = this.f36806c;
                    if (i7 == 2) {
                        int iO = ((this.j & (-225)) << 8) | uVar.o();
                        this.f36812i = iO;
                        if (iO > uVar2.f70c.length) {
                            uVar2.v(iO);
                            byte[] bArr = uVar2.f70c;
                            tVar.m(bArr, bArr.length);
                        }
                        this.f36811h = 0;
                        this.f36810g = 3;
                    } else {
                        if (i7 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(uVar.a(), this.f36812i - this.f36811h);
                        uVar.c(tVar.f64b, this.f36811h, iMin);
                        int i9 = this.f36811h + iMin;
                        this.f36811h = i9;
                        if (i9 == this.f36812i) {
                            tVar.n(0);
                            if (tVar.g()) {
                                if (this.f36813l) {
                                }
                                this.f36810g = 0;
                            } else {
                                this.f36813l = true;
                                int iH2 = tVar.h(1);
                                int iH3 = iH2 == 1 ? tVar.h(1) : 0;
                                this.f36814m = iH3;
                                if (iH3 != 0) {
                                    throw H.a(null, null);
                                }
                                if (iH2 == 1) {
                                    tVar.h((tVar.h(2) + 1) * 8);
                                }
                                if (!tVar.g()) {
                                    throw H.a(null, null);
                                }
                                this.f36815n = tVar.h(6);
                                int iH4 = tVar.h(4);
                                int iH5 = tVar.h(3);
                                if (iH4 != 0 || iH5 != 0) {
                                    throw H.a(null, null);
                                }
                                if (iH2 == 0) {
                                    int i10 = (tVar.f65c * 8) + tVar.f66d;
                                    int iB = tVar.b();
                                    C0618a c0618aN = AbstractC0619b.n(tVar, true);
                                    this.f36822u = (String) c0618aN.f6807d;
                                    this.f36819r = c0618aN.f6805b;
                                    this.f36821t = c0618aN.f6806c;
                                    int iB2 = iB - tVar.b();
                                    tVar.n(i10);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    tVar.i(iB2, bArr2);
                                    C4654p c4654p = new C4654p();
                                    c4654p.f39138a = this.f36808e;
                                    c4654p.k = MimeTypes.AUDIO_AAC;
                                    c4654p.f39145h = this.f36822u;
                                    c4654p.f39159x = this.f36821t;
                                    c4654p.f39160y = this.f36819r;
                                    c4654p.f39148m = Collections.singletonList(bArr2);
                                    c4654p.f39140c = this.f36804a;
                                    C4655q c4655q = new C4655q(c4654p);
                                    if (!c4655q.equals(this.f36809f)) {
                                        this.f36809f = c4655q;
                                        this.f36820s = 1024000000 / ((long) c4655q.f39192z);
                                        this.f36807d.a(c4655q);
                                    }
                                } else {
                                    int iB3 = tVar.b();
                                    C0618a c0618aN2 = AbstractC0619b.n(tVar, true);
                                    this.f36822u = (String) c0618aN2.f6807d;
                                    this.f36819r = c0618aN2.f6805b;
                                    this.f36821t = c0618aN2.f6806c;
                                    tVar.q(tVar.h((tVar.h(2) + 1) * 8) - (iB3 - tVar.b()));
                                }
                                int iH6 = tVar.h(3);
                                this.f36816o = iH6;
                                if (iH6 == 0) {
                                    tVar.q(8);
                                } else if (iH6 == 1) {
                                    tVar.q(9);
                                } else if (iH6 == 3 || iH6 == 4 || iH6 == 5) {
                                    tVar.q(6);
                                } else {
                                    if (iH6 != 6 && iH6 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    tVar.q(1);
                                }
                                boolean zG2 = tVar.g();
                                this.f36817p = zG2;
                                this.f36818q = 0L;
                                if (zG2) {
                                    if (iH2 == 1) {
                                        this.f36818q = tVar.h((tVar.h(2) + 1) * 8);
                                    } else {
                                        do {
                                            zG = tVar.g();
                                            this.f36818q = (this.f36818q << 8) + ((long) tVar.h(8));
                                        } while (zG);
                                    }
                                }
                                if (tVar.g()) {
                                    tVar.q(8);
                                }
                            }
                            if (this.f36814m != 0) {
                                throw H.a(null, null);
                            }
                            if (this.f36815n != 0) {
                                throw H.a(null, null);
                            }
                            if (this.f36816o != 0) {
                                throw H.a(null, null);
                            }
                            int i11 = 0;
                            do {
                                iH = tVar.h(8);
                                i11 += iH;
                            } while (iH == 255);
                            int i12 = (tVar.f65c * 8) + tVar.f66d;
                            if ((i12 & 7) == 0) {
                                uVar2.y(i12 >> 3);
                            } else {
                                tVar.i(i11 * 8, uVar2.f70c);
                                uVar2.y(0);
                            }
                            this.f36807d.c(i11, uVar2);
                            long j = this.k;
                            if (j != -9223372036854775807L) {
                                this.f36807d.d(j, 1, i11, 0, null);
                                this.k += this.f36820s;
                            }
                            if (this.f36817p) {
                                tVar.q((int) this.f36818q);
                            }
                            this.f36810g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iO2 = uVar.o();
                    if ((iO2 & 224) == 224) {
                        this.j = iO2;
                        this.f36810g = 2;
                    } else if (iO2 != 86) {
                        this.f36810g = 0;
                    }
                }
            } else if (uVar.o() == 86) {
                this.f36810g = 1;
            }
        }
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36807d = pVar.track(c4313e.f36629d, 1);
        c4313e.b();
        this.f36808e = c4313e.f36630e;
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36810g = 0;
        this.k = -9223372036854775807L;
        this.f36813l = false;
    }
}
