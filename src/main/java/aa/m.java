package Aa;

import J9.A;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f294c;

    public /* synthetic */ m(String str, String str2, int i7) {
        this.f292a = i7;
        this.f293b = str;
        this.f294c = str2;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        r function = (r) obj;
        switch (this.f292a) {
            case 0:
                String JLObject = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject, "$JLObject");
                String JFBiFunction = this.f294c;
                Intrinsics.checkNotNullParameter(JFBiFunction, "$JFBiFunction");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                g gVar = n.f296b;
                function.a(JLObject, gVar);
                g gVar2 = n.f295a;
                function.a(JFBiFunction, gVar, gVar, gVar2, gVar2);
                function.c(JLObject, gVar2);
                break;
            case 1:
                String JLObject2 = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject2, "$JLObject");
                String JFFunction = this.f294c;
                Intrinsics.checkNotNullParameter(JFFunction, "$JFFunction");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                g gVar3 = n.f296b;
                function.a(JLObject2, gVar3);
                function.a(JFFunction, gVar3, gVar3, gVar3);
                function.c(JLObject2, gVar3);
                break;
            case 2:
                String JLObject3 = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject3, "$JLObject");
                String JFBiFunction2 = this.f294c;
                Intrinsics.checkNotNullParameter(JFBiFunction2, "$JFBiFunction");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                g gVar4 = n.f296b;
                function.a(JLObject3, gVar4);
                g gVar5 = n.f297c;
                g gVar6 = n.f295a;
                function.a(JFBiFunction2, gVar4, gVar4, gVar5, gVar6);
                function.c(JLObject3, gVar6);
                break;
            case 3:
                String JLObject4 = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject4, "$JLObject");
                String JFBiFunction3 = this.f294c;
                Intrinsics.checkNotNullParameter(JFBiFunction3, "$JFBiFunction");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                g gVar7 = n.f296b;
                function.a(JLObject4, gVar7);
                g gVar8 = n.f297c;
                function.a(JLObject4, gVar8);
                g gVar9 = n.f295a;
                function.a(JFBiFunction3, gVar7, gVar8, gVar8, gVar9);
                function.c(JLObject4, gVar9);
                break;
            case 4:
                String JLObject5 = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject5, "$JLObject");
                String JUOptional = this.f294c;
                Intrinsics.checkNotNullParameter(JUOptional, "$JUOptional");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                g gVar10 = n.f297c;
                function.a(JLObject5, gVar10);
                function.c(JUOptional, n.f296b, gVar10);
                break;
            default:
                String JLObject6 = this.f293b;
                Intrinsics.checkNotNullParameter(JLObject6, "$JLObject");
                String JUOptional2 = this.f294c;
                Intrinsics.checkNotNullParameter(JUOptional2, "$JUOptional");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                function.a(JLObject6, n.f295a);
                function.c(JUOptional2, n.f296b, n.f297c);
                break;
        }
        return A.f4453a;
    }
}
