package tb;

import a.AbstractC0687a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f37692a = 0;

    static {
        Object objE;
        Object objE2;
        Exception exc = new Exception();
        String simpleName = AbstractC0687a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objE = P9.a.class.getCanonicalName();
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (J9.l.a(objE) != null) {
            objE = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objE2 = z.class.getCanonicalName();
        } catch (Throwable th2) {
            objE2 = I4.d.e(th2);
        }
        if (J9.l.a(objE2) != null) {
            objE2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
