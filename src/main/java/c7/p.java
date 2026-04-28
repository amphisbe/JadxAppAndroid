package c7;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f12213a;

    static {
        p nVar;
        if (g.f12185a >= 9) {
            try {
                nVar = new n(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
                nVar = null;
            }
        } else {
            nVar = null;
        }
        if (nVar == null) {
            nVar = new o();
        }
        f12213a = nVar;
    }

    public abstract boolean a(Object obj, AccessibleObject accessibleObject);
}
