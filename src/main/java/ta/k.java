package ta;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f37578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f37579b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f37578a = linkedHashMap;
        b(Ia.i.f4143t, a("java.util.ArrayList", "java.util.LinkedList"));
        b(Ia.i.f4144u, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(Ia.i.f4145v, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        Ia.c topLevelFqName = new Ia.c("java.util.function.Function");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        b(new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), a("java.util.function.UnaryOperator"));
        Ia.c topLevelFqName2 = new Ia.c("java.util.function.BiFunction");
        Intrinsics.checkNotNullParameter(topLevelFqName2, "topLevelFqName");
        Ia.c cVarE2 = topLevelFqName2.e();
        b(new Ia.b(cVarE2, com.mbridge.msdk.video.bt.component.e.c(cVarE2, "parent(...)", topLevelFqName2, "shortName(...)")), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new J9.j(((Ia.b) entry.getKey()).a(), ((Ia.b) entry.getValue()).a()));
        }
        f37579b = K9.F.H(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Ia.c topLevelFqName = new Ia.c(str);
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            arrayList.add(new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")));
        }
        return arrayList;
    }

    public static void b(Ia.b bVar, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f37578a.put(obj, bVar);
        }
    }
}
