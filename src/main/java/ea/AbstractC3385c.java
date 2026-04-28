package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3385c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Za.J f31536a = AbstractC3381a.a(C3383b.f31523b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Za.J f31537b = AbstractC3381a.a(C3383b.f31524c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Za.J f31538c = AbstractC3381a.a(C3383b.f31525d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Za.J f31539d = AbstractC3381a.a(C3383b.f31526e);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Za.J f31540e = AbstractC3381a.a(C3383b.f31527f);

    public static final C3379A a(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Object objP = f31536a.p(jClass);
        Intrinsics.checkNotNull(objP, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C3379A) objP;
    }
}
