package ta;

import K9.AbstractC0528l;
import K9.K;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f37535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f37536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f37537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f37538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f37539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f37540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4450D f37541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f37542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f37543i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Object, java.util.Map] */
    static {
        String[] elements = {"containsAll", "removeAll", "retainAll"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set<String> setH0 = AbstractC0528l.H0(elements);
        ArrayList arrayList = new ArrayList(K9.q.k0(setH0, 10));
        for (String str : setH0) {
            String strC = Qa.c.BOOLEAN.c();
            Intrinsics.checkNotNullExpressionValue(strC, "getDesc(...)");
            arrayList.add(n.a("java/util/Collection", str, "Ljava/util/Collection;", strC));
        }
        f37535a = arrayList;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C4450D) it.next()).f37524e);
        }
        f37536b = arrayList2;
        ArrayList arrayList3 = f37535a;
        ArrayList arrayList4 = new ArrayList(K9.q.k0(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C4450D) it2.next()).f37521b.b());
        }
        String strJ = Ba.g.j("Collection");
        Qa.c cVar = Qa.c.BOOLEAN;
        String strC2 = cVar.c();
        Intrinsics.checkNotNullExpressionValue(strC2, "getDesc(...)");
        C4450D c4450dA = n.a(strJ, "contains", "Ljava/lang/Object;", strC2);
        G g10 = G.f37531d;
        J9.j jVar = new J9.j(c4450dA, g10);
        String strJ2 = Ba.g.j("Collection");
        String strC3 = cVar.c();
        Intrinsics.checkNotNullExpressionValue(strC3, "getDesc(...)");
        J9.j jVar2 = new J9.j(n.a(strJ2, "remove", "Ljava/lang/Object;", strC3), g10);
        String strJ3 = Ba.g.j("Map");
        String strC4 = cVar.c();
        Intrinsics.checkNotNullExpressionValue(strC4, "getDesc(...)");
        J9.j jVar3 = new J9.j(n.a(strJ3, "containsKey", "Ljava/lang/Object;", strC4), g10);
        String strJ4 = Ba.g.j("Map");
        String strC5 = cVar.c();
        Intrinsics.checkNotNullExpressionValue(strC5, "getDesc(...)");
        J9.j jVar4 = new J9.j(n.a(strJ4, "containsValue", "Ljava/lang/Object;", strC5), g10);
        String strJ5 = Ba.g.j("Map");
        String strC6 = cVar.c();
        Intrinsics.checkNotNullExpressionValue(strC6, "getDesc(...)");
        J9.j jVar5 = new J9.j(n.a(strJ5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strC6), g10);
        J9.j jVar6 = new J9.j(n.a(Ba.g.j("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), G.f37532e);
        C4450D c4450dA2 = n.a(Ba.g.j("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        G g11 = G.f37529b;
        J9.j jVar7 = new J9.j(c4450dA2, g11);
        J9.j jVar8 = new J9.j(n.a(Ba.g.j("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), g11);
        String strJ6 = Ba.g.j("List");
        Qa.c cVar2 = Qa.c.INT;
        String strC7 = cVar2.c();
        Intrinsics.checkNotNullExpressionValue(strC7, "getDesc(...)");
        C4450D c4450dA3 = n.a(strJ6, "indexOf", "Ljava/lang/Object;", strC7);
        G g12 = G.f37530c;
        J9.j jVar9 = new J9.j(c4450dA3, g12);
        String strJ7 = Ba.g.j("List");
        String strC8 = cVar2.c();
        Intrinsics.checkNotNullExpressionValue(strC8, "getDesc(...)");
        Map mapC = K9.F.C(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, new J9.j(n.a(strJ7, "lastIndexOf", "Ljava/lang/Object;", strC8), g12));
        f37537c = mapC;
        LinkedHashMap linkedHashMap = new LinkedHashMap(K9.F.A(mapC.size()));
        for (Map.Entry entry : mapC.entrySet()) {
            linkedHashMap.put(((C4450D) entry.getKey()).f37524e, entry.getValue());
        }
        f37538d = linkedHashMap;
        LinkedHashSet linkedHashSetE = K.E(f37537c.keySet(), f37535a);
        ArrayList arrayList5 = new ArrayList(K9.q.k0(linkedHashSetE, 10));
        Iterator it3 = linkedHashSetE.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((C4450D) it3.next()).f37521b);
        }
        f37539e = K9.t.g1(arrayList5);
        ArrayList arrayList6 = new ArrayList(K9.q.k0(linkedHashSetE, 10));
        Iterator it4 = linkedHashSetE.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((C4450D) it4.next()).f37524e);
        }
        f37540f = K9.t.g1(arrayList6);
        Qa.c cVar3 = Qa.c.INT;
        String strC9 = cVar3.c();
        Intrinsics.checkNotNullExpressionValue(strC9, "getDesc(...)");
        C4450D c4450dA4 = n.a("java/util/List", "removeAt", strC9, "Ljava/lang/Object;");
        f37541g = c4450dA4;
        String strI = Ba.g.i("Number");
        String strC10 = Qa.c.BYTE.c();
        Intrinsics.checkNotNullExpressionValue(strC10, "getDesc(...)");
        J9.j jVar10 = new J9.j(n.a(strI, "toByte", "", strC10), Ia.f.e("byteValue"));
        String strI2 = Ba.g.i("Number");
        String strC11 = Qa.c.SHORT.c();
        Intrinsics.checkNotNullExpressionValue(strC11, "getDesc(...)");
        J9.j jVar11 = new J9.j(n.a(strI2, "toShort", "", strC11), Ia.f.e("shortValue"));
        String strI3 = Ba.g.i("Number");
        String strC12 = cVar3.c();
        Intrinsics.checkNotNullExpressionValue(strC12, "getDesc(...)");
        J9.j jVar12 = new J9.j(n.a(strI3, "toInt", "", strC12), Ia.f.e("intValue"));
        String strI4 = Ba.g.i("Number");
        String strC13 = Qa.c.LONG.c();
        Intrinsics.checkNotNullExpressionValue(strC13, "getDesc(...)");
        J9.j jVar13 = new J9.j(n.a(strI4, "toLong", "", strC13), Ia.f.e("longValue"));
        String strI5 = Ba.g.i("Number");
        String strC14 = Qa.c.FLOAT.c();
        Intrinsics.checkNotNullExpressionValue(strC14, "getDesc(...)");
        J9.j jVar14 = new J9.j(n.a(strI5, "toFloat", "", strC14), Ia.f.e("floatValue"));
        String strI6 = Ba.g.i("Number");
        String strC15 = Qa.c.DOUBLE.c();
        Intrinsics.checkNotNullExpressionValue(strC15, "getDesc(...)");
        J9.j jVar15 = new J9.j(n.a(strI6, "toDouble", "", strC15), Ia.f.e("doubleValue"));
        J9.j jVar16 = new J9.j(c4450dA4, Ia.f.e("remove"));
        String strI7 = Ba.g.i("CharSequence");
        String strC16 = cVar3.c();
        Intrinsics.checkNotNullExpressionValue(strC16, "getDesc(...)");
        String strC17 = Qa.c.CHAR.c();
        Intrinsics.checkNotNullExpressionValue(strC17, "getDesc(...)");
        Map mapC2 = K9.F.C(jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, new J9.j(n.a(strI7, "get", strC16, strC17), Ia.f.e("charAt")));
        f37542h = mapC2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(K9.F.A(mapC2.size()));
        for (Map.Entry entry2 : mapC2.entrySet()) {
            linkedHashMap2.put(((C4450D) entry2.getKey()).f37524e, entry2.getValue());
        }
        f37543i = linkedHashMap2;
        ?? r02 = f37542h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r02.entrySet()) {
            C4450D c4450d = (C4450D) entry3.getKey();
            Ia.f name = (Ia.f) entry3.getValue();
            String internalName = c4450d.f37520a;
            Intrinsics.checkNotNullParameter(internalName, "classInternalName");
            Intrinsics.checkNotNullParameter(name, "name");
            String parameters = c4450d.f37522c;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String returnType = c4450d.f37523d;
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            Intrinsics.checkNotNullParameter(internalName, "classInternalName");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            String jvmDescriptor = name + '(' + parameters + ')' + returnType;
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(internalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f37542h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((C4450D) it5.next()).f37521b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = f37542h.entrySet();
        ArrayList<J9.j> arrayList7 = new ArrayList(K9.q.k0(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new J9.j(((C4450D) entry4.getKey()).f37521b, entry4.getValue()));
        }
        int iA = K9.F.A(K9.q.k0(arrayList7, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
        for (J9.j jVar17 : arrayList7) {
            linkedHashMap3.put((Ia.f) jVar17.f4472b, (Ia.f) jVar17.f4471a);
        }
        k = linkedHashMap3;
    }
}
