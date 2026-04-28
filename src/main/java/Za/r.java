package Za;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r extends AbstractC0678q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9008b;

    public r(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f9008b = delegate;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        return z3 == m0() ? this : this.f9008b.u0(z3).w0(c0());
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes != c0() ? new D(this, newAttributes) : this;
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        return this.f9008b;
    }
}
