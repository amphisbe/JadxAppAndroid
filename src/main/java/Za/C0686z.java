package Za;

import ab.C0716f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0686z extends AbstractC0685y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.l f9022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W9.a f9023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f9024d;

    public C0686z(Ya.l storageManager, W9.a computation) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f9022b = storageManager;
        this.f9023c = computation;
        storageManager.getClass();
        this.f9024d = new Ya.i(storageManager, computation);
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return u0().b0();
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        return u0().c0();
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return u0().h0();
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return u0().m0();
    }

    @Override // Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C0686z(this.f9022b, new Va.A(2, kotlinTypeRefiner, this));
    }

    @Override // Za.AbstractC0685y
    public final e0 t0() {
        AbstractC0685y abstractC0685yU0 = u0();
        while (abstractC0685yU0 instanceof C0686z) {
            abstractC0685yU0 = ((C0686z) abstractC0685yU0).u0();
        }
        Intrinsics.checkNotNull(abstractC0685yU0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (e0) abstractC0685yU0;
    }

    public final String toString() {
        Ya.i iVar = this.f9024d;
        return (iVar.f8676c == Ya.k.f8681a || iVar.f8676c == Ya.k.f8682b) ? "<Not computed yet>" : u0().toString();
    }

    public final AbstractC0685y u0() {
        return (AbstractC0685y) this.f9024d.invoke();
    }

    @Override // Za.AbstractC0685y
    public final Sa.o v() {
        return u0().v();
    }
}
