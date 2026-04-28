package Ia;

import K9.AbstractC0528l;
import K9.F;
import K9.K;
import K9.q;
import com.facebook.appevents.n;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f4127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f4128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f4129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f4130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f4131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f4132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f4133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f4134i;
    public static final b j;
    public static final b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f4135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f4136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f4137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f4138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f4139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f4140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Set f4141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Set f4142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f4143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f4144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f4145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f4146w;

    static {
        c cVar = new c("kotlin");
        f4126a = cVar;
        c cVarC = cVar.c(f.e("reflect"));
        Intrinsics.checkNotNullExpressionValue(cVarC, "child(...)");
        f4127b = cVarC;
        c cVarC2 = cVar.c(f.e("collections"));
        Intrinsics.checkNotNullExpressionValue(cVarC2, "child(...)");
        f4128c = cVarC2;
        c cVarC3 = cVar.c(f.e("ranges"));
        Intrinsics.checkNotNullExpressionValue(cVarC3, "child(...)");
        f4129d = cVarC3;
        c cVarC4 = cVar.c(f.e("jvm"));
        Intrinsics.checkNotNullExpressionValue(cVarC4, "child(...)");
        Intrinsics.checkNotNullExpressionValue(cVarC4.c(f.e(IVideoEventLogger.SET_SURFACE_TYPE_INTERNAL)), "child(...)");
        Intrinsics.checkNotNullExpressionValue(cVarC4.c(f.e("functions")), "child(...)");
        c cVarC5 = cVar.c(f.e("annotation"));
        Intrinsics.checkNotNullExpressionValue(cVarC5, "child(...)");
        f4130e = cVarC5;
        c cVarC6 = cVar.c(f.e(IVideoEventLogger.SET_SURFACE_TYPE_INTERNAL));
        Intrinsics.checkNotNullExpressionValue(cVarC6, "child(...)");
        Intrinsics.checkNotNullExpressionValue(cVarC6.c(f.e("ir")), "child(...)");
        c cVarC7 = cVar.c(f.e("coroutines"));
        Intrinsics.checkNotNullExpressionValue(cVarC7, "child(...)");
        f4131f = cVarC7;
        c cVarC8 = cVar.c(f.e("enums"));
        Intrinsics.checkNotNullExpressionValue(cVarC8, "child(...)");
        f4132g = cVarC8;
        Intrinsics.checkNotNullExpressionValue(cVar.c(f.e("contracts")), "child(...)");
        Intrinsics.checkNotNullExpressionValue(cVar.c(f.e("concurrent")), "child(...)");
        Intrinsics.checkNotNullExpressionValue(cVar.c(f.e("test")), "child(...)");
        c[] elements = {cVar, cVarC2, cVarC3, cVarC5};
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractC0528l.H0(elements);
        c[] elements2 = {cVar, cVarC2, cVarC3, cVarC5, cVarC, cVarC6, cVarC7};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        AbstractC0528l.H0(elements2);
        n.b("Nothing");
        f4133h = n.b("Unit");
        f4134i = n.b("Any");
        j = n.b("Enum");
        n.b("Annotation");
        k = n.b("Array");
        b bVarB = n.b("Boolean");
        b bVarB2 = n.b("Char");
        b bVarB3 = n.b("Byte");
        b bVarB4 = n.b("Short");
        b bVarB5 = n.b("Int");
        b bVarB6 = n.b("Long");
        b bVarB7 = n.b("Float");
        b bVarB8 = n.b("Double");
        f4135l = n.h(bVarB3);
        f4136m = n.h(bVarB4);
        f4137n = n.h(bVarB5);
        f4138o = n.h(bVarB6);
        n.b("CharSequence");
        f4139p = n.b("String");
        n.b("Throwable");
        n.b("Cloneable");
        n.g("KProperty");
        n.g("KMutableProperty");
        n.g("KProperty0");
        n.g("KMutableProperty0");
        n.g("KProperty1");
        n.g("KMutableProperty1");
        n.g("KProperty2");
        n.g("KMutableProperty2");
        f4140q = n.g("KFunction");
        n.g("KClass");
        n.g("KCallable");
        n.g("KType");
        n.b("Comparable");
        n.b("Number");
        n.b("Function");
        b[] elements3 = {bVarB, bVarB2, bVarB3, bVarB4, bVarB5, bVarB6, bVarB7, bVarB8};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        Set setH0 = AbstractC0528l.H0(elements3);
        f4141r = setH0;
        Set set = setH0;
        int iA = F.A(q.k0(set, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : set) {
            linkedHashMap.put(obj, n.e(((b) obj).f()));
        }
        n.d(linkedHashMap);
        b[] elements4 = {f4135l, f4136m, f4137n, f4138o};
        Intrinsics.checkNotNullParameter(elements4, "elements");
        Set setH02 = AbstractC0528l.H0(elements4);
        f4142s = setH02;
        Set set2 = setH02;
        int iA2 = F.A(q.k0(set2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, n.e(((b) obj2).f()));
        }
        n.d(linkedHashMap2);
        Set set3 = f4141r;
        Set set4 = f4142s;
        LinkedHashSet linkedHashSetE = K.E(set3, set4);
        b bVar = f4139p;
        K.F(linkedHashSetE, bVar);
        c packageFqName = f4131f;
        f topLevelName = f.e("Continuation");
        Intrinsics.checkNotNullExpressionValue(topLevelName, "identifier(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        c relativeClassName = c.j(topLevelName);
        Intrinsics.checkNotNullExpressionValue(relativeClassName, "topLevel(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        relativeClassName.d();
        n.c("Iterator");
        n.c("Iterable");
        n.c("Collection");
        n.c("List");
        n.c("ListIterator");
        n.c("Set");
        b bVarC = n.c("Map");
        n.c("MutableIterator");
        n.c("CharIterator");
        n.c("MutableIterable");
        n.c("MutableCollection");
        f4143t = n.c("MutableList");
        n.c("MutableListIterator");
        f4144u = n.c("MutableSet");
        b bVarC2 = n.c("MutableMap");
        f4145v = bVarC2;
        f fVarE = f.e("Entry");
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        bVarC.d(fVarE);
        f fVarE2 = f.e("MutableEntry");
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        bVarC2.d(fVarE2);
        n.b("Result");
        n.f("IntRange");
        n.f("LongRange");
        n.f("CharRange");
        c packageFqName2 = f4130e;
        f topLevelName2 = f.e("AnnotationRetention");
        Intrinsics.checkNotNullExpressionValue(topLevelName2, "identifier(...)");
        Intrinsics.checkNotNullParameter(packageFqName2, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName2, "topLevelName");
        c relativeClassName2 = c.j(topLevelName2);
        Intrinsics.checkNotNullExpressionValue(relativeClassName2, "topLevel(...)");
        Intrinsics.checkNotNullParameter(packageFqName2, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName2, "relativeClassName");
        relativeClassName2.d();
        f topLevelName3 = f.e("AnnotationTarget");
        Intrinsics.checkNotNullExpressionValue(topLevelName3, "identifier(...)");
        Intrinsics.checkNotNullParameter(packageFqName2, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName3, "topLevelName");
        c relativeClassName3 = c.j(topLevelName3);
        Intrinsics.checkNotNullExpressionValue(relativeClassName3, "topLevel(...)");
        Intrinsics.checkNotNullParameter(packageFqName2, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName3, "relativeClassName");
        relativeClassName3.d();
        n.b("DeprecationLevel");
        c cVar2 = f4132g;
        f fVarE3 = f.e("EnumEntries");
        Intrinsics.checkNotNullExpressionValue(fVarE3, "identifier(...)");
        f4146w = new b(cVar2, fVarE3);
        K.F(K.F(K.F(K.F(K.E(set3, set4), bVar), f4133h), f4134i), j);
    }
}
