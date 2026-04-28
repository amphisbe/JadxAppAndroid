package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0737n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0736m f9834a = new C0736m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0736m f9835b;

    static {
        C0736m c0736m = null;
        try {
            c0736m = (C0736m) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9835b = c0736m;
    }
}
