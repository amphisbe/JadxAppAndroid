package La;

import Za.AbstractC0685y;
import Za.B;
import Za.c0;
import ka.C3788C;
import ka.C3828w;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.X;
import ka.Z;
import kotlin.jvm.internal.Intrinsics;
import na.C4052H;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5419a = 0;

    static {
        Ia.c topLevelFqName = new Ia.c("kotlin.jvm.JvmInline");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c packageFqName = topLevelFqName.e();
        Ia.f topLevelName = com.mbridge.msdk.video.bt.component.e.c(packageFqName, "parent(...)", topLevelFqName, "shortName(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        Ia.c relativeClassName = Ia.c.j(topLevelName);
        Intrinsics.checkNotNullExpressionValue(relativeClassName, "topLevel(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        relativeClassName.d();
    }

    public static final boolean a(InterfaceC3809d interfaceC3809d) {
        X xI;
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        if (interfaceC3809d instanceof C4052H) {
            InterfaceC3800O interfaceC3800OF0 = ((C4052H) interfaceC3809d).F0();
            Intrinsics.checkNotNullExpressionValue(interfaceC3800OF0, "getCorrespondingProperty(...)");
            Intrinsics.checkNotNullParameter(interfaceC3800OF0, "<this>");
            if (interfaceC3800OF0.C() == null) {
                InterfaceC3817l interfaceC3817lD = interfaceC3800OF0.d();
                InterfaceC3811f interfaceC3811f = interfaceC3817lD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817lD : null;
                if (interfaceC3811f != null && (xI = interfaceC3811f.I()) != null) {
                    Ia.f name = interfaceC3800OF0.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (xI.a(name)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        return (interfaceC3817l instanceof InterfaceC3811f) && (((InterfaceC3811f) interfaceC3817l).I() instanceof C3828w);
    }

    public static final boolean c(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD != null) {
            return b(interfaceC3814iD);
        }
        return false;
    }

    public static final boolean d(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        return (interfaceC3817l instanceof InterfaceC3811f) && (((InterfaceC3811f) interfaceC3817l).I() instanceof C3788C);
    }

    public static final boolean e(Z z3) {
        Intrinsics.checkNotNullParameter(z3, "<this>");
        if (z3.C() == null) {
            InterfaceC3817l interfaceC3817lD = z3.d();
            Ia.f fVar = null;
            InterfaceC3811f interfaceC3811f = interfaceC3817lD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817lD : null;
            if (interfaceC3811f != null) {
                int i7 = Pa.e.f6396a;
                X xI = interfaceC3811f.I();
                C3828w c3828w = xI instanceof C3828w ? (C3828w) xI : null;
                if (c3828w != null) {
                    fVar = c3828w.f34038a;
                }
            }
            if (Intrinsics.areEqual(fVar, z3.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        return b(interfaceC3817l) || d(interfaceC3817l);
    }

    public static final boolean g(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD != null) {
            return f(interfaceC3814iD);
        }
        return false;
    }

    public static final boolean h(AbstractC0685y receiver) {
        Intrinsics.checkNotNullParameter(receiver, "<this>");
        InterfaceC3814i interfaceC3814iD = receiver.h0().d();
        if (interfaceC3814iD == null || !d(interfaceC3814iD)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return !c0.e(receiver);
    }

    public static final B i(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f == null) {
            return null;
        }
        int i7 = Pa.e.f6396a;
        X xI = interfaceC3811f.I();
        C3828w c3828w = xI instanceof C3828w ? (C3828w) xI : null;
        if (c3828w != null) {
            return (B) c3828w.f34039b;
        }
        return null;
    }
}
