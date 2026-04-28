package ea;

import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import na.C4053I;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f31575b;

    public /* synthetic */ m0(n0 n0Var, int i7) {
        this.f31574a = i7;
        this.f31575b = n0Var;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31574a) {
            case 0:
                n0 this$0 = this.f31575b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C4053I setter = this$0.k().f().getSetter();
                if (setter != null) {
                    return setter;
                }
                C4053I c4053iK = y6.u0.k(this$0.k().f(), C3860g.f34179a);
                Intrinsics.checkNotNullExpressionValue(c4053iK, "createDefaultSetter(...)");
                return c4053iK;
            default:
                n0 this$02 = this.f31575b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return S3.b.c(this$02, false);
        }
    }
}
