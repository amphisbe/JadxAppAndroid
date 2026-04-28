package Za;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0677p extends AbstractC0678q implements InterfaceC0675n, db.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9007c;

    public C0677p(B b8, boolean z3) {
        this.f9006b = b8;
        this.f9007c = z3;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0677p(delegate, this.f9007c);
    }

    @Override // Za.InterfaceC0675n
    public final boolean D() {
        B b8 = this.f9006b;
        b8.h0();
        return b8.h0().d() instanceof ka.W;
    }

    @Override // Za.InterfaceC0675n
    public final e0 i(AbstractC0685y replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return AbstractC0664c.n(replacement.t0(), this.f9007c);
    }

    @Override // Za.AbstractC0678q, Za.AbstractC0685y
    public final boolean m0() {
        return false;
    }

    @Override // Za.B
    public final String toString() {
        return this.f9006b + " & Any";
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        return z3 ? this.f9006b.u0(z3) : this;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0677p(this.f9006b.w0(newAttributes), this.f9007c);
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        return this.f9006b;
    }
}
