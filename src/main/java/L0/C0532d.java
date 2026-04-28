package L0;

import y0.AbstractC4645g;
import y0.C4640b;

/* JADX INFO: renamed from: L0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0532d extends AbstractC0540l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5160f;

    public C0532d(y0.X x3, long j, long j9) throws C0533e {
        super(x3);
        boolean z3 = false;
        if (x3.h() != 1) {
            throw new C0533e(0);
        }
        y0.W wM = x3.m(0, new y0.W(), 0L);
        long jMax = Math.max(0L, j);
        if (!wM.k && jMax != 0 && !wM.f39017g) {
            throw new C0533e(1);
        }
        long jMax2 = j9 == Long.MIN_VALUE ? wM.f39021m : Math.max(0L, j9);
        long j10 = wM.f39021m;
        if (j10 != -9223372036854775807L) {
            jMax2 = jMax2 > j10 ? j10 : jMax2;
            if (jMax > jMax2) {
                throw new C0533e(2);
            }
        }
        this.f5157c = jMax;
        this.f5158d = jMax2;
        this.f5159e = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
        if (wM.f39018h && (jMax2 == -9223372036854775807L || (j10 != -9223372036854775807L && jMax2 == j10))) {
            z3 = true;
        }
        this.f5160f = z3;
    }

    @Override // L0.AbstractC0540l, y0.X
    public final y0.V f(int i7, y0.V v10, boolean z3) {
        this.f5189b.f(0, v10, z3);
        long j = v10.f39005e - this.f5157c;
        long j9 = this.f5159e;
        v10.e(v10.f39001a, v10.f39002b, 0, j9 == -9223372036854775807L ? -9223372036854775807L : j9 - j, j, C4640b.f39044f, false);
        return v10;
    }

    @Override // L0.AbstractC0540l, y0.X
    public final y0.W m(int i7, y0.W w9, long j) {
        this.f5189b.m(0, w9, 0L);
        long j9 = w9.f39024p;
        long j10 = this.f5157c;
        w9.f39024p = j9 + j10;
        w9.f39021m = this.f5159e;
        w9.f39018h = this.f5160f;
        long j11 = w9.f39020l;
        if (j11 != -9223372036854775807L) {
            long jMax = Math.max(j11, j10);
            w9.f39020l = jMax;
            long j12 = this.f5158d;
            if (j12 != -9223372036854775807L) {
                jMax = Math.min(jMax, j12);
            }
            w9.f39020l = jMax - j10;
        }
        long jC = AbstractC4645g.c(j10);
        long j13 = w9.f39014d;
        if (j13 != -9223372036854775807L) {
            w9.f39014d = j13 + jC;
        }
        long j14 = w9.f39015e;
        if (j14 != -9223372036854775807L) {
            w9.f39015e = j14 + jC;
        }
        return w9;
    }
}
