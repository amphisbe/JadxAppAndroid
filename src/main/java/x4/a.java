package X4;

import U8.b;
import Yb.d;
import Z5.e;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f8311b = new e(15);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f8312c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f8313a;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f8313a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t10, Throwable e2) {
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(e2, "e");
        if (e2 != null) {
            Throwable th = null;
            Throwable cause = e2;
            loop0: while (true) {
                if (cause == null || cause == th) {
                    break;
                }
                StackTraceElement[] stackTrace = cause.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
                int length = stackTrace.length;
                int i7 = 0;
                while (i7 < length) {
                    StackTraceElement element = stackTrace[i7];
                    i7++;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    if (d.c0(element)) {
                        T8.a.j(e2);
                        b.f(e2, V4.b.f7931d).b();
                        break loop0;
                    }
                }
                th = cause;
                cause = cause.getCause();
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f8313a;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(t10, e2);
    }
}
