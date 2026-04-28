package androidx.work;

import c2.C1029a;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ob.C4154j0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2.k f10425a;

    public m(C4154j0 job) {
        c2.k underlying = new c2.k();
        Intrinsics.checkNotNullExpressionValue(underlying, "create()");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(underlying, "underlying");
        this.f10425a = underlying;
        job.k(new Ab.a(this, 13));
    }

    @Override // j6.c
    public final void addListener(Runnable runnable, Executor executor) {
        this.f10425a.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return this.f10425a.cancel(z3);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f10425a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10425a.f11972a instanceof C1029a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f10425a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f10425a.get(j, timeUnit);
    }
}
