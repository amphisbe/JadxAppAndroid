package L0;

import y0.C4640b;
import y0.C4663z;

/* JADX INFO: renamed from: L0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0545q extends y0.X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4663z f5206b;

    public C0545q(C4663z c4663z) {
        this.f5206b = c4663z;
    }

    @Override // y0.X
    public final int b(Object obj) {
        return obj == C0544p.f5203e ? 0 : -1;
    }

    @Override // y0.X
    public final y0.V f(int i7, y0.V v10, boolean z3) {
        v10.e(z3 ? 0 : null, z3 ? C0544p.f5203e : null, 0, -9223372036854775807L, 0L, C4640b.f39044f, true);
        return v10;
    }

    @Override // y0.X
    public final int h() {
        return 1;
    }

    @Override // y0.X
    public final Object l(int i7) {
        return C0544p.f5203e;
    }

    @Override // y0.X
    public final y0.W m(int i7, y0.W w9, long j) {
        w9.b(y0.W.f39008q, this.f5206b, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        w9.k = true;
        return w9;
    }

    @Override // y0.X
    public final int n() {
        return 1;
    }
}
