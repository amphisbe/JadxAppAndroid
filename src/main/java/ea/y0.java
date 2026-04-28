package ea;

import Za.AbstractC0685y;
import java.util.List;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4074l;
import na.C4082t;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ka.i f31636a = Ka.f.f4909a;

    public static void a(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        C4082t c4082tG = B0.g(interfaceC3809d);
        C4082t c4082tC = interfaceC3809d.C();
        if (c4082tG != null) {
            AbstractC0685y type = c4082tG.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(d(type));
            sb2.append(".");
        }
        boolean z3 = (c4082tG == null || c4082tC == null) ? false : true;
        if (z3) {
            sb2.append("(");
        }
        if (c4082tC != null) {
            AbstractC0685y type2 = c4082tC.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            sb2.append(d(type2));
            sb2.append(".");
        }
        if (z3) {
            sb2.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(InterfaceC3827v descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        a(sb2, descriptor);
        Ia.f name = ((AbstractC4074l) descriptor).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(f31636a.O(name, true));
        List listW = descriptor.w();
        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
        K9.t.H0(listW, sb2, ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) != 0 ? "" : ")", -1, "...", (112 & 64) != 0 ? null : C3383b.k);
        sb2.append(": ");
        AbstractC0685y returnType = descriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb2.append(d(returnType));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String c(InterfaceC3800O descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.B() ? "var " : "val ");
        a(sb2, descriptor);
        Ia.f name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(f31636a.O(name, true));
        sb2.append(": ");
        AbstractC0685y type = descriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(d(type));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String d(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return f31636a.Y(type);
    }
}
