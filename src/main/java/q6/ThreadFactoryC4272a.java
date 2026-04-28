package q6;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: q6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class ThreadFactoryC4272a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f36348e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f36349a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f36352d;

    public ThreadFactoryC4272a(String str, int i7, StrictMode.ThreadPolicy threadPolicy) {
        this.f36350b = str;
        this.f36351c = i7;
        this.f36352d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f36348e.newThread(new com.vungle.ads.internal.b(15, this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f36350b + " Thread #" + this.f36349a.getAndIncrement());
        return threadNewThread;
    }
}
