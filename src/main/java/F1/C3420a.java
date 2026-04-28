package f1;

import R0.j;

/* JADX INFO: renamed from: f1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3420a extends j implements InterfaceC3425f {
    @Override // f1.InterfaceC3425f
    public final long a() {
        return -1L;
    }

    @Override // f1.InterfaceC3425f
    public final long getTimeUs(long j) {
        return (Math.max(0L, j - this.f6860b) * 8000000) / ((long) this.f6863e);
    }
}
