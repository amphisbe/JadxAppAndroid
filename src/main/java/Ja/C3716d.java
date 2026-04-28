package ja;

import ha.C3634d;
import ia.C3690g;
import ia.C3691h;
import ia.C3692i;
import ia.C3693j;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.u;

/* JADX INFO: renamed from: ja.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3716d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f33450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f33451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f33452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ia.b f33453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ia.c f33454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ia.b f33455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f33456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f33457i;
    public static final HashMap j;
    public static final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f33458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f33459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List f33460n;

    static {
        StringBuilder sb2 = new StringBuilder();
        C3690g c3690g = C3690g.f33250c;
        sb2.append(c3690g.f33254a);
        sb2.append('.');
        sb2.append(c3690g.f33255b);
        f33449a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        C3691h c3691h = C3691h.f33251c;
        sb3.append(c3691h.f33254a);
        sb3.append('.');
        sb3.append(c3691h.f33255b);
        f33450b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        C3693j c3693j = C3693j.f33253c;
        sb4.append(c3693j.f33254a);
        sb4.append('.');
        sb4.append(c3693j.f33255b);
        f33451c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        C3692i c3692i = C3692i.f33252c;
        sb5.append(c3692i.f33254a);
        sb5.append('.');
        sb5.append(c3692i.f33255b);
        f33452d = sb5.toString();
        Ia.b bVarG = com.facebook.appevents.g.G(new Ia.c("kotlin.jvm.functions.FunctionN"));
        f33453e = bVarG;
        f33454f = bVarG.a();
        f33455g = Ia.i.f4140q;
        d(Class.class);
        f33456h = new HashMap();
        f33457i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        f33458l = new HashMap();
        f33459m = new HashMap();
        Ia.b bVarG2 = com.facebook.appevents.g.G(ha.o.f32863B);
        Ia.c cVar = ha.o.f32870J;
        Ia.c cVar2 = bVarG2.f4102a;
        C3715c c3715c = new C3715c(d(Iterable.class), bVarG2, new Ia.b(cVar2, com.facebook.appevents.i.A(cVar, cVar2), false));
        Ia.b bVarG3 = com.facebook.appevents.g.G(ha.o.f32862A);
        Ia.c cVar3 = ha.o.f32869I;
        Ia.c cVar4 = bVarG3.f4102a;
        C3715c c3715c2 = new C3715c(d(Iterator.class), bVarG3, new Ia.b(cVar4, com.facebook.appevents.i.A(cVar3, cVar4), false));
        Ia.b bVarG4 = com.facebook.appevents.g.G(ha.o.f32864C);
        Ia.c cVar5 = ha.o.f32871K;
        Ia.c cVar6 = bVarG4.f4102a;
        C3715c c3715c3 = new C3715c(d(Collection.class), bVarG4, new Ia.b(cVar6, com.facebook.appevents.i.A(cVar5, cVar6), false));
        Ia.b bVarG5 = com.facebook.appevents.g.G(ha.o.f32865D);
        Ia.c cVar7 = ha.o.f32872L;
        Ia.c cVar8 = bVarG5.f4102a;
        C3715c c3715c4 = new C3715c(d(List.class), bVarG5, new Ia.b(cVar8, com.facebook.appevents.i.A(cVar7, cVar8), false));
        Ia.b bVarG6 = com.facebook.appevents.g.G(ha.o.f32867F);
        Ia.c cVar9 = ha.o.f32874N;
        Ia.c cVar10 = bVarG6.f4102a;
        C3715c c3715c5 = new C3715c(d(Set.class), bVarG6, new Ia.b(cVar10, com.facebook.appevents.i.A(cVar9, cVar10), false));
        Ia.b bVarG7 = com.facebook.appevents.g.G(ha.o.f32866E);
        Ia.c cVar11 = ha.o.f32873M;
        Ia.c cVar12 = bVarG7.f4102a;
        C3715c c3715c6 = new C3715c(d(ListIterator.class), bVarG7, new Ia.b(cVar12, com.facebook.appevents.i.A(cVar11, cVar12), false));
        Ia.c cVar13 = ha.o.f32868G;
        Ia.b bVarG8 = com.facebook.appevents.g.G(cVar13);
        Ia.c cVar14 = ha.o.f32875O;
        Ia.c cVar15 = bVarG8.f4102a;
        C3715c c3715c7 = new C3715c(d(Map.class), bVarG8, new Ia.b(cVar15, com.facebook.appevents.i.A(cVar14, cVar15), false));
        Ia.b bVarG9 = com.facebook.appevents.g.G(cVar13);
        Ia.f fVarF = ha.o.H.f();
        Intrinsics.checkNotNullExpressionValue(fVarF, "shortName(...)");
        Ia.b bVarD = bVarG9.d(fVarF);
        Ia.c cVar16 = ha.o.f32876P;
        Ia.c cVar17 = bVarD.f4102a;
        List<C3715c> listF0 = K9.p.f0(c3715c, c3715c2, c3715c3, c3715c4, c3715c5, c3715c6, c3715c7, new C3715c(d(Map.Entry.class), bVarD, new Ia.b(cVar17, com.facebook.appevents.i.A(cVar16, cVar17), false)));
        f33460n = listF0;
        c(Object.class, ha.o.f32887a);
        c(String.class, ha.o.f32896f);
        c(CharSequence.class, ha.o.f32895e);
        b(Throwable.class, ha.o.k);
        c(Cloneable.class, ha.o.f32891c);
        c(Number.class, ha.o.f32899i);
        b(Comparable.class, ha.o.f32900l);
        c(Enum.class, ha.o.j);
        b(Annotation.class, ha.o.f32907s);
        for (C3715c c3715c8 : listF0) {
            Ia.b bVar = c3715c8.f33446a;
            Ia.b bVar2 = c3715c8.f33447b;
            a(bVar, bVar2);
            Ia.b bVar3 = c3715c8.f33448c;
            f33457i.put(bVar3.a().i(), bVar);
            f33458l.put(bVar3, bVar2);
            f33459m.put(bVar2, bVar3);
            Ia.c cVarA = bVar2.a();
            Ia.c cVarA2 = bVar3.a();
            j.put(bVar3.a().i(), cVarA);
            k.put(cVarA.i(), cVarA2);
        }
        for (Qa.c cVar18 : Qa.c.values()) {
            Ia.c topLevelFqName = cVar18.f6772d;
            if (topLevelFqName == null) {
                Qa.c.a(15);
                throw null;
            }
            Intrinsics.checkNotNullExpressionValue(topLevelFqName, "getWrapperFqName(...)");
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            Ia.b bVar4 = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
            ha.k primitiveType = cVar18.d();
            Intrinsics.checkNotNullExpressionValue(primitiveType, "getPrimitiveType(...)");
            Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
            Ia.c topLevelFqName2 = ha.p.f32924l.c(primitiveType.f32851a);
            Intrinsics.checkNotNullExpressionValue(topLevelFqName2, "child(...)");
            Intrinsics.checkNotNullParameter(topLevelFqName2, "topLevelFqName");
            Ia.c cVarE2 = topLevelFqName2.e();
            a(bVar4, new Ia.b(cVarE2, com.mbridge.msdk.video.bt.component.e.c(cVarE2, "parent(...)", topLevelFqName2, "shortName(...)")));
        }
        for (Ia.b bVar5 : C3634d.f32828b) {
            Ia.c topLevelFqName3 = new Ia.c("kotlin.jvm.internal." + bVar5.f().b() + "CompanionObject");
            Intrinsics.checkNotNullParameter(topLevelFqName3, "topLevelFqName");
            Ia.c cVarE3 = topLevelFqName3.e();
            a(new Ia.b(cVarE3, com.mbridge.msdk.video.bt.component.e.c(cVarE3, "parent(...)", topLevelFqName3, "shortName(...)")), bVar5.d(Ia.h.f4120b));
        }
        for (int i7 = 0; i7 < 23; i7++) {
            Ia.c topLevelFqName4 = new Ia.c(AbstractC3879d.k(i7, "kotlin.jvm.functions.Function"));
            Intrinsics.checkNotNullParameter(topLevelFqName4, "topLevelFqName");
            Ia.c cVarE4 = topLevelFqName4.e();
            Ia.b bVar6 = new Ia.b(cVarE4, com.mbridge.msdk.video.bt.component.e.c(cVarE4, "parent(...)", topLevelFqName4, "shortName(...)"));
            Ia.f fVarE = Ia.f.e("Function" + i7);
            Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
            a(bVar6, new Ia.b(ha.p.f32924l, fVarE));
            f33457i.put(new Ia.c(f33450b + i7).i(), f33455g);
        }
        for (int i9 = 0; i9 < 22; i9++) {
            C3692i c3692i2 = C3692i.f33252c;
            f33457i.put(new Ia.c((c3692i2.f33254a + '.' + c3692i2.f33255b) + i9).i(), f33455g);
        }
        Ia.c cVarG = ha.o.f32889b.g();
        Intrinsics.checkNotNullExpressionValue(cVarG, "toSafe(...)");
        f33457i.put(cVarG.i(), d(Void.class));
    }

    public static void a(Ia.b bVar, Ia.b bVar2) {
        f33456h.put(bVar.a().i(), bVar2);
        f33457i.put(bVar2.a().i(), bVar);
    }

    public static void b(Class cls, Ia.c topLevelFqName) {
        Ia.b bVarD = d(cls);
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        a(bVarD, new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")));
    }

    public static void c(Class cls, Ia.e eVar) {
        Ia.c cVarG = eVar.g();
        Intrinsics.checkNotNullExpressionValue(cVarG, "toSafe(...)");
        b(cls, cVarG);
    }

    public static Ia.b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            Ia.c topLevelFqName = new Ia.c(cls.getCanonicalName());
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            return new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
        }
        Ia.b bVarD = d(declaringClass);
        Ia.f fVarE = Ia.f.e(cls.getSimpleName());
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return bVarD.d(fVarE);
    }

    public static boolean e(Ia.e eVar, String str) {
        Integer numQ0;
        String str2 = eVar.f4111a;
        if (str2 == null) {
            Ia.e.a(4);
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(str2, "asString(...)");
        if (!u.g0(str2, str, false)) {
            return false;
        }
        String strSubstring = str2.substring(str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return (u.h0(strSubstring, '0') || (numQ0 = u.q0(strSubstring)) == null || numQ0.intValue() < 23) ? false : true;
    }

    public static Ia.b f(Ia.e kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        boolean zE = e(kotlinFqName, f33449a);
        Ia.b bVar = f33453e;
        if (zE || e(kotlinFqName, f33451c)) {
            return bVar;
        }
        boolean zE2 = e(kotlinFqName, f33450b);
        Ia.b bVar2 = f33455g;
        return (zE2 || e(kotlinFqName, f33452d)) ? bVar2 : (Ia.b) f33457i.get(kotlinFqName);
    }
}
