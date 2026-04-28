package Aa;

import Za.AbstractC0664c;
import Za.AbstractC0678q;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.InterfaceC0675n;
import Za.K;
import Za.c0;
import Za.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractC0678q implements InterfaceC0675n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f283b;

    public i(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f283b = delegate;
    }

    public static B C0(B b8) {
        B bU0 = b8.u0(false);
        Intrinsics.checkNotNullParameter(b8, "<this>");
        return !c0.f(b8) ? bU0 : new i(bU0);
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new i(delegate);
    }

    @Override // Za.InterfaceC0675n
    public final boolean D() {
        return true;
    }

    @Override // Za.InterfaceC0675n
    public final e0 i(AbstractC0685y replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        e0 e0VarT0 = replacement.t0();
        Intrinsics.checkNotNullParameter(e0VarT0, "<this>");
        if (!c0.f(e0VarT0) && !c0.e(e0VarT0)) {
            return e0VarT0;
        }
        if (e0VarT0 instanceof B) {
            return C0((B) e0VarT0);
        }
        if (e0VarT0 instanceof AbstractC0680t) {
            AbstractC0680t abstractC0680t = (AbstractC0680t) e0VarT0;
            return AbstractC0664c.H(AbstractC0664c.f(C0(abstractC0680t.f9011b), C0(abstractC0680t.f9012c)), AbstractC0664c.g(e0VarT0));
        }
        throw new IllegalStateException(("Incorrect type: " + e0VarT0).toString());
    }

    @Override // Za.AbstractC0678q, Za.AbstractC0685y
    public final boolean m0() {
        return false;
    }

    @Override // Za.B, Za.e0
    public final e0 w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new i(this.f283b.w0(newAttributes));
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        return z3 ? this.f283b.u0(true) : this;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new i(this.f283b.w0(newAttributes));
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        return this.f283b;
    }
}
