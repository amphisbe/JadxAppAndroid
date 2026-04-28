package Za;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class D extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f8927c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(B delegate, K attributes) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f8927c = attributes;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new D(delegate, this.f8927c);
    }

    @Override // Za.AbstractC0678q, Za.AbstractC0685y
    public final K c0() {
        return this.f8927c;
    }
}
