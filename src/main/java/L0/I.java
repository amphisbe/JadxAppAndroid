package L0;

import java.io.IOException;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class I implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K f5040b;

    public I(K k, int i7) {
        this.f5040b = k;
        this.f5039a = i7;
    }

    @Override // L0.T
    public final int f(qc.c cVar, E0.f fVar, int i7) {
        int i9;
        K k = this.f5040b;
        int i10 = this.f5039a;
        if (k.r()) {
            return -3;
        }
        k.l(i10);
        S s3 = k.f5070r[i10];
        boolean z3 = k.f5053J;
        s3.getClass();
        boolean z7 = (i7 & 2) != 0;
        P p7 = s3.f5110b;
        synchronized (s3) {
            try {
                fVar.f2060e = false;
                int i11 = s3.f5126t;
                if (i11 != s3.f5123q) {
                    C4655q c4655q = ((Q) s3.f5111c.h(s3.f5124r + i11)).f5104a;
                    if (!z7 && c4655q == s3.f5116h) {
                        int iH = s3.h(s3.f5126t);
                        if (s3.j(iH)) {
                            fVar.f827b = s3.f5120n[iH];
                            long j = s3.f5121o[iH];
                            fVar.f2061f = j;
                            if (j < s3.f5127u) {
                                fVar.a(Integer.MIN_VALUE);
                            }
                            p7.f5101a = s3.f5119m[iH];
                            p7.f5102b = s3.f5118l[iH];
                            p7.f5103c = s3.f5122p[iH];
                            i9 = -4;
                        } else {
                            fVar.f2060e = true;
                            i9 = -3;
                        }
                    }
                    s3.k(c4655q, cVar);
                    i9 = -5;
                } else {
                    if (!z3 && !s3.f5130x) {
                        C4655q c4655q2 = s3.f5106A;
                        if (c4655q2 == null || (!z7 && c4655q2 == s3.f5116h)) {
                            i9 = -3;
                        }
                        s3.k(c4655q2, cVar);
                        i9 = -5;
                    }
                    fVar.f827b = 4;
                    i9 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i9 == -4 && !fVar.f(4)) {
            boolean z10 = (i7 & 1) != 0;
            if ((i7 & 4) == 0) {
                if (z10) {
                    O o9 = s3.f5109a;
                    O.e(o9.f5098e, fVar, s3.f5110b, o9.f5096c);
                } else {
                    O o10 = s3.f5109a;
                    o10.f5098e = O.e(o10.f5098e, fVar, s3.f5110b, o10.f5096c);
                }
            }
            if (!z10) {
                s3.f5126t++;
            }
        }
        if (i9 == -3) {
            k.m(i10);
        }
        return i9;
    }

    @Override // L0.T
    public final boolean isReady() {
        K k = this.f5040b;
        return !k.r() && k.f5070r[this.f5039a].i(k.f5053J);
    }

    @Override // L0.T
    public final void maybeThrowError() throws IOException {
        K k = this.f5040b;
        S s3 = k.f5070r[this.f5039a];
        V6.c cVar = s3.f5117i;
        if (cVar != null && cVar.A() == 1) {
            I0.b bVarP = s3.f5117i.p();
            bVarP.getClass();
            throw bVarP;
        }
        int iX = k.f5058d.x(k.f5045A);
        O0.j jVar = k.j;
        IOException iOException = jVar.f6043c;
        if (iOException != null) {
            throw iOException;
        }
        O0.h hVar = jVar.f6042b;
        if (hVar != null) {
            if (iX == Integer.MIN_VALUE) {
                iX = hVar.f6030a;
            }
            IOException iOException2 = hVar.f6033d;
            if (iOException2 != null && hVar.f6034e > iX) {
                throw iOException2;
            }
        }
    }

    @Override // L0.T
    public final int skipData(long j) {
        int iG;
        K k = this.f5040b;
        int i7 = this.f5039a;
        boolean z3 = false;
        if (k.r()) {
            return 0;
        }
        k.l(i7);
        S s3 = k.f5070r[i7];
        boolean z7 = k.f5053J;
        synchronized (s3) {
            int iH = s3.h(s3.f5126t);
            int i9 = s3.f5126t;
            int i10 = s3.f5123q;
            if ((i9 != i10) && j >= s3.f5121o[iH]) {
                if (j <= s3.f5129w || !z7) {
                    iG = s3.g(iH, i10 - i9, j, true);
                    if (iG == -1) {
                    }
                } else {
                    iG = i10 - i9;
                }
            }
            iG = 0;
        }
        synchronized (s3) {
            if (iG >= 0) {
                try {
                    if (s3.f5126t + iG <= s3.f5123q) {
                        z3 = true;
                    }
                } finally {
                }
            }
            A0.b.e(z3);
            s3.f5126t += iG;
        }
        if (iG == 0) {
            k.m(i7);
        }
        return iG;
    }
}
