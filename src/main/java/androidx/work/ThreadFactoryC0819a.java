package androidx.work;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import t.AbstractC4428f;

/* JADX INFO: renamed from: androidx.work.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0819a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f10355a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10356b;

    public ThreadFactoryC0819a(boolean z3) {
        this.f10356b = z3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sbB = AbstractC4428f.b(this.f10356b ? "WM.task-" : "androidx.work-");
        sbB.append(this.f10355a.incrementAndGet());
        return new Thread(runnable, sbB.toString());
    }
}
