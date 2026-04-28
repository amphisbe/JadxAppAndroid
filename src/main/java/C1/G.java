package C1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f748e;

    public G(Executor executor) {
        this.f744a = 0;
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f748e = executor;
        this.f746c = new ArrayDeque();
        this.f745b = new Object();
    }

    public final void a() {
        switch (this.f744a) {
            case 0:
                synchronized (this.f745b) {
                    Object objPoll = this.f746c.poll();
                    Runnable runnable = (Runnable) objPoll;
                    this.f747d = runnable;
                    if (objPoll != null) {
                        this.f748e.execute(runnable);
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f745b) {
                    try {
                        Runnable runnable2 = (Runnable) this.f746c.poll();
                        this.f747d = runnable2;
                        if (runnable2 != null) {
                            ((X2.f) this.f748e).execute(runnable2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        switch (this.f744a) {
            case 0:
                Intrinsics.checkNotNullParameter(command, "command");
                synchronized (this.f745b) {
                    this.f746c.offer(new A0.p(1, command, this));
                    if (this.f747d == null) {
                        a();
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f745b) {
                    try {
                        this.f746c.add(new com.vungle.ads.internal.b(8, this, command));
                        if (this.f747d == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    public G(X2.f fVar) {
        this.f744a = 1;
        this.f745b = new Object();
        this.f746c = new ArrayDeque();
        this.f748e = fVar;
    }
}
