package com.aliyun.common.crash;

import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<Thread.UncaughtExceptionHandler> f12484a = new Stack<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f12485b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f12486c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicLong f12487d = new AtomicLong(0);

    private String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        do {
            th.printStackTrace(printWriter);
            th = th.getCause();
        } while (th != null);
        printWriter.close();
        return stringWriter.toString();
    }

    public void b() {
        this.f12485b = 0;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandlerPop;
        long id = thread.getId();
        if (this.f12487d.compareAndSet(0L, id)) {
            this.f12486c = this.f12485b;
        } else if (this.f12487d.get() != id) {
            return;
        }
        if (this.f12486c > 0 || (this.f12486c == 0 && this.f12484a.size() <= 1)) {
            try {
                AlivcJavaCrash.nativeOnCrashCallback(Process.myPid(), thread.getId(), thread.getName(), a(th));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f12486c = -1;
        }
        if (this.f12484a.isEmpty() || (uncaughtExceptionHandlerPop = this.f12484a.pop()) == null) {
            Process.killProcess(Process.myPid());
        } else {
            uncaughtExceptionHandlerPop.uncaughtException(thread, th);
        }
    }

    public void a() {
        if (this.f12487d.get() > 0) {
            return;
        }
        this.f12485b = 1;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == this) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f12484a.push(defaultUncaughtExceptionHandler);
    }
}
