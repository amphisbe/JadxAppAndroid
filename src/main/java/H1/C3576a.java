package h1;

import R0.A;
import R0.B;
import R0.C;

/* JADX INFO: renamed from: h1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3576a implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3577b f32532a;

    public C3576a(C3577b c3577b) {
        this.f32532a = c3577b;
    }

    @Override // R0.B
    public final long getDurationUs() {
        C3577b c3577b = this.f32532a;
        return (c3577b.f32538f * 1000000) / ((long) c3577b.f32536d.f32574i);
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        C3577b c3577b = this.f32532a;
        long j9 = (((long) c3577b.f32536d.f32574i) * j) / 1000000;
        long j10 = c3577b.f32535c;
        long j11 = c3577b.f32534b;
        C c5 = new C(j, A0.A.k(((((j10 - j11) * j9) / c3577b.f32538f) + j11) - 30000, j11, j10 - 1));
        return new A(c5, c5);
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
