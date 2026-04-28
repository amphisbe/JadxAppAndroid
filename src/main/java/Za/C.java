package Za;

import ab.C0716f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f8922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Sa.o f8925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final W9.l f8926f;

    public C(P constructor, List arguments, boolean z3, Sa.o memberScope, W9.l refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        this.f8922b = constructor;
        this.f8923c = arguments;
        this.f8924d = z3;
        this.f8925e = memberScope;
        this.f8926f = refinedTypeFactory;
        if (!(memberScope instanceof bb.g) || (memberScope instanceof bb.m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return this.f8923c;
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        K.f8938b.getClass();
        return K.f8939c;
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return this.f8922b;
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return this.f8924d;
    }

    @Override // Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        B b8 = (B) this.f8926f.invoke(kotlinTypeRefiner);
        return b8 == null ? this : b8;
    }

    @Override // Za.AbstractC0685y
    public final Sa.o v() {
        return this.f8925e;
    }

    @Override // Za.e0
    public final e0 v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        B b8 = (B) this.f8926f.invoke(kotlinTypeRefiner);
        return b8 == null ? this : b8;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        if (z3 == this.f8924d) {
            return this;
        }
        if (z3) {
            Intrinsics.checkNotNullParameter(this, "delegate");
            return new A(1, this, false);
        }
        Intrinsics.checkNotNullParameter(this, "delegate");
        return new A(0, this, false);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new D(this, newAttributes);
    }
}
