package bb;

import K9.w;
import Sa.o;
import Za.X;
import Za.Z;
import a5.AbstractC0702b;
import ab.C0716f;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3818m;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import na.C4070h;
import na.C4072j;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends C4072j {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        l lVar = l.f11908a;
        e eVar = l.f11909b;
        EnumC3786A enumC3786A = EnumC3786A.f33964d;
        EnumC3812g enumC3812g = EnumC3812g.f34002a;
        List list = w.f4882a;
        C3802Q c3802q = InterfaceC3803S.f33984a;
        super(eVar, name, enumC3786A, enumC3812g, list, Ya.l.f8686e);
        C4070h c4070h = new C4070h(this, null, C3860g.f34179a, true, EnumC3808c.f33990a, c3802q);
        c4070h.T0(list, AbstractC3822q.f34020d);
        Intrinsics.checkNotNullExpressionValue(c4070h, "apply(...)");
        g gVarB = l.b(h.f11865f, c4070h.getName().f4115a, "");
        k kVar = k.f11901v;
        c4070h.f35159g = new i(l.d(kVar, new String[0]), gVarB, kVar, list, false, new String[0]);
        b0(gVarB, AbstractC0702b.A(c4070h), c4070h);
    }

    @Override // na.AbstractC4064b
    /* JADX INFO: renamed from: Z */
    public final InterfaceC3811f b(Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // na.AbstractC4064b, ka.InterfaceC3805U
    public final InterfaceC3818m b(Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // na.AbstractC4064b, na.AbstractC4087y
    public final o i(X typeSubstitution, C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return l.b(h.f11865f, getName().f4115a, typeSubstitution.toString());
    }

    @Override // na.C4072j
    public final String toString() {
        String strB = getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return strB;
    }
}
