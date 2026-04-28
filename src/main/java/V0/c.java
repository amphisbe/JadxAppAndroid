package V0;

import H0.x;
import R0.A;
import R0.B;
import R0.C;

/* JADX INFO: loaded from: classes.dex */
public final class c implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f7912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f7913b;

    public c(x xVar, B b8) {
        this.f7913b = xVar;
        this.f7912a = b8;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f7912a.getDurationUs();
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        A seekPoints = this.f7912a.getSeekPoints(j);
        C c5 = seekPoints.f6786a;
        long j9 = c5.f6789a;
        long j10 = c5.f6790b;
        long j11 = this.f7913b.f3696a;
        C c8 = new C(j9, j10 + j11);
        C c10 = seekPoints.f6787b;
        return new A(c8, new C(c10.f6789a, c10.f6790b + j11));
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return this.f7912a.isSeekable();
    }
}
