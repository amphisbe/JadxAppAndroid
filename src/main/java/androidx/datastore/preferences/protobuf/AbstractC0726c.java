package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0726c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f9789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f9790b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f9789a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f9790b = cls2 != null;
    }

    public static boolean a() {
        return (f9789a == null || f9790b) ? false : true;
    }
}
