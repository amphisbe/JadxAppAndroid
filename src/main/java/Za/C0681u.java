package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0681u extends AbstractC0680t implements InterfaceC0675n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0681u(B lowerBound, B upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }

    @Override // Za.InterfaceC0675n
    public final boolean D() {
        B b8 = this.f9011b;
        return (b8.h0().d() instanceof ka.W) && Intrinsics.areEqual(b8.h0(), this.f9012c.h0());
    }

    @Override // Za.InterfaceC0675n
    public final e0 i(AbstractC0685y replacement) {
        e0 e0VarF;
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        e0 e0VarT0 = replacement.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            e0VarF = e0VarT0;
        } else {
            if (!(e0VarT0 instanceof B)) {
                throw new A0.f();
            }
            B b8 = (B) e0VarT0;
            e0VarF = AbstractC0664c.f(b8, b8.u0(true));
        }
        return AbstractC0664c.i(e0VarF, e0VarT0);
    }

    @Override // Za.AbstractC0680t
    public final String toString() {
        return "(" + this.f9011b + ".." + this.f9012c + ')';
    }

    @Override // Za.e0
    public final e0 u0(boolean z3) {
        return AbstractC0664c.f(this.f9011b.u0(z3), this.f9012c.u0(z3));
    }

    @Override // Za.e0
    public final e0 w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return AbstractC0664c.f(this.f9011b.w0(newAttributes), this.f9012c.w0(newAttributes));
    }

    @Override // Za.AbstractC0680t
    public final B x0() {
        return this.f9011b;
    }

    @Override // Za.AbstractC0680t
    public final String y0(Ka.i renderer, Ka.i options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        boolean zN = options.f4917d.n();
        B b8 = this.f9012c;
        B b10 = this.f9011b;
        if (!zN) {
            return renderer.E(renderer.Y(b10), renderer.Y(b8), com.bumptech.glide.e.n(this));
        }
        return "(" + renderer.Y(b10) + ".." + renderer.Y(b8) + ')';
    }

    @Override // Za.e0
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final AbstractC0680t v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        B type = this.f9011b;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        B type2 = this.f9012c;
        Intrinsics.checkNotNullParameter(type2, "type");
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0681u(type, type2);
    }
}
