package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3381a {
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
    }

    public static final Za.J a(W9.l compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return new Za.J(compute);
    }
}
