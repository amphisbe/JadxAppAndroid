package Za;

import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: Za.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0679s extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f9009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f9010c;

    public C0679s(X x3, X x7) {
        this.f9009b = x3;
        this.f9010c = x7;
    }

    @Override // Za.X
    public final boolean a() {
        return this.f9009b.a() || this.f9010c.a();
    }

    @Override // Za.X
    public final boolean b() {
        return this.f9009b.b() || this.f9010c.b();
    }

    @Override // Za.X
    public final InterfaceC3861h d(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f9010c.d(this.f9009b.d(annotations));
    }

    @Override // Za.X
    public final U e(AbstractC0685y key) {
        Intrinsics.checkNotNullParameter(key, "key");
        U uE = this.f9009b.e(key);
        return uE == null ? this.f9010c.e(key) : uE;
    }

    @Override // Za.X
    public final AbstractC0685y g(AbstractC0685y topLevelType, f0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f9010c.g(this.f9009b.g(topLevelType, position), position);
    }
}
