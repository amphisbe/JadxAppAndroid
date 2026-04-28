package Za;

import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public final class W extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f8959b;

    public W(X x3) {
        this.f8959b = x3;
    }

    @Override // Za.X
    public final InterfaceC3861h d(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f8959b.d(annotations);
    }

    @Override // Za.X
    public final U e(AbstractC0685y key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f8959b.e(key);
    }

    @Override // Za.X
    public final boolean f() {
        return this.f8959b.f();
    }

    @Override // Za.X
    public final AbstractC0685y g(AbstractC0685y topLevelType, f0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f8959b.g(topLevelType, position);
    }
}
