package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0682v extends AbstractC0680t implements d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0680t f9013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0685y f9014e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0682v(AbstractC0680t origin, AbstractC0685y enhancement) {
        super(origin.f9011b, origin.f9012c);
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f9013d = origin;
        this.f9014e = enhancement;
    }

    @Override // Za.d0
    public final e0 Z() {
        return this.f9013d;
    }

    @Override // Za.d0
    public final AbstractC0685y k() {
        return this.f9014e;
    }

    @Override // Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        AbstractC0680t type = this.f9013d;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        AbstractC0685y type2 = this.f9014e;
        Intrinsics.checkNotNullParameter(type2, "type");
        return new C0682v(type, type2);
    }

    @Override // Za.AbstractC0680t
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f9014e + ")] " + this.f9013d;
    }

    @Override // Za.e0
    public final e0 u0(boolean z3) {
        return AbstractC0664c.H(this.f9013d.u0(z3), this.f9014e.t0().u0(z3));
    }

    @Override // Za.e0
    public final e0 v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        AbstractC0680t type = this.f9013d;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        AbstractC0685y type2 = this.f9014e;
        Intrinsics.checkNotNullParameter(type2, "type");
        return new C0682v(type, type2);
    }

    @Override // Za.e0
    public final e0 w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return AbstractC0664c.H(this.f9013d.w0(newAttributes), this.f9014e);
    }

    @Override // Za.AbstractC0680t
    public final B x0() {
        return this.f9013d.x0();
    }

    @Override // Za.AbstractC0680t
    public final String y0(Ka.i renderer, Ka.i options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        Ka.m mVar = options.f4917d;
        mVar.getClass();
        return ((Boolean) mVar.f4970m.a(mVar, Ka.m.f4937X[11])).booleanValue() ? renderer.Y(this.f9014e) : this.f9013d.y0(renderer, options);
    }
}
