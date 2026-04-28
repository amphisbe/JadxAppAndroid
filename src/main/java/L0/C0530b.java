package L0;

import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: L0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0530b implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f5148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0531c f5150c;

    public C0530b(C0531c c0531c, T t10) {
        this.f5150c = c0531c;
        this.f5148a = t10;
    }

    @Override // L0.T
    public final int f(qc.c cVar, E0.f fVar, int i7) {
        C0531c c0531c = this.f5150c;
        if (c0531c.e()) {
            return -3;
        }
        if (this.f5149b) {
            fVar.f827b = 4;
            return -4;
        }
        int iF = this.f5148a.f(cVar, fVar, i7);
        if (iF != -5) {
            long j = c0531c.f5156f;
            if (j == Long.MIN_VALUE || ((iF != -4 || fVar.f2061f < j) && !(iF == -3 && c0531c.getBufferedPositionUs() == Long.MIN_VALUE && !fVar.f2060e))) {
                return iF;
            }
            fVar.o();
            fVar.f827b = 4;
            this.f5149b = true;
            return -4;
        }
        C4655q c4655q = (C4655q) cVar.f36530c;
        c4655q.getClass();
        int i9 = c4655q.f39165C;
        int i10 = c4655q.f39164B;
        if (i10 != 0 || i9 != 0) {
            if (c0531c.f5155e != 0) {
                i10 = 0;
            }
            if (c0531c.f5156f != Long.MIN_VALUE) {
                i9 = 0;
            }
            C4654p c4654pA = c4655q.a();
            c4654pA.f39134A = i10;
            c4654pA.f39135B = i9;
            cVar.f36530c = new C4655q(c4654pA);
        }
        return -5;
    }

    @Override // L0.T
    public final boolean isReady() {
        return !this.f5150c.e() && this.f5148a.isReady();
    }

    @Override // L0.T
    public final void maybeThrowError() {
        this.f5148a.maybeThrowError();
    }

    @Override // L0.T
    public final int skipData(long j) {
        if (this.f5150c.e()) {
            return -3;
        }
        return this.f5148a.skipData(j);
    }
}
