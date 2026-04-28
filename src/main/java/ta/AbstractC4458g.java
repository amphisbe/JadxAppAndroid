package ta;

import com.unity3d.ads.metadata.MediationMetaData;
import ja.C3716d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ta.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4458g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f37573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f37574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f37575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f37576d;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, java.util.Map] */
    static {
        Ia.e eVar = ha.o.j;
        Ia.c cVarG = eVar.b(Ia.f.e("name")).g();
        Intrinsics.checkNotNullExpressionValue(cVarG, "toSafe(...)");
        J9.j jVar = new J9.j(cVarG, ha.p.f32918d);
        Ia.c cVarG2 = eVar.b(Ia.f.e(MediationMetaData.KEY_ORDINAL)).g();
        Intrinsics.checkNotNullExpressionValue(cVarG2, "toSafe(...)");
        J9.j jVar2 = new J9.j(cVarG2, Ia.f.e(MediationMetaData.KEY_ORDINAL));
        J9.j jVar3 = new J9.j(fc.a.b(ha.o.f32864C, "size"), Ia.f.e("size"));
        Ia.c cVar = ha.o.f32868G;
        J9.j jVar4 = new J9.j(fc.a.b(cVar, "size"), Ia.f.e("size"));
        Ia.c cVarG3 = ha.o.f32895e.b(Ia.f.e("length")).g();
        Intrinsics.checkNotNullExpressionValue(cVarG3, "toSafe(...)");
        Map mapC = K9.F.C(jVar, jVar2, jVar3, jVar4, new J9.j(cVarG3, Ia.f.e("length")), new J9.j(fc.a.b(cVar, "keys"), Ia.f.e("keySet")), new J9.j(fc.a.b(cVar, "values"), Ia.f.e("values")), new J9.j(fc.a.b(cVar, "entries"), Ia.f.e("entrySet")));
        f37573a = mapC;
        Set<Map.Entry> setEntrySet = mapC.entrySet();
        ArrayList<J9.j> arrayList = new ArrayList(K9.q.k0(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new J9.j(((Ia.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (J9.j jVar5 : arrayList) {
            Ia.f fVar = (Ia.f) jVar5.f4472b;
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((Ia.f) jVar5.f4471a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(K9.F.A(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), K9.t.w0((Iterable) entry2.getValue()));
        }
        f37574b = linkedHashMap2;
        ?? r02 = f37573a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r02.entrySet()) {
            String str = C3716d.f33449a;
            Ia.e eVarI = ((Ia.c) entry3.getKey()).e().i();
            Intrinsics.checkNotNullExpressionValue(eVarI, "toUnsafe(...)");
            Ia.b bVarF = C3716d.f(eVarI);
            Intrinsics.checkNotNull(bVarF);
            linkedHashSet.add(bVarF.a().c((Ia.f) entry3.getValue()));
        }
        Set setKeySet = f37573a.keySet();
        f37575c = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(K9.q.k0(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Ia.c) it.next()).f());
        }
        f37576d = K9.t.g1(arrayList3);
    }
}
