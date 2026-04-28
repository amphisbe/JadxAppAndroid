package Xa;

import Da.C0401y;
import Da.G;
import Da.T;
import J9.A;
import Ja.AbstractC0495b;
import K9.F;
import ba.z;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final /* synthetic */ z[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(r.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(r.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f8544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f8545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.e f8546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.e f8547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.j f8548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ya.i f8549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ya.i f8550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s f8551i;

    public r(s sVar, List functionList, List propertyList, List typeAliasList) {
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        this.f8551i = sVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : functionList) {
            Ia.f fVarQ = com.bumptech.glide.e.q((Fa.f) sVar.f8553b.f1489b, ((C0401y) ((AbstractC0495b) obj)).f2013f);
            Object arrayList = linkedHashMap.get(fVarQ);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fVarQ, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f8543a = c(linkedHashMap);
        s sVar2 = this.f8551i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : propertyList) {
            Ia.f fVarQ2 = com.bumptech.glide.e.q((Fa.f) sVar2.f8553b.f1489b, ((G) ((AbstractC0495b) obj2)).f1599f);
            Object arrayList2 = linkedHashMap2.get(fVarQ2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(fVarQ2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.f8544b = c(linkedHashMap2);
        ((Va.j) this.f8551i.f8553b.f1488a).f7997c.getClass();
        s sVar3 = this.f8551i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : typeAliasList) {
            Ia.f fVarQ3 = com.bumptech.glide.e.q((Fa.f) sVar3.f8553b.f1489b, ((T) ((AbstractC0495b) obj3)).f1705e);
            Object arrayList3 = linkedHashMap3.get(fVarQ3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(fVarQ3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.f8545c = c(linkedHashMap3);
        this.f8546d = ((Ya.l) ((Va.j) this.f8551i.f8553b.f1488a).f7995a).b(new o(this, 0));
        this.f8547e = ((Ya.l) ((Va.j) this.f8551i.f8553b.f1488a).f7995a).b(new o(this, 1));
        this.f8548f = ((Ya.l) ((Va.j) this.f8551i.f8553b.f1488a).f7995a).c(new o(this, 2));
        s sVar4 = this.f8551i;
        Ya.o oVar = ((Va.j) sVar4.f8553b.f1488a).f7995a;
        p pVar = new p(this, sVar4, 0);
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        this.f8549g = new Ya.i(lVar, pVar);
        s sVar5 = this.f8551i;
        Ya.o oVar2 = ((Va.j) sVar5.f8553b.f1488a).f7995a;
        p pVar2 = new p(this, sVar5, 1);
        Ya.l lVar2 = (Ya.l) oVar2;
        lVar2.getClass();
        this.f8550h = new Ya.i(lVar2, pVar2);
    }

    public static LinkedHashMap c(LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(F.A(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<AbstractC0495b> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(K9.q.k0(iterable, 10));
            for (AbstractC0495b abstractC0495b : iterable) {
                int iA = abstractC0495b.a();
                int iH = A0.x.h(iA) + iA;
                if (iH > 4096) {
                    iH = 4096;
                }
                A0.x xVarN = A0.x.n(byteArrayOutputStream, iH);
                xVarN.B(iA);
                abstractC0495b.d(xVarN);
                xVarN.l();
                arrayList.add(A.f4453a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }

    public final Collection a(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !((Set) U8.b.v(this.f8549g, j[0])).contains(name) ? K9.w.f4882a : (Collection) this.f8546d.invoke(name);
    }

    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !((Set) U8.b.v(this.f8550h, j[1])).contains(name) ? K9.w.f4882a : (Collection) this.f8547e.invoke(name);
    }
}
