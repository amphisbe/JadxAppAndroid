package ja;

import Za.B;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.AbstractC3858e;
import la.C3860g;
import la.C3862i;

/* JADX INFO: renamed from: ja.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3723k implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3728p f33478b;

    public /* synthetic */ C3723k(C3728p c3728p, int i7) {
        this.f33477a = i7;
        this.f33478b = c3728p;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f33477a) {
            case 0:
                C3728p this$0 = this.f33478b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List annotations = Yb.l.X(AbstractC3858e.a(this$0.f33491a.f35195d, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING", true));
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                return annotations.isEmpty() ? C3860g.f34179a : new C3862i(annotations, 0);
            default:
                C3728p this$02 = this.f33478b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                B bE = this$02.f33491a.f35195d.e();
                Intrinsics.checkNotNullExpressionValue(bE, "getAnyType(...)");
                return bE;
        }
    }
}
