package ta;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.c f37591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.c[] f37592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.viewpager.widget.b f37593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f37594d;

    static {
        Ia.c cVar = new Ia.c("org.jspecify.nullness");
        Ia.c cVar2 = new Ia.c("org.jspecify.annotations");
        f37591a = cVar2;
        Ia.c cVar3 = new Ia.c("io.reactivex.rxjava3.annotations");
        Ia.c cVar4 = new Ia.c("org.checkerframework.checker.nullness.compatqual");
        String strB = cVar3.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        f37592b = new Ia.c[]{new Ia.c(strB.concat(".Nullable")), new Ia.c(strB.concat(".NonNull"))};
        Ia.c cVar5 = new Ia.c("org.jetbrains.annotations");
        s sVar = s.f37595d;
        J9.j jVar = new J9.j(cVar5, sVar);
        J9.j jVar2 = new J9.j(new Ia.c("androidx.annotation"), sVar);
        J9.j jVar3 = new J9.j(new Ia.c("android.support.annotation"), sVar);
        J9.j jVar4 = new J9.j(new Ia.c("android.annotation"), sVar);
        J9.j jVar5 = new J9.j(new Ia.c("com.android.annotations"), sVar);
        J9.j jVar6 = new J9.j(new Ia.c("org.eclipse.jdt.annotation"), sVar);
        J9.j jVar7 = new J9.j(new Ia.c("org.checkerframework.checker.nullness.qual"), sVar);
        J9.j jVar8 = new J9.j(cVar4, sVar);
        J9.j jVar9 = new J9.j(new Ia.c("javax.annotation"), sVar);
        J9.j jVar10 = new J9.j(new Ia.c("edu.umd.cs.findbugs.annotations"), sVar);
        J9.j jVar11 = new J9.j(new Ia.c("io.reactivex.annotations"), sVar);
        Ia.c cVar6 = new Ia.c("androidx.annotation.RecentlyNullable");
        EnumC4449C enumC4449C = EnumC4449C.f37516c;
        J9.j jVar12 = new J9.j(cVar6, new s(enumC4449C, 4));
        J9.j jVar13 = new J9.j(new Ia.c("androidx.annotation.RecentlyNonNull"), new s(enumC4449C, 4));
        J9.j jVar14 = new J9.j(new Ia.c("lombok"), sVar);
        J9.f fVar = new J9.f(2, 1, 0);
        EnumC4449C enumC4449C2 = EnumC4449C.f37517d;
        f37593c = new androidx.viewpager.widget.b(K9.F.C(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, new J9.j(cVar, new s(enumC4449C, fVar, enumC4449C2)), new J9.j(cVar2, new s(enumC4449C, new J9.f(2, 1, 0), enumC4449C2)), new J9.j(cVar3, new s(enumC4449C, new J9.f(1, 8, 0), enumC4449C2))));
        f37594d = new s(enumC4449C, 4);
    }
}
