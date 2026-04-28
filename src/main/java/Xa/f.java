package Xa;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f8504b;

    public /* synthetic */ f(h hVar, int i7) {
        this.f8503a = i7;
        this.f8504b = hVar;
    }

    @Override // W9.a
    public final Object invoke() {
        h this$0 = this.f8504b;
        switch (this.f8503a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Sa.f fVar = Sa.f.f7345m;
                Sa.o.f7371a.getClass();
                Sa.l lVar = Sa.l.f7364b;
                EnumC4419c enumC4419c = EnumC4419c.f37287a;
                return this$0.i(fVar, lVar);
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f8507g.getClass();
                k classDescriptor = this$0.j;
                Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
                List listE = classDescriptor.f8520n.e();
                Intrinsics.checkNotNullExpressionValue(listE, "getSupertypes(...)");
                return listE;
        }
    }
}
