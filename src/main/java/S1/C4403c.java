package s1;

import A0.A;
import L0.K;
import R0.E;
import R0.k;
import y0.C4654p;
import y0.C4655q;
import y0.H;

/* JADX INFO: renamed from: s1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4403c implements InterfaceC4402b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f37210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f37211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4405e f37212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4655q f37213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f37215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f37217h;

    public C4403c(K k, E e2, C4405e c4405e, String str, int i7) throws H {
        this.f37210a = k;
        this.f37211b = e2;
        this.f37212c = c4405e;
        int i9 = c4405e.f37227e;
        int i10 = c4405e.f37224b;
        int i11 = (i9 * i10) / 8;
        int i12 = c4405e.f37226d;
        if (i12 != i11) {
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Expected block size: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(i12);
            throw H.a(sb2.toString(), null);
        }
        int i13 = c4405e.f37225c;
        int i14 = i13 * i11;
        int i15 = i14 * 8;
        int iMax = Math.max(i11, i14 / 10);
        this.f37214e = iMax;
        C4654p c4654p = new C4654p();
        c4654p.k = str;
        c4654p.f39143f = i15;
        c4654p.f39144g = i15;
        c4654p.f39147l = iMax;
        c4654p.f39159x = i10;
        c4654p.f39160y = i13;
        c4654p.f39161z = i7;
        this.f37213d = new C4655q(c4654p);
    }

    @Override // s1.InterfaceC4402b
    public final void a(int i7, long j) {
        this.f37210a.h(new C4406f(this.f37212c, 1, i7, j));
        this.f37211b.a(this.f37213d);
    }

    @Override // s1.InterfaceC4402b
    public final boolean b(k kVar, long j) {
        int i7;
        int i9;
        long j9 = j;
        while (j9 > 0 && (i7 = this.f37216g) < (i9 = this.f37214e)) {
            int iB = this.f37211b.b(kVar, (int) Math.min(i9 - i7, j9), true);
            if (iB == -1) {
                j9 = 0;
            } else {
                this.f37216g += iB;
                j9 -= (long) iB;
            }
        }
        C4405e c4405e = this.f37212c;
        int i10 = this.f37216g;
        int i11 = c4405e.f37226d;
        int i12 = i10 / i11;
        if (i12 > 0) {
            long jZ = this.f37215f + A.z(this.f37217h, 1000000L, c4405e.f37225c);
            int i13 = i12 * i11;
            int i14 = this.f37216g - i13;
            this.f37211b.d(jZ, 1, i13, i14, null);
            this.f37217h += (long) i12;
            this.f37216g = i14;
        }
        return j9 <= 0;
    }

    @Override // s1.InterfaceC4402b
    public final void c(long j) {
        this.f37215f = j;
        this.f37216g = 0;
        this.f37217h = 0L;
    }
}
