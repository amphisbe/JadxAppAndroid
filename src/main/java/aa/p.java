package Aa;

import J9.A;
import Za.AbstractC0685y;
import Za.e0;
import ja.C3716d;
import ka.InterfaceC3809d;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.C4082t;
import ya.C4731h;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f301b = new p(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f302c = new p(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f303d = new p(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f304e = new p(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f305a;

    public /* synthetic */ p(int i7) {
        this.f305a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f305a) {
            case 0:
                InterfaceC3809d it = (InterfaceC3809d) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                C4082t c4082tC = it.C();
                Intrinsics.checkNotNull(c4082tC);
                AbstractC0685y type = c4082tC.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return type;
            case 1:
                InterfaceC3809d it2 = (InterfaceC3809d) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                AbstractC0685y returnType = it2.getReturnType();
                Intrinsics.checkNotNull(returnType);
                return returnType;
            case 2:
                e0 it3 = (e0) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.valueOf(it3 instanceof C4731h);
            case 3:
                InterfaceC3814i interfaceC3814iD = ((e0) obj).h0().d();
                if (interfaceC3814iD == null) {
                    return Boolean.FALSE;
                }
                Ia.f name = interfaceC3814iD.getName();
                Ia.c cVar = C3716d.f33454f;
                return Boolean.valueOf(Intrinsics.areEqual(name, cVar.f()) && Intrinsics.areEqual(Pa.e.c(interfaceC3814iD), cVar));
            default:
                Ba.g this_signatures = Ba.g.f607e;
                r function = (r) obj;
                Intrinsics.checkNotNullParameter(this_signatures, "$this_signatures");
                Intrinsics.checkNotNullParameter(function, "$this$function");
                String strJ = Ba.g.j("Spliterator");
                g gVar = n.f296b;
                function.c(strJ, gVar, gVar);
                return A.f4453a;
        }
    }
}
