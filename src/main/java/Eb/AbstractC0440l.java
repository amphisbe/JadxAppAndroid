package Eb;

/* JADX INFO: renamed from: Eb.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0440l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2513a;

    static {
        Object objE;
        try {
            objE = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (!(objE instanceof J9.k)) {
            objE = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (objE instanceof J9.k) {
            objE = obj;
        }
        f2513a = ((Boolean) objE).booleanValue();
    }
}
