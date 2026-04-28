package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2485b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Cb.g primitive) {
        super(primitive);
        Intrinsics.checkNotNullParameter(primitive, "primitive");
        this.f2485b = primitive.h() + "Array";
    }

    @Override // Cb.g
    public final String h() {
        return this.f2485b;
    }
}
