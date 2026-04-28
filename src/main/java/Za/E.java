package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class E extends AbstractC0678q implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0685y f8929c;

    public E(B delegate, AbstractC0685y enhancement) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f8928b = delegate;
        this.f8929c = enhancement;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new E(delegate, this.f8929c);
    }

    @Override // Za.AbstractC0678q, Za.e0
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final E v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        B type = this.f8928b;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC0685y type2 = this.f8929c;
        Intrinsics.checkNotNullParameter(type2, "type");
        return new E(type, type2);
    }

    @Override // Za.d0
    public final e0 Z() {
        return this.f8928b;
    }

    @Override // Za.d0
    public final AbstractC0685y k() {
        return this.f8929c;
    }

    @Override // Za.B
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f8929c + ")] " + this.f8928b;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        e0 e0VarH = AbstractC0664c.H(this.f8928b.u0(z3), this.f8929c.t0().u0(z3));
        Intrinsics.checkNotNull(e0VarH, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (B) e0VarH;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        e0 e0VarH = AbstractC0664c.H(this.f8928b.w0(newAttributes), this.f8929c);
        Intrinsics.checkNotNull(e0VarH, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (B) e0VarH;
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        return this.f8928b;
    }
}
