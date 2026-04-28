package Pa;

import Ia.f;
import K9.AbstractC0528l;
import K9.t;
import Yb.l;
import ab.AbstractC0717g;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ha.i;
import java.util.Collection;
import jb.m;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import la.InterfaceC3855b;
import lb.g;
import lb.k;
import na.AbstractC4046B;
import na.AbstractC4050F;
import na.C4061Q;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6396a = 0;

    static {
        Intrinsics.checkNotNullExpressionValue(f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE), "identifier(...)");
    }

    public static final boolean a(C4061Q c4061q) {
        Intrinsics.checkNotNullParameter(c4061q, "<this>");
        Boolean boolH = m.h(l.X(c4061q), a.f6390a, c.f6393a);
        Intrinsics.checkNotNullExpressionValue(boolH, "ifAny(...)");
        return boolH.booleanValue();
    }

    public static InterfaceC3809d b(InterfaceC3809d interfaceC3809d, W9.l predicate) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return (InterfaceC3809d) m.f(l.X(interfaceC3809d), new A0.e(false), new d(predicate, new Ref.ObjectRef()));
    }

    public static final Ia.c c(InterfaceC3818m interfaceC3818m) {
        Intrinsics.checkNotNullParameter(interfaceC3818m, "<this>");
        Ia.e eVarH = h(interfaceC3818m);
        if (!eVarH.d()) {
            eVarH = null;
        }
        if (eVarH != null) {
            return eVarH.g();
        }
        return null;
    }

    public static final InterfaceC3811f d(InterfaceC3855b interfaceC3855b) {
        Intrinsics.checkNotNullParameter(interfaceC3855b, "<this>");
        InterfaceC3814i interfaceC3814iD = interfaceC3855b.getType().h0().d();
        if (interfaceC3814iD instanceof InterfaceC3811f) {
            return (InterfaceC3811f) interfaceC3814iD;
        }
        return null;
    }

    public static final i e(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        return j(interfaceC3817l).c();
    }

    public static final Ia.b f(InterfaceC3814i interfaceC3814i) {
        InterfaceC3817l interfaceC3817lD;
        Ia.b bVarF;
        if (interfaceC3814i == null || (interfaceC3817lD = interfaceC3814i.d()) == null) {
            return null;
        }
        if (interfaceC3817lD instanceof InterfaceC3792G) {
            f name = interfaceC3814i.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new Ia.b(((AbstractC4046B) ((InterfaceC3792G) interfaceC3817lD)).f35045e, name);
        }
        if (!(interfaceC3817lD instanceof InterfaceC3815j) || (bVarF = f((InterfaceC3814i) interfaceC3817lD)) == null) {
            return null;
        }
        f name2 = interfaceC3814i.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return bVarF.d(name2);
    }

    public static final Ia.c g(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        if (interfaceC3817l == null) {
            La.e.a(3);
            throw null;
        }
        Ia.c cVarH = La.e.h(interfaceC3817l);
        if (cVarH == null) {
            cVarH = La.e.g(interfaceC3817l.d()).b(interfaceC3817l.getName()).g();
        }
        if (cVarH != null) {
            Intrinsics.checkNotNullExpressionValue(cVarH, "getFqNameSafe(...)");
            return cVarH;
        }
        La.e.a(4);
        throw null;
    }

    public static final Ia.e h(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        Ia.e eVarG = La.e.g(interfaceC3817l);
        Intrinsics.checkNotNullExpressionValue(eVarG, "getFqName(...)");
        return eVarG;
    }

    public static final void i(InterfaceC3787B interfaceC3787B) {
        Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
        if (interfaceC3787B.n0(AbstractC0717g.f9139a) != null) {
            throw new ClassCastException();
        }
    }

    public static final InterfaceC3787B j(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        InterfaceC3787B interfaceC3787BD = La.e.d(interfaceC3817l);
        Intrinsics.checkNotNullExpressionValue(interfaceC3787BD, "getContainingModule(...)");
        return interfaceC3787BD;
    }

    public static final InterfaceC3809d k(InterfaceC3809d interfaceC3809d) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        if (!(interfaceC3809d instanceof InterfaceC3799N)) {
            return interfaceC3809d;
        }
        InterfaceC3800O interfaceC3800OF0 = ((AbstractC4050F) ((InterfaceC3799N) interfaceC3809d)).F0();
        Intrinsics.checkNotNullExpressionValue(interfaceC3800OF0, "getCorrespondingProperty(...)");
        return interfaceC3800OF0;
    }

    public static final g l(InterfaceC3809d interfaceC3809d) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        InterfaceC3809d[] elements = {interfaceC3809d};
        Intrinsics.checkNotNullParameter(elements, "elements");
        lb.i iVarN0 = AbstractC0528l.n0(elements);
        Collection collectionE = interfaceC3809d.e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
        g elements2 = k.Q(t.u0(collectionE), new b(1));
        Intrinsics.checkNotNullParameter(iVarN0, "<this>");
        Intrinsics.checkNotNullParameter(elements2, "elements");
        lb.i[] elements3 = {iVarN0, elements2};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        return k.R(AbstractC0528l.n0(elements3));
    }
}
