package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class F extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f8930a;

    public F(ha.i kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "kotlinBuiltIns");
        B bO = kotlinBuiltIns.o();
        Intrinsics.checkNotNullExpressionValue(bO, "getNullableAnyType(...)");
        this.f8930a = bO;
    }

    @Override // Za.U
    public final f0 a() {
        return f0.f8986e;
    }

    @Override // Za.U
    public final AbstractC0685y b() {
        return this.f8930a;
    }

    @Override // Za.U
    public final boolean c() {
        return true;
    }

    @Override // Za.U
    public final U d(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
