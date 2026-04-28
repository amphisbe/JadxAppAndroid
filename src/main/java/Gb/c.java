package Gb;

import K9.C0525i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f3416a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0525i f3417b = new C0525i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f3418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3419d;

    static {
        Object objE;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");
            objE = mb.u.q0(property);
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (objE instanceof J9.k) {
            objE = null;
        }
        Integer num = (Integer) objE;
        f3419d = num != null ? num.intValue() : 1048576;
    }
}
