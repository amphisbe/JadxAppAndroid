package Va;

import Da.C0389l;
import Da.C0401y;
import Da.EnumC0402z;
import Da.G;
import Da.Q;
import Da.Z;
import Da.f0;
import Ja.AbstractC0504k;
import K9.F;
import Za.AbstractC0685y;
import java.util.ArrayList;
import java.util.List;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3792G;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4046B;
import na.C4061Q;
import na.C4082t;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.e f8044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qc.c f8045b;

    public t(D6.e c5) {
        Intrinsics.checkNotNullParameter(c5, "c");
        this.f8044a = c5;
        j jVar = (j) c5.f1488a;
        this.f8045b = new qc.c(jVar.f7996b, jVar.f8004l);
    }

    public final C1.E a(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l instanceof InterfaceC3792G) {
            Ia.c cVar = ((AbstractC4046B) ((InterfaceC3792G) interfaceC3817l)).f35045e;
            D6.e eVar = this.f8044a;
            return new v(cVar, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Ba.h) eVar.f1494g);
        }
        if (interfaceC3817l instanceof Xa.k) {
            return ((Xa.k) interfaceC3817l).f8529w;
        }
        return null;
    }

    public final InterfaceC3861h b(AbstractC0504k abstractC0504k, int i7, EnumC0629a enumC0629a) {
        return !Fa.e.f3052c.c(i7).booleanValue() ? C3860g.f34179a : new Xa.y(((j) this.f8044a.f1488a).f7995a, new q(this, abstractC0504k, enumC0629a, 0));
    }

    public final InterfaceC3861h c(G g10, boolean z3) {
        return !Fa.e.f3052c.c(g10.f1597d).booleanValue() ? C3860g.f34179a : new Xa.y(((j) this.f8044a.f1488a).f7995a, new r(this, z3, g10));
    }

    public final Xa.c d(C0389l proto, boolean z3) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        D6.e eVar = this.f8044a;
        InterfaceC3817l interfaceC3817l = (InterfaceC3817l) eVar.f1490c;
        Intrinsics.checkNotNull(interfaceC3817l, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3817l;
        int i7 = proto.f1923d;
        EnumC0629a enumC0629a = EnumC0629a.f7979a;
        Xa.c cVar = new Xa.c(interfaceC3811f, null, b(proto, i7, enumC0629a), z3, EnumC3808c.f33990a, proto, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Fa.h) eVar.f1492e, (Ba.h) eVar.f1494g, null);
        D6.e eVarA = eVar.a(cVar, K9.w.f4882a, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Fa.h) eVar.f1492e, (Fa.a) eVar.f1493f);
        List list = proto.f1924e;
        Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
        cVar.T0(((t) eVarA.f1496i).g(list, proto, enumC0629a), com.facebook.appevents.g.m((f0) Fa.e.f3053d.c(proto.f1923d)));
        cVar.P0(interfaceC3811f.f());
        cVar.f35168r = interfaceC3811f.W();
        cVar.f35172v = !Fa.e.f3062o.c(proto.f1923d).booleanValue();
        return cVar;
    }

    public final Xa.v e(C0401y proto) {
        int i7;
        AbstractC0685y abstractC0685yG;
        Intrinsics.checkNotNullParameter(proto, "proto");
        if ((proto.f2010c & 1) == 1) {
            i7 = proto.f2011d;
        } else {
            int i9 = proto.f2012e;
            i7 = ((i9 >> 8) << 6) + (i9 & 63);
        }
        int i10 = i7;
        EnumC0629a enumC0629a = EnumC0629a.f7979a;
        InterfaceC3861h interfaceC3861hB = b(proto, i10, enumC0629a);
        Intrinsics.checkNotNullParameter(proto, "<this>");
        boolean zN = proto.n();
        C3859f c3859f = C3860g.f34179a;
        D6.e eVar = this.f8044a;
        InterfaceC3861h aVar = (zN || (proto.f2010c & 64) == 64) ? new Xa.a(((j) eVar.f1488a).f7995a, new q(this, proto, enumC0629a, 1)) : c3859f;
        Ia.c cVarG = Pa.e.g((InterfaceC3817l) eVar.f1490c);
        int i11 = proto.f2013f;
        Fa.f fVar = (Fa.f) eVar.f1489b;
        InterfaceC3861h interfaceC3861h = aVar;
        C3859f c3859f2 = c3859f;
        Xa.v ownerFunction = new Xa.v((InterfaceC3817l) eVar.f1490c, null, interfaceC3861hB, com.bumptech.glide.e.q(fVar, proto.f2013f), com.facebook.appevents.g.y((EnumC0402z) Fa.e.f3063p.c(i10)), proto, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, Intrinsics.areEqual(cVarG.c(com.bumptech.glide.e.q(fVar, i11)), y.f8056a) ? Fa.h.f3076b : (Fa.h) eVar.f1492e, (Ba.h) eVar.f1494g, null);
        List list = proto.f2016i;
        Intrinsics.checkNotNullExpressionValue(list, "getTypeParameterList(...)");
        D6.e eVarA = eVar.a(ownerFunction, list, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Fa.h) eVar.f1492e, (Fa.a) eVar.f1493f);
        Fa.g typeTable = (Fa.g) eVar.f1491d;
        Q qA = P4.f.A(proto, typeTable);
        D typeDeserializer = (D) eVarA.f1495h;
        C4082t c4082tO = (qA == null || (abstractC0685yG = typeDeserializer.g(qA)) == null) ? null : u0.o(ownerFunction, abstractC0685yG, interfaceC3861h);
        InterfaceC3817l interfaceC3817l = (InterfaceC3817l) eVar.f1490c;
        InterfaceC3811f interfaceC3811f = interfaceC3817l instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817l : null;
        C4082t c4082tS0 = interfaceC3811f != null ? interfaceC3811f.s0() : null;
        Intrinsics.checkNotNullParameter(proto, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List list2 = proto.f2017l;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List list3 = proto.f2018m;
            Intrinsics.checkNotNullExpressionValue(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(K9.q.k0(list4, 10));
            for (Integer num : list4) {
                Intrinsics.checkNotNull(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i12 = 0;
        for (Object obj : list2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                K9.p.j0();
                throw null;
            }
            C3859f c3859f3 = c3859f2;
            C4082t c4082tI = u0.i(ownerFunction, typeDeserializer.g((Q) obj), null, c3859f3, i12);
            if (c4082tI != null) {
                arrayList2.add(c4082tI);
            }
            i12 = i13;
            c3859f2 = c3859f3;
        }
        List listB = typeDeserializer.b();
        List list5 = proto.f2020o;
        Intrinsics.checkNotNullExpressionValue(list5, "getValueParameterList(...)");
        List listG = ((t) eVarA.f1496i).g(list5, proto, enumC0629a);
        AbstractC0685y abstractC0685yG2 = typeDeserializer.g(P4.f.C(proto, typeTable));
        EnumC3786A enumC3786AF = k.f((Da.A) Fa.e.f3054e.c(i10));
        C3821p c3821pM = com.facebook.appevents.g.m((f0) Fa.e.f3053d.c(i10));
        F.x();
        ownerFunction.T0(c4082tO, c4082tS0, arrayList2, listB, listG, abstractC0685yG2, enumC3786AF, c3821pM, K9.x.f4883a);
        ownerFunction.f35163m = Fa.e.f3064q.c(i10).booleanValue();
        ownerFunction.f35164n = Fa.e.f3065r.c(i10).booleanValue();
        ownerFunction.f35165o = Fa.e.f3068u.c(i10).booleanValue();
        ownerFunction.f35166p = Fa.e.f3066s.c(i10).booleanValue();
        ownerFunction.f35167q = Fa.e.f3067t.c(i10).booleanValue();
        ownerFunction.f35171u = Fa.e.f3069v.c(i10).booleanValue();
        ownerFunction.f35168r = Fa.e.f3070w.c(i10).booleanValue();
        ownerFunction.f35172v = !Fa.e.f3071x.c(i10).booleanValue();
        ((j) eVar.f1488a).f8005m.getClass();
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(ownerFunction, "ownerFunction");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
        return ownerFunction;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Xa.u f(Da.G r35) {
        /*
            Method dump skipped, instruction units count: 965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Va.t.f(Da.G):Xa.u");
    }

    public final List g(List list, AbstractC0504k abstractC0504k, EnumC0629a enumC0629a) {
        D6.e eVar = this.f8044a;
        InterfaceC3817l interfaceC3817l = (InterfaceC3817l) eVar.f1490c;
        Intrinsics.checkNotNull(interfaceC3817l, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC3807b interfaceC3807b = (InterfaceC3807b) interfaceC3817l;
        InterfaceC3817l interfaceC3817lD = interfaceC3807b.d();
        Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
        C1.E eA = a(interfaceC3817lD);
        List list2 = list;
        ArrayList arrayList = new ArrayList(K9.q.k0(list2, 10));
        int i7 = 0;
        for (Object obj : list2) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            Z z3 = (Z) obj;
            int i10 = (z3.f1752c & 1) == 1 ? z3.f1753d : 0;
            InterfaceC3861h yVar = (eA == null || !Fa.e.f3052c.c(i10).booleanValue()) ? C3860g.f34179a : new Xa.y(((j) eVar.f1488a).f7995a, new s(this, eA, abstractC0504k, enumC0629a, i7, z3));
            Ia.f fVarQ = com.bumptech.glide.e.q((Fa.f) eVar.f1489b, z3.f1754e);
            Fa.g typeTable = (Fa.g) eVar.f1491d;
            Q qN = P4.f.N(z3, typeTable);
            D d9 = (D) eVar.f1495h;
            AbstractC0685y abstractC0685yG = d9.g(qN);
            boolean zR = AbstractC4549a.r(Fa.e.H, i10, "get(...)");
            boolean zR2 = AbstractC4549a.r(Fa.e.f3044I, i10, "get(...)");
            Boolean boolC = Fa.e.f3045J.c(i10);
            Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
            boolean zBooleanValue = boolC.booleanValue();
            Intrinsics.checkNotNullParameter(z3, "<this>");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            int i11 = z3.f1752c;
            Q qA = (i11 & 16) == 16 ? z3.f1757h : (i11 & 32) == 32 ? typeTable.a(z3.f1758i) : null;
            AbstractC0685y abstractC0685yG2 = qA != null ? d9.g(qA) : null;
            C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new C4061Q(interfaceC3807b, null, i7, yVar, fVarQ, abstractC0685yG, zR, zR2, zBooleanValue, abstractC0685yG2, NO_SOURCE));
            arrayList = arrayList2;
            i7 = i9;
        }
        return K9.t.c1(arrayList);
    }
}
