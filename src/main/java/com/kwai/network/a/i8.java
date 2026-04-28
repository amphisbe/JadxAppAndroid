package com.kwai.network.a;

import android.content.Context;
import com.kwai.network.library.crash.model.message.JavaExceptionMessage;
import java.lang.Thread;

/* JADX INFO: loaded from: classes3.dex */
public class i8 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f22340a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f22341b = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f22342c;

    public i8(Context context) {
        this.f22342c = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
        } catch (Throwable unused) {
            uncaughtExceptionHandler = this.f22341b;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        }
        if (this.f22340a) {
            gc.a("AdExceptionCollector", "SDK捕获 uncaughtException 正在处理 ex=" + th.getMessage());
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f22341b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
                return;
            }
            return;
        }
        this.f22340a = true;
        gc.a("AdExceptionCollector", "thread=" + thread + " ex=" + th.getMessage());
        if (C3139f.a(th)) {
            JavaExceptionMessage javaExceptionMessage = new JavaExceptionMessage();
            javaExceptionMessage.f24047F = 1;
            h8.b().a(th, javaExceptionMessage, this.f22342c);
        }
        uncaughtExceptionHandler = this.f22341b;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
