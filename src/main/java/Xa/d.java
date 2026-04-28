package Xa;

import Da.C0387j;
import Da.C0389l;
import Da.Q;
import Va.D;
import Za.B;
import a5.AbstractC0702b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3788C;
import ka.C3821p;
import ka.C3828w;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.EnumC3812g;
import ka.InterfaceC3792G;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import na.C4061Q;
import na.C4070h;
import sa.EnumC4419c;
import w1.AbstractC4549a;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f8500b;

    public /* synthetic */ d(k kVar, int i7) {
        this.f8499a = i7;
        this.f8500b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.util.ArrayList] */
    @Override // W9.a
    public final Object invoke() {
        Object next;
        C3821p c3821p;
        Object c3828w;
        db.e eVar;
        ?? arrayList;
        k this$0 = this.f8500b;
        switch (this.f8499a) {
            case 0:
                k this$02 = this.f8500b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (!this$02.k.a()) {
                    List list = this$02.f8513e.f1905p;
                    Intrinsics.checkNotNullExpressionValue(list, "getConstructorList(...)");
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (!Fa.e.f3061n.c(((C0389l) next).f1923d).booleanValue()) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    C0389l c0389l = (C0389l) next;
                    return c0389l != null ? ((Va.t) this$02.f8518l.f1496i).d(c0389l, true) : null;
                }
                La.d dVar = new La.d(this$02, null, C3860g.f34179a, true, EnumC3808c.f33990a, InterfaceC3803S.f33984a);
                List listEmptyList = Collections.emptyList();
                int i7 = La.e.f5410a;
                EnumC3812g enumC3812g = EnumC3812g.f34004c;
                EnumC3812g enumC3812g2 = this$02.k;
                if (enumC3812g2 == enumC3812g || enumC3812g2.a()) {
                    c3821p = AbstractC3822q.f34017a;
                    if (c3821p == null) {
                        La.e.a(49);
                        throw null;
                    }
                } else if (La.e.q(this$02)) {
                    c3821p = AbstractC3822q.f34017a;
                    if (c3821p == null) {
                        La.e.a(51);
                        throw null;
                    }
                } else if (La.e.k(this$02)) {
                    c3821p = AbstractC3822q.j;
                    if (c3821p == null) {
                        La.e.a(52);
                        throw null;
                    }
                } else {
                    c3821p = AbstractC3822q.f34021e;
                    if (c3821p == null) {
                        La.e.a(53);
                        throw null;
                    }
                }
                dVar.T0(listEmptyList, c3821p);
                dVar.f35159g = this$02.f();
                return dVar;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List list2 = this$0.f8513e.f1905p;
                Intrinsics.checkNotNullExpressionValue(list2, "getConstructorList(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (AbstractC4549a.r(Fa.e.f3061n, ((C0389l) obj).f1923d, "get(...)")) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(K9.q.k0(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    D6.e eVar2 = this$0.f8518l;
                    if (!zHasNext) {
                        return K9.t.Q0(((Va.j) eVar2.f1488a).f8006n.b(this$0), K9.t.Q0(K9.p.g0(this$0.t()), arrayList3));
                    }
                    C0389l c0389l2 = (C0389l) it2.next();
                    Va.t tVar = (Va.t) eVar2.f1496i;
                    Intrinsics.checkNotNull(c0389l2);
                    arrayList3.add(tVar.d(c0389l2, false));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C0387j c0387j = this$0.f8513e;
                if (!((c0387j.f1894c & 4) == 4)) {
                    return null;
                }
                InterfaceC3814i interfaceC3814iG = this$0.b0().g(com.bumptech.glide.e.q((Fa.f) this$0.f8518l.f1489b, c0387j.f1897f), EnumC4419c.f37293g);
                if (interfaceC3814iG instanceof InterfaceC3811f) {
                    return (InterfaceC3811f) interfaceC3814iG;
                }
                return null;
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                EnumC3786A enumC3786A = EnumC3786A.f33963c;
                K9.w wVar = K9.w.f4882a;
                EnumC3786A enumC3786A2 = this$0.f8517i;
                if (enumC3786A2 != enumC3786A) {
                    return wVar;
                }
                List<Integer> list3 = this$0.f8513e.f1910u;
                Intrinsics.checkNotNull(list3);
                if (list3.isEmpty()) {
                    Intrinsics.checkNotNullParameter(this$0, "sealedClass");
                    if (enumC3786A2 != enumC3786A) {
                        return wVar;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    InterfaceC3817l interfaceC3817l = this$0.f8523q;
                    if (interfaceC3817l instanceof InterfaceC3792G) {
                        AbstractC4550a.g(this$0, linkedHashSet, ((InterfaceC3792G) interfaceC3817l).v(), false);
                    }
                    Sa.o oVarH = this$0.H();
                    Intrinsics.checkNotNullExpressionValue(oVarH, "getUnsubstitutedInnerClassesScope(...)");
                    AbstractC4550a.g(this$0, linkedHashSet, oVarH, true);
                    return K9.t.Y0(new La.j(1), linkedHashSet);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Integer num : list3) {
                    D6.e eVar3 = this$0.f8518l;
                    Va.j jVar = (Va.j) eVar3.f1488a;
                    Intrinsics.checkNotNull(num);
                    InterfaceC3811f interfaceC3811fB = jVar.b(com.bumptech.glide.e.o((Fa.f) eVar3.f1489b, num.intValue()));
                    if (interfaceC3811fB != null) {
                        arrayList4.add(interfaceC3811fB);
                    }
                }
                return arrayList4;
            case 4:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!this$0.isInline() && !this$0.isValue()) {
                    return null;
                }
                D6.e eVar4 = this$0.f8518l;
                Fa.f nameResolver = (Fa.f) eVar4.f1489b;
                j typeDeserializer = new j(1, (D) eVar4.f1495h);
                Wa.b typeOfPublicProperty = new Wa.b(1, this$0, 1);
                C0387j c0387j2 = this$0.f8513e;
                Intrinsics.checkNotNullParameter(c0387j2, "<this>");
                Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
                Fa.g typeTable = (Fa.g) eVar4.f1491d;
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
                Intrinsics.checkNotNullParameter(typeOfPublicProperty, "typeOfPublicProperty");
                if (c0387j2.f1915z.size() > 0) {
                    List list4 = c0387j2.f1915z;
                    Intrinsics.checkNotNullExpressionValue(list4, "getMultiFieldValueClassUnderlyingNameList(...)");
                    List<Integer> list5 = list4;
                    ArrayList arrayList5 = new ArrayList(K9.q.k0(list5, 10));
                    for (Integer num2 : list5) {
                        Intrinsics.checkNotNull(num2);
                        arrayList5.add(com.bumptech.glide.e.q(nameResolver, num2.intValue()));
                    }
                    J9.j jVar2 = new J9.j(Integer.valueOf(c0387j2.f1887C.size()), Integer.valueOf(c0387j2.f1886B.size()));
                    if (Intrinsics.areEqual(jVar2, new J9.j(Integer.valueOf(arrayList5.size()), 0))) {
                        List list6 = c0387j2.f1887C;
                        Intrinsics.checkNotNullExpressionValue(list6, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                        List<Integer> list7 = list6;
                        arrayList = new ArrayList(K9.q.k0(list7, 10));
                        for (Integer num3 : list7) {
                            Intrinsics.checkNotNull(num3);
                            arrayList.add(typeTable.a(num3.intValue()));
                        }
                    } else {
                        if (!Intrinsics.areEqual(jVar2, new J9.j(0, Integer.valueOf(arrayList5.size())))) {
                            throw new IllegalStateException(("class " + com.bumptech.glide.e.q(nameResolver, c0387j2.f1896e) + " has illegal multi-field value class representation").toString());
                        }
                        arrayList = c0387j2.f1886B;
                    }
                    Intrinsics.checkNotNull(arrayList);
                    Iterable iterable = (Iterable) arrayList;
                    ArrayList arrayList6 = new ArrayList(K9.q.k0(iterable, 10));
                    Iterator it3 = iterable.iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(typeDeserializer.invoke(it3.next()));
                    }
                    c3828w = new C3788C(K9.t.i1(arrayList5, arrayList6));
                } else if ((c0387j2.f1894c & 8) == 8) {
                    Ia.f fVarQ = com.bumptech.glide.e.q(nameResolver, c0387j2.f1912w);
                    Intrinsics.checkNotNullParameter(c0387j2, "<this>");
                    Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                    int i9 = c0387j2.f1894c;
                    Q qA = (i9 & 16) == 16 ? c0387j2.f1913x : (i9 & 32) == 32 ? typeTable.a(c0387j2.f1914y) : null;
                    if ((qA == null || (eVar = (db.e) typeDeserializer.invoke(qA)) == null) && (eVar = (db.e) typeOfPublicProperty.invoke(fVarQ)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + com.bumptech.glide.e.q(nameResolver, c0387j2.f1896e) + " with property " + fVarQ).toString());
                    }
                    c3828w = new C3828w(fVarQ, eVar);
                } else {
                    c3828w = null;
                }
                if (c3828w != null) {
                    return c3828w;
                }
                if (this$0.f8514f.a(1, 5, 1)) {
                    return null;
                }
                C4070h c4070hT = this$0.t();
                if (c4070hT == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + this$0).toString());
                }
                List listW = c4070hT.w();
                Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                Ia.f name = ((C4061Q) K9.t.C0(listW)).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                B bC0 = this$0.c0(name);
                if (bC0 != null) {
                    return new C3828w(name, bC0);
                }
                throw new IllegalStateException(("Value class has no underlying property: " + this$0).toString());
            case 5:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return K9.t.c1(((Va.j) this$0.f8518l.f1488a).f7999e.z0(this$0.f8529w));
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return AbstractC0702b.j(this$0);
        }
    }
}
