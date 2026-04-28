package Ma;

import Za.AbstractC0685y;
import Za.U;
import Za.X;
import Za.f0;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f5825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5826c;

    public d(X substitution, boolean z3) {
        this.f5826c = z3;
        Intrinsics.checkNotNullParameter(substitution, "substitution");
        this.f5825b = substitution;
    }

    @Override // Za.X
    public final boolean a() {
        return this.f5825b.a();
    }

    @Override // Za.X
    public final boolean b() {
        return this.f5826c;
    }

    @Override // Za.X
    public final InterfaceC3861h d(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f5825b.d(annotations);
    }

    @Override // Za.X
    public final U e(AbstractC0685y key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(key, "key");
        U uE = this.f5825b.e(key);
        if (uE == null) {
            return null;
        }
        InterfaceC3814i interfaceC3814iD = key.h0().d();
        return android.support.v4.media.session.a.m(uE, interfaceC3814iD instanceof W ? (W) interfaceC3814iD : null);
    }

    @Override // Za.X
    public final boolean f() {
        return this.f5825b.f();
    }

    @Override // Za.X
    public final AbstractC0685y g(AbstractC0685y topLevelType, f0 position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f5825b.g(topLevelType, position);
    }
}
