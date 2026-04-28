package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0735l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0735l f9831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0735l f9832b;

    static {
        try {
            Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
        }
        C0735l c0735l = new C0735l();
        Collections.emptyMap();
        f9832b = c0735l;
    }

    public static C0735l a() {
        C0735l c0735l = f9831a;
        if (c0735l == null) {
            synchronized (C0735l.class) {
                try {
                    c0735l = f9831a;
                    if (c0735l == null) {
                        Class cls = AbstractC0734k.f9829a;
                        if (cls != null) {
                            try {
                                c0735l = (C0735l) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                                c0735l = f9832b;
                            }
                            f9831a = c0735l;
                        } else {
                            c0735l = f9832b;
                            f9831a = c0735l;
                        }
                    }
                } finally {
                }
            }
        }
        return c0735l;
    }
}
