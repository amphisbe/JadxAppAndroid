package ta;

import K9.AbstractC0528l;
import Za.AbstractC0685y;
import java.util.List;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;
import na.C4082t;
import va.C4538e;
import ya.C4729f;
import ya.C4731h;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements La.h {
    @Override // La.h
    public La.f a() {
        return La.f.f5412b;
    }

    @Override // La.h
    public La.g b(InterfaceC3807b superDescriptor, InterfaceC3807b subDescriptor, InterfaceC3811f interfaceC3811f) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        boolean z3 = subDescriptor instanceof C4538e;
        La.g gVar = La.g.f5417c;
        if (!z3) {
            return gVar;
        }
        C4538e c4538e = (C4538e) subDescriptor;
        List typeParameters = c4538e.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        if (!typeParameters.isEmpty()) {
            return gVar;
        }
        La.m mVarI = La.n.i(superDescriptor, subDescriptor);
        if ((mVarI != null ? mVarI.b() : null) != null) {
            return gVar;
        }
        List listW = c4538e.w();
        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
        lb.q qVarV = lb.k.V(K9.t.u0(listW), C4452a.f37548f);
        AbstractC0685y abstractC0685y = c4538e.f35159g;
        Intrinsics.checkNotNull(abstractC0685y);
        lb.g gVarX = lb.k.X(qVarV, abstractC0685y);
        C4082t c4082t = c4538e.f35161i;
        List elements = K9.p.g0(c4082t != null ? c4082t.getType() : null);
        Intrinsics.checkNotNullParameter(gVarX, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        lb.i[] elements2 = {gVarX, K9.t.u0(elements)};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        lb.e eVar = new lb.e(lb.k.R(AbstractC0528l.n0(elements2)));
        while (eVar.hasNext()) {
            AbstractC0685y abstractC0685y2 = (AbstractC0685y) eVar.next();
            if (!abstractC0685y2.b0().isEmpty() && !(abstractC0685y2.t0() instanceof C4731h)) {
                return gVar;
            }
        }
        InterfaceC3807b interfaceC3807bBuild = (InterfaceC3807b) superDescriptor.b(new C4729f().c());
        if (interfaceC3807bBuild == null) {
            return gVar;
        }
        if (interfaceC3807bBuild instanceof C4054J) {
            C4054J c4054j = (C4054J) interfaceC3807bBuild;
            List typeParameters2 = c4054j.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
            if (!typeParameters2.isEmpty()) {
                interfaceC3807bBuild = c4054j.p0().k().build();
                Intrinsics.checkNotNull(interfaceC3807bBuild);
            }
        }
        La.l lVarB = La.n.f5431c.n(interfaceC3807bBuild, subDescriptor, false).b();
        Intrinsics.checkNotNullExpressionValue(lVarB, "getResult(...)");
        return i.f37577a[lVarB.ordinal()] == 1 ? La.g.f5415a : gVar;
    }
}
