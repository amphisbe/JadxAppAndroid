package La;

import F0.C0455b;
import K9.t;
import Za.P;
import ab.C0716f;
import ab.InterfaceC0713c;
import java.util.Collection;
import ka.EnumC3808c;
import ka.InterfaceC3792G;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3831z;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC0713c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5409a = new c();

    public static /* synthetic */ void b(int i7) {
        Object[] objArr = new Object[3];
        if (i7 != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static InterfaceC3803S f(InterfaceC3807b interfaceC3807b) {
        while (interfaceC3807b instanceof InterfaceC3809d) {
            InterfaceC3809d interfaceC3809d = (InterfaceC3809d) interfaceC3807b;
            if (interfaceC3809d.getKind() != EnumC3808c.f33991b) {
                break;
            }
            Collection collectionE = interfaceC3809d.e();
            Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
            interfaceC3807b = (InterfaceC3809d) t.U0(collectionE);
            if (interfaceC3807b == null) {
                return null;
            }
        }
        return interfaceC3807b.getSource();
    }

    @Override // ab.InterfaceC0713c
    public boolean a(P p7, P p10) {
        if (p7 == null) {
            b(0);
            throw null;
        }
        if (p10 != null) {
            return p7.equals(p10);
        }
        b(1);
        throw null;
    }

    public boolean c(InterfaceC3817l interfaceC3817l, InterfaceC3817l interfaceC3817l2, boolean z3, boolean z7) {
        if ((interfaceC3817l instanceof InterfaceC3811f) && (interfaceC3817l2 instanceof InterfaceC3811f)) {
            return Intrinsics.areEqual(((InterfaceC3811f) interfaceC3817l).l(), ((InterfaceC3811f) interfaceC3817l2).l());
        }
        if ((interfaceC3817l instanceof W) && (interfaceC3817l2 instanceof W)) {
            return d((W) interfaceC3817l, (W) interfaceC3817l2, z3, a.f5404b);
        }
        if (!(interfaceC3817l instanceof InterfaceC3807b) || !(interfaceC3817l2 instanceof InterfaceC3807b)) {
            return ((interfaceC3817l instanceof InterfaceC3792G) && (interfaceC3817l2 instanceof InterfaceC3792G)) ? Intrinsics.areEqual(((AbstractC4046B) ((InterfaceC3792G) interfaceC3817l)).f35045e, ((AbstractC4046B) ((InterfaceC3792G) interfaceC3817l2)).f35045e) : Intrinsics.areEqual(interfaceC3817l, interfaceC3817l2);
        }
        InterfaceC3807b a3 = (InterfaceC3807b) interfaceC3817l;
        InterfaceC3807b b8 = (InterfaceC3807b) interfaceC3817l2;
        C0716f kotlinTypeRefiner = C0716f.f9138a;
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        boolean z10 = true;
        if (!Intrinsics.areEqual(a3, b8)) {
            if (!Intrinsics.areEqual(a3.getName(), b8.getName()) || ((z7 && (a3 instanceof InterfaceC3831z) && (b8 instanceof InterfaceC3831z) && ((InterfaceC3831z) a3).W() != ((InterfaceC3831z) b8).W()) || ((Intrinsics.areEqual(a3.d(), b8.d()) && (!z3 || !Intrinsics.areEqual(f(a3), f(b8)))) || e.o(a3) || e.o(b8) || !e(a3, b8, a.f5405c, z3)))) {
                return false;
            }
            n nVar = new n(new C0455b(a3, b8, z3));
            Intrinsics.checkNotNullExpressionValue(nVar, "create(...)");
            l lVarB = nVar.m(a3, b8, null, true).b();
            l lVar = l.f5423a;
            if (lVarB != lVar || nVar.m(b8, a3, null, true).b() != lVar) {
                z10 = false;
            }
        }
        return z10;
    }

    public boolean d(W a3, W b8, boolean z3, W9.p equivalentCallables) {
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        Intrinsics.checkNotNullParameter(equivalentCallables, "equivalentCallables");
        if (Intrinsics.areEqual(a3, b8)) {
            return true;
        }
        return !Intrinsics.areEqual(a3.d(), b8.d()) && e(a3, b8, equivalentCallables, z3) && a3.getIndex() == b8.getIndex();
    }

    public boolean e(InterfaceC3817l interfaceC3817l, InterfaceC3817l interfaceC3817l2, W9.p pVar, boolean z3) {
        InterfaceC3817l interfaceC3817lD = interfaceC3817l.d();
        InterfaceC3817l interfaceC3817lD2 = interfaceC3817l2.d();
        return ((interfaceC3817lD instanceof InterfaceC3809d) || (interfaceC3817lD2 instanceof InterfaceC3809d)) ? ((Boolean) pVar.invoke(interfaceC3817lD, interfaceC3817lD2)).booleanValue() : c(interfaceC3817lD, interfaceC3817lD2, z3, true);
    }
}
