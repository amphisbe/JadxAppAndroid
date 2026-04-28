package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final X f9774c = new X();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f9776b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f9775a = new I();

    public final a0 a(Class cls) {
        a0 a0VarU;
        S s3;
        Class cls2;
        AbstractC0746x.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f9776b;
        a0 a0Var = (a0) concurrentHashMap.get(cls);
        if (a0Var != null) {
            return a0Var;
        }
        I i7 = this.f9775a;
        i7.getClass();
        Class cls3 = b0.f9785a;
        if (!AbstractC0743u.class.isAssignableFrom(cls) && (cls2 = b0.f9785a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        Z zMessageInfoFor = ((H) i7.f9744a).messageInfoFor(cls);
        if ((zMessageInfoFor.f9783d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0743u.class.isAssignableFrom(cls);
            AbstractC0743u abstractC0743u = zMessageInfoFor.f9780a;
            if (zIsAssignableFrom) {
                s3 = new S(b0.f9788d, AbstractC0737n.f9834a, abstractC0743u);
            } else {
                i0 i0Var = b0.f9786b;
                C0736m c0736m = AbstractC0737n.f9835b;
                if (c0736m == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                s3 = new S(i0Var, c0736m, abstractC0743u);
            }
            a0VarU = s3;
        } else if (AbstractC0743u.class.isAssignableFrom(cls)) {
            a0VarU = zMessageInfoFor.d() == 1 ? Q.u(zMessageInfoFor, U.f9773b, F.f9741b, b0.f9788d, AbstractC0737n.f9834a, N.f9752b) : Q.u(zMessageInfoFor, U.f9773b, F.f9741b, b0.f9788d, null, N.f9752b);
        } else if (zMessageInfoFor.d() == 1) {
            T t10 = U.f9772a;
            D d9 = F.f9740a;
            i0 i0Var2 = b0.f9786b;
            C0736m c0736m2 = AbstractC0737n.f9835b;
            if (c0736m2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            a0VarU = Q.u(zMessageInfoFor, t10, d9, i0Var2, c0736m2, N.f9751a);
        } else {
            a0VarU = Q.u(zMessageInfoFor, U.f9772a, F.f9740a, b0.f9787c, null, N.f9751a);
        }
        a0 a0Var2 = (a0) concurrentHashMap.putIfAbsent(cls, a0VarU);
        return a0Var2 != null ? a0Var2 : a0VarU;
    }
}
