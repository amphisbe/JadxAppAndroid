package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M f9752b;

    static {
        M m3 = null;
        try {
            m3 = (M) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9751a = m3;
        f9752b = new M();
    }
}
