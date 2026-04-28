package Aa;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f295a = new g(j.f285b, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f298d;

    static {
        j jVar = j.f286c;
        f296b = new g(jVar, false);
        f297c = new g(jVar, true);
        String strI = Ba.g.i("Object");
        String strH = Ba.g.h("Predicate");
        String strH2 = Ba.g.h("Function");
        String strH3 = Ba.g.h("Consumer");
        String strH4 = Ba.g.h("BiFunction");
        String strH5 = Ba.g.h("BiConsumer");
        String strH6 = Ba.g.h("UnaryOperator");
        String strJ = Ba.g.j("stream/Stream");
        String strJ2 = Ba.g.j("Optional");
        s sVar = new s(0);
        new qc.c(sVar, Ba.g.j("Iterator")).h("forEachRemaining", new l(strH3, 0));
        new qc.c(sVar, Ba.g.i("Iterable")).h("spliterator", new p(4));
        qc.c cVar = new qc.c(sVar, Ba.g.j("Collection"));
        cVar.h("removeIf", new l(strH, 13));
        cVar.h("stream", new l(strJ, 14));
        cVar.h("parallelStream", new l(strJ, 15));
        new qc.c(sVar, Ba.g.j("List")).h("replaceAll", new l(strH6, 16));
        qc.c cVar2 = new qc.c(sVar, Ba.g.j("Map"));
        cVar2.h("forEach", new l(strH5, 17));
        cVar2.h("putIfAbsent", new l(strI, 18));
        cVar2.h("replace", new l(strI, 19));
        cVar2.h("replace", new l(strI, 20));
        cVar2.h("replaceAll", new l(strH4, 1));
        cVar2.h("compute", new m(strI, strH4, 0));
        cVar2.h("computeIfAbsent", new m(strI, strH2, 1));
        cVar2.h("computeIfPresent", new m(strI, strH4, 2));
        cVar2.h("merge", new m(strI, strH4, 3));
        qc.c cVar3 = new qc.c(sVar, strJ2);
        cVar3.h("empty", new l(strJ2, 2));
        cVar3.h("of", new m(strI, strJ2, 4));
        cVar3.h("ofNullable", new m(strI, strJ2, 5));
        cVar3.h("get", new l(strI, 3));
        cVar3.h("ifPresent", new l(strH3, 4));
        new qc.c(sVar, Ba.g.i("ref/Reference")).h("get", new l(strI, 5));
        new qc.c(sVar, strH).h("test", new l(strI, 6));
        new qc.c(sVar, Ba.g.h("BiPredicate")).h("test", new l(strI, 7));
        new qc.c(sVar, strH3).h("accept", new l(strI, 8));
        new qc.c(sVar, strH5).h("accept", new l(strI, 9));
        new qc.c(sVar, strH2).h("apply", new l(strI, 10));
        new qc.c(sVar, strH4).h("apply", new l(strI, 11));
        new qc.c(sVar, Ba.g.h("Supplier")).h("get", new l(strI, 12));
        f298d = sVar.f309a;
    }
}
