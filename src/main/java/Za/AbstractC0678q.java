package Za;

import ab.C0716f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0678q extends B {
    @Override // Za.e0
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public B v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        B type = z0();
        kotlinTypeRefiner.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return B0(type);
    }

    public abstract AbstractC0678q B0(B b8);

    @Override // Za.AbstractC0685y
    public final List b0() {
        return z0().b0();
    }

    @Override // Za.AbstractC0685y
    public K c0() {
        return z0().c0();
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return z0().h0();
    }

    @Override // Za.AbstractC0685y
    public boolean m0() {
        return z0().m0();
    }

    @Override // Za.AbstractC0685y
    public final Sa.o v() {
        return z0().v();
    }

    public abstract B z0();
}
