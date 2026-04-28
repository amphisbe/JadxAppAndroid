package V0;

import A0.u;
import H0.x;
import L0.K;
import L0.S;
import R0.k;
import R0.n;
import R0.o;
import R0.r;
import c1.C1025b;
import g1.l;
import y0.C4654p;
import y0.C4655q;
import y0.E;
import y0.F;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K f7901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7904e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1025b f7906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f7907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f7908i;
    public l j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f7900a = new u(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7905f = -1;

    public final void a() {
        e(new E[0]);
        K k = this.f7901b;
        k.getClass();
        k.endTracks();
        this.f7901b.h(new r(-9223372036854775807L));
        this.f7902c = 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015d  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r27, R0.q r28) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: V0.a.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        k kVar = (k) oVar;
        u uVar = this.f7900a;
        uVar.v(2);
        kVar.peekFully(uVar.f70c, 0, 2, false);
        if (uVar.t() != 65496) {
            return false;
        }
        uVar.v(2);
        kVar.peekFully(uVar.f70c, 0, 2, false);
        int iT = uVar.t();
        this.f7903d = iT;
        if (iT == 65504) {
            uVar.v(2);
            kVar.peekFully(uVar.f70c, 0, 2, false);
            kVar.c(uVar.t() - 2, false);
            uVar.v(2);
            kVar.peekFully(uVar.f70c, 0, 2, false);
            this.f7903d = uVar.t();
        }
        if (this.f7903d != 65505) {
            return false;
        }
        kVar.c(2, false);
        uVar.v(6);
        kVar.peekFully(uVar.f70c, 0, 6, false);
        return uVar.p() == 1165519206 && uVar.t() == 0;
    }

    @Override // R0.n
    public final void d(K k) {
        this.f7901b = k;
    }

    public final void e(E... eArr) {
        K k = this.f7901b;
        k.getClass();
        R0.E eTrack = k.track(1024, 4);
        C4654p c4654p = new C4654p();
        c4654p.j = "image/jpeg";
        c4654p.f39146i = new F(eArr);
        ((S) eTrack).a(new C4655q(c4654p));
    }

    @Override // R0.n
    public final void release() {
        l lVar = this.j;
        if (lVar != null) {
            lVar.getClass();
        }
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        if (j == 0) {
            this.f7902c = 0;
            this.j = null;
        } else if (this.f7902c == 5) {
            l lVar = this.j;
            lVar.getClass();
            lVar.seek(j, j9);
        }
    }
}
