package androidx.fragment.app;

import w1.AbstractC4549a;

/* JADX INFO: renamed from: androidx.fragment.app.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0752b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r.k f10003b = new r.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0766i0 f10004a;

    public C0752b0(AbstractC0766i0 abstractC0766i0) {
        this.f10004a = abstractC0766i0;
    }

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        r.k kVar = f10003b;
        r.k kVar2 = (r.k) kVar.getOrDefault(classLoader, null);
        if (kVar2 == null) {
            kVar2 = new r.k();
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e2) {
            throw new A0.f(AbstractC4549a.g("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e2);
        } catch (ClassNotFoundException e10) {
            throw new A0.f(AbstractC4549a.g("Unable to instantiate fragment ", str, ": make sure class name exists"), e10);
        }
    }
}
