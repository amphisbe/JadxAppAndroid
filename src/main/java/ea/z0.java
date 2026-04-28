package ea;

import Da.C0389l;
import Da.C0401y;
import Ja.AbstractC0495b;
import Ja.C0500g;
import Ja.C0506m;
import a5.AbstractC0702b;
import androidx.exifinterface.media.ExifInterface;
import ja.C3713a;
import java.lang.reflect.Method;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3816k;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4074l;
import na.C4052H;
import na.C4053I;
import va.C4535b;
import va.C4538e;
import va.C4539f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.b f31638a;

    static {
        Ia.c topLevelFqName = new Ia.c("java.lang.Void");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        f31638a = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C3393j a(InterfaceC3827v interfaceC3827v) {
        String strI = I4.d.i(interfaceC3827v);
        if (strI == null) {
            if (interfaceC3827v instanceof C4052H) {
                String strB = Pa.e.k(interfaceC3827v).getName().b();
                Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
                strI = ta.x.a(strB);
            } else if (interfaceC3827v instanceof C4053I) {
                String strB2 = Pa.e.k(interfaceC3827v).getName().b();
                Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
                strI = ta.x.b(strB2);
            } else {
                strI = ((AbstractC4074l) interfaceC3827v).getName().b();
                Intrinsics.checkNotNullExpressionValue(strI, "asString(...)");
            }
        }
        return new C3393j(new Ha.e(strI, fc.a.f(interfaceC3827v, 1)));
    }

    public static android.support.v4.media.session.a b(InterfaceC3800O possiblyOverriddenProperty) {
        Intrinsics.checkNotNullParameter(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC3800O interfaceC3800OA = ((InterfaceC3800O) La.e.t(possiblyOverriddenProperty)).a();
        Intrinsics.checkNotNullExpressionValue(interfaceC3800OA, "getOriginal(...)");
        if (interfaceC3800OA instanceof Xa.u) {
            Xa.u uVar = (Xa.u) interfaceC3800OA;
            Da.G g10 = uVar.f8560A;
            C0506m propertySignature = Ga.k.f3393d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            Ga.e eVar = (Ga.e) M4.l.o(g10, propertySignature);
            if (eVar != null) {
                return new C3396m((Xa.u) interfaceC3800OA, g10, eVar, uVar.f8561B, uVar.f8562C);
            }
        } else if (interfaceC3800OA instanceof C4539f) {
            C4539f c4539f = (C4539f) interfaceC3800OA;
            InterfaceC3803S source = c4539f.getSource();
            pa.g gVar = source instanceof pa.g ? (pa.g) source : null;
            qa.r rVar = gVar != null ? gVar.f36100b : null;
            if (rVar instanceof qa.t) {
                return new C3394k(((qa.t) rVar).f36433a);
            }
            if (!(rVar instanceof qa.w)) {
                throw new V9.a("Incorrect resolution sequence for Java field " + interfaceC3800OA + " (source = " + rVar + ')');
            }
            Method method = ((qa.w) rVar).f36435a;
            C4053I c4053i = c4539f.f35073x;
            InterfaceC3803S source2 = c4053i != null ? c4053i.getSource() : null;
            pa.g gVar2 = source2 instanceof pa.g ? (pa.g) source2 : null;
            qa.r rVar2 = gVar2 != null ? gVar2.f36100b : null;
            qa.w wVar = rVar2 instanceof qa.w ? (qa.w) rVar2 : null;
            return new C3395l(method, wVar != null ? wVar.f36435a : null);
        }
        C4052H getter = interfaceC3800OA.getGetter();
        Intrinsics.checkNotNull(getter);
        C3393j c3393jA = a(getter);
        C4053I setter = interfaceC3800OA.getSetter();
        return new C3397n(c3393jA, setter != null ? a(setter) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC0702b c(InterfaceC3827v possiblySubstitutedFunction) {
        Method method;
        Intrinsics.checkNotNullParameter(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC3827v interfaceC3827vA = ((InterfaceC3827v) La.e.t(possiblySubstitutedFunction)).a();
        Intrinsics.checkNotNullExpressionValue(interfaceC3827vA, "getOriginal(...)");
        if (!(interfaceC3827vA instanceof Xa.b)) {
            if (interfaceC3827vA instanceof C4538e) {
                InterfaceC3803S source = ((C4538e) interfaceC3827vA).getSource();
                pa.g gVar = source instanceof pa.g ? (pa.g) source : null;
                qa.r rVar = gVar != null ? gVar.f36100b : null;
                qa.w wVar = rVar instanceof qa.w ? (qa.w) rVar : null;
                if (wVar != null && (method = wVar.f36435a) != null) {
                    return new C3391h(method);
                }
                throw new V9.a("Incorrect resolution sequence for Java method " + interfaceC3827vA);
            }
            if (interfaceC3827vA instanceof C4535b) {
                InterfaceC3803S source2 = ((C4535b) interfaceC3827vA).getSource();
                pa.g gVar2 = source2 instanceof pa.g ? (pa.g) source2 : null;
                Object obj = gVar2 != null ? gVar2.f36100b : null;
                if (obj instanceof qa.q) {
                    return new C3390g(((qa.q) obj).f36431a);
                }
                if (obj instanceof qa.n) {
                    qa.n nVar = (qa.n) obj;
                    if (nVar.f36427a.isAnnotation()) {
                        return new C3389f(nVar.f36427a);
                    }
                }
                throw new V9.a("Incorrect resolution sequence for Java constructor " + interfaceC3827vA + " (" + obj + ')');
            }
            if (interfaceC3827vA == 0) {
                y6.u0.a(28);
                throw null;
            }
            AbstractC4074l abstractC4074l = (AbstractC4074l) interfaceC3827vA;
            if ((abstractC4074l.getName().equals(ha.p.f32917c) && y6.u0.w(interfaceC3827vA)) || ((abstractC4074l.getName().equals(ha.p.f32915a) && y6.u0.w(interfaceC3827vA)) || (Intrinsics.areEqual(abstractC4074l.getName(), C3713a.f33444e) && interfaceC3827vA.w().isEmpty()))) {
                return a(interfaceC3827vA);
            }
            throw new V9.a("Unknown origin of " + interfaceC3827vA + " (" + interfaceC3827vA.getClass() + ')');
        }
        Xa.n nVar2 = (Xa.n) interfaceC3827vA;
        AbstractC0495b abstractC0495bT = nVar2.T();
        if (abstractC0495bT instanceof C0401y) {
            C0500g c0500g = Ha.h.f3865a;
            Ha.e eVarC = Ha.h.c((C0401y) abstractC0495bT, nVar2.x(), nVar2.u());
            if (eVarC != null) {
                return new C3393j(eVarC);
            }
        }
        if (abstractC0495bT instanceof C0389l) {
            C0500g c0500g2 = Ha.h.f3865a;
            Ha.e eVarA = Ha.h.a((C0389l) abstractC0495bT, nVar2.x(), nVar2.u());
            if (eVarA != null) {
                InterfaceC3817l interfaceC3817lD = possiblySubstitutedFunction.d();
                Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
                if (La.i.b(interfaceC3817lD)) {
                    return new C3393j(eVarA);
                }
                InterfaceC3817l interfaceC3817lD2 = possiblySubstitutedFunction.d();
                Intrinsics.checkNotNullExpressionValue(interfaceC3817lD2, "getContainingDeclaration(...)");
                if (!La.i.d(interfaceC3817lD2)) {
                    return new C3392i(eVarA);
                }
                InterfaceC3816k interfaceC3816k = (InterfaceC3816k) possiblySubstitutedFunction;
                boolean zQ = interfaceC3816k.Q();
                String name = eVarA.f3856c;
                String str = eVarA.f3857d;
                if (zQ) {
                    if (!Intrinsics.areEqual(name, "constructor-impl") || !mb.u.H(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                } else {
                    if (!Intrinsics.areEqual(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                    InterfaceC3811f interfaceC3811fR = interfaceC3816k.R();
                    Intrinsics.checkNotNullExpressionValue(interfaceC3811fR, "getConstructedClass(...)");
                    Intrinsics.checkNotNullParameter(interfaceC3811fR, "<this>");
                    Ia.b bVarF = Pa.e.f(interfaceC3811fR);
                    Intrinsics.checkNotNull(bVarF);
                    String strB = Ha.b.b(bVarF.b());
                    if (mb.u.H(str, ")V", false)) {
                        String desc = mb.u.Y(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + strB;
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(desc, "desc");
                        eVarA = new Ha.e(name, desc);
                    } else if (!mb.u.H(str, strB, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                }
                return new C3393j(eVarA);
            }
        }
        return a(interfaceC3827vA);
    }
}
