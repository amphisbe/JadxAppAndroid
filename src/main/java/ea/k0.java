package ea;

import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import na.C4052H;

/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f31562b;

    public /* synthetic */ k0(l0 l0Var, int i7) {
        this.f31561a = i7;
        this.f31562b = l0Var;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31561a) {
            case 0:
                l0 this$0 = this.f31562b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C4052H getter = this$0.k().f().getGetter();
                if (getter != null) {
                    return getter;
                }
                C4052H c4052hJ = y6.u0.j(this$0.k().f(), C3860g.f34179a);
                Intrinsics.checkNotNullExpressionValue(c4052hJ, "createDefaultGetter(...)");
                return c4052hJ;
            default:
                l0 this$02 = this.f31562b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return S3.b.c(this$02, true);
        }
    }
}
