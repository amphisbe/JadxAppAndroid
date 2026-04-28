package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0662a extends AbstractC0678q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f8964c;

    public C0662a(B delegate, B abbreviation) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        this.f8963b = delegate;
        this.f8964c = abbreviation;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0662a(delegate, this.f8964c);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final C0662a u0(boolean z3) {
        return new C0662a(this.f8963b.u0(z3), this.f8964c.u0(z3));
    }

    @Override // Za.AbstractC0678q, Za.e0
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0662a v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.getClass();
        B type = this.f8963b;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        B type2 = this.f8964c;
        Intrinsics.checkNotNullParameter(type2, "type");
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0662a(type, type2);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0662a(this.f8963b.w0(newAttributes), this.f8964c);
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        return this.f8963b;
    }
}
