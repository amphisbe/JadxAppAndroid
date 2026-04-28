package com.kwai.network.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.b8;
import com.kwai.network.a.n8;
import com.kwai.network.library.crash.handler.AnrHandler;
import com.kwai.network.library.crash.handler.NativeCrashHandler;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import e8.AbstractC3377b;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class y7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f23746a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f23747b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f23748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f23749d;

    public static class a extends n8 {
        public void a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch) {
            try {
                if (!this.f22824a.isEmpty()) {
                    try {
                        Iterator<n8.a> it = this.f22824a.iterator();
                        while (it.hasNext()) {
                            n8.a next = it.next();
                            a(next.f22825a, next.f22826b, null);
                            it.remove();
                        }
                    } catch (Throwable th) {
                        gc.b(th);
                    }
                }
                a(exceptionMessage, 1, countDownLatch);
            } catch (Throwable th2) {
                gc.b(th2);
                this.f22824a.add(new n8.a(exceptionMessage, 1));
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                y7.a();
            } catch (Throwable unused) {
            }
        }
    }

    static {
        new Handler(Looper.getMainLooper());
        new AtomicBoolean(false);
        f23748c = false;
        f23749d = false;
    }

    public static /* synthetic */ void a(Throwable th) {
        try {
            if (C3139f.a(th)) {
                C3139f.b(th);
            }
        } catch (Throwable th2) {
            gc.a(th2);
        }
    }

    public static synchronized void b() {
        if (!f23746a) {
            f23746a = true;
            u6.a().postDelayed(new b(), TimeUnit.SECONDS.toMillis(a8.f21723f));
        }
    }

    public static void a() {
        gc.a("AdExceptionCollector", "reportJavaException");
        q8 q8Var = new q8();
        q8Var.f22904a = h8.b().f22154h;
        q8Var.a(new File(C3139f.c(), "java_crash/dump"));
        if (f23748c) {
            gc.a("AdExceptionCollector", "reportAnrException");
            m8 m8Var = new m8();
            int i7 = AnrHandler.k;
            m8Var.f22904a = AbstractC3377b.f31469a.f22154h;
            m8Var.a(new File(C3139f.c(), "anr_log/dump"));
        }
        if (f23749d) {
            gc.a("AdExceptionCollector", "reportNativeException");
            r8 r8Var = new r8();
            NativeExceptionMessage nativeExceptionMessage = NativeCrashHandler.k;
            r8Var.f22904a = e8.c.f31470a.f22154h;
            r8Var.a(new File(C3139f.c(), "native_crash_log/dump"));
        }
    }

    public static void b(@NonNull Throwable th) {
        d7.a(new B(th, 5));
    }

    public static void a(@NonNull z7 z7Var) {
        if (z7Var.f23880i == null || f23747b) {
            return;
        }
        f23747b = true;
        f23748c = z7Var.f23878g;
        f23749d = z7Var.f23879h;
        try {
            Context context = z7Var.f23880i;
            u8.f23375a = context;
            String str = z7Var.k;
            C3139f.k = context;
            C3139f.f22045l = str;
            b8 b8Var = b8.a.f21801a;
            b8Var.f21799b = z7Var;
            b8Var.f21800c = SystemClock.elapsedRealtime();
            b8Var.f21798a.a(z7Var.f23875d, z7Var.f23876e);
            a(z7Var.f23880i);
            b();
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        h8 h8VarB = h8.b();
        File file = new File(C3139f.c(), "java_crash/dump");
        com.facebook.appevents.l lVar = new com.facebook.appevents.l(6);
        a aVar = new a();
        h8VarB.f22149c = file;
        if (!file.exists()) {
            h8VarB.f22149c.mkdirs();
        }
        File file2 = h8VarB.f22149c;
        StringBuilder sb2 = new StringBuilder();
        String str = g8.f22146i;
        sb2.append(str);
        sb2.append("-");
        sb2.append(h8VarB.f22148b);
        sb2.append(".dump");
        h8VarB.f22150d = new File(file2, sb2.toString());
        File file3 = h8VarB.f22149c;
        StringBuilder sbC = AbstractC4428f.c(str, "-");
        sbC.append(h8VarB.f22148b);
        sbC.append(".log");
        h8VarB.f22151e = new File(file3, sbC.toString());
        File file4 = h8VarB.f22149c;
        StringBuilder sbC2 = AbstractC4428f.c(str, "-");
        sbC2.append(h8VarB.f22148b);
        sbC2.append(".jtrace");
        h8VarB.f22152f = new File(file4, sbC2.toString());
        File file5 = h8VarB.f22149c;
        StringBuilder sbC3 = AbstractC4428f.c(str, "-");
        sbC3.append(h8VarB.f22148b);
        sbC3.append(".minfo");
        h8VarB.f22153g = new File(file5, sbC3.toString());
        h8VarB.f22147a = lVar;
        h8VarB.f22154h = aVar;
        if (b8.a.f21801a.f21799b.f23877f) {
            File file6 = new File("sdcard/kwad_ex/java_crash/dump");
            g8.j = file6;
            if (!file6.exists()) {
                g8.j.mkdirs();
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(new i8(context));
    }

    public static /* synthetic */ void a(int i7, ExceptionMessage exceptionMessage) {
        c8 c8Var = b8.a.f21801a.f21799b.j;
        if (c8Var != null) {
            c8Var.a(i7, exceptionMessage);
        }
    }
}
