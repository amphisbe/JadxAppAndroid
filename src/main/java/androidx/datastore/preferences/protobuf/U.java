package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f9772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f9773b;

    static {
        T t10 = null;
        try {
            t10 = (T) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9772a = t10;
        f9773b = new T();
    }
}
