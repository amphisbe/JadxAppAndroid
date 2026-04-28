package r1;

import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: r1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4334t implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0.u f36823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R0.w f36824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R0.E f36826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36828f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36831i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36832l;

    public C4334t(String str) {
        A0.u uVar = new A0.u(4);
        this.f36823a = uVar;
        uVar.f70c[0] = -1;
        this.f36824b = new R0.w();
        this.f36832l = -9223372036854775807L;
        this.f36825c = str;
    }

    @Override // r1.InterfaceC4322h
    public final void a(A0.u uVar) {
        A0.b.h(this.f36826d);
        while (uVar.a() > 0) {
            int i7 = this.f36828f;
            A0.u uVar2 = this.f36823a;
            if (i7 == 0) {
                byte[] bArr = uVar.f70c;
                int i9 = uVar.f68a;
                int i10 = uVar.f69b;
                while (true) {
                    if (i9 >= i10) {
                        uVar.y(i10);
                        break;
                    }
                    byte b8 = bArr[i9];
                    boolean z3 = (b8 & 255) == 255;
                    boolean z7 = this.f36831i && (b8 & 224) == 224;
                    this.f36831i = z3;
                    if (z7) {
                        uVar.y(i9 + 1);
                        this.f36831i = false;
                        uVar2.f70c[1] = bArr[i9];
                        this.f36829g = 2;
                        this.f36828f = 1;
                        break;
                    }
                    i9++;
                }
            } else if (i7 == 1) {
                int iMin = Math.min(uVar.a(), 4 - this.f36829g);
                uVar.c(uVar2.f70c, this.f36829g, iMin);
                int i11 = this.f36829g + iMin;
                this.f36829g = i11;
                if (i11 >= 4) {
                    uVar2.y(0);
                    int iD = uVar2.d();
                    R0.w wVar = this.f36824b;
                    if (wVar.a(iD)) {
                        this.k = wVar.f6902b;
                        if (!this.f36830h) {
                            long j = ((long) wVar.f6906f) * 1000000;
                            int i12 = wVar.f6903c;
                            this.j = j / ((long) i12);
                            C4654p c4654p = new C4654p();
                            c4654p.f39138a = this.f36827e;
                            c4654p.k = (String) wVar.f6907g;
                            c4654p.f39147l = 4096;
                            c4654p.f39159x = wVar.f6904d;
                            c4654p.f39160y = i12;
                            c4654p.f39140c = this.f36825c;
                            this.f36826d.a(new C4655q(c4654p));
                            this.f36830h = true;
                        }
                        uVar2.y(0);
                        this.f36826d.c(4, uVar2);
                        this.f36828f = 2;
                    } else {
                        this.f36829g = 0;
                        this.f36828f = 1;
                    }
                }
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(uVar.a(), this.k - this.f36829g);
                this.f36826d.c(iMin2, uVar);
                int i13 = this.f36829g + iMin2;
                this.f36829g = i13;
                int i14 = this.k;
                if (i13 >= i14) {
                    long j9 = this.f36832l;
                    if (j9 != -9223372036854775807L) {
                        this.f36826d.d(j9, 1, i14, 0, null);
                        this.f36832l += this.j;
                    }
                    this.f36829g = 0;
                    this.f36828f = 0;
                }
            }
        }
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36827e = c4313e.f36630e;
        c4313e.b();
        this.f36826d = pVar.track(c4313e.f36629d, 1);
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.f36832l = j;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36828f = 0;
        this.f36829g = 0;
        this.f36831i = false;
        this.f36832l = -9223372036854775807L;
    }
}
