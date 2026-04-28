package ob;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: loaded from: classes4.dex */
public final class Z extends Y implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f35605a;

    public Z(Executor executor) {
        this.f35605a = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f35605a;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        try {
            this.f35605a.execute(runnable);
        } catch (RejectedExecutionException e2) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e2);
            InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) iVar.get(C4148g0.f35625a);
            if (interfaceC4150h0 != null) {
                interfaceC4150h0.a(cancellationException);
            }
            C4545e c4545e = M.f35587a;
            ExecutorC4544d.f38378a.dispatch(iVar, runnable);
        }
    }

    @Override // ob.H
    public final O e(long j, Runnable runnable, N9.i iVar) {
        Executor executor = this.f35605a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e2);
                InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) iVar.get(C4148g0.f35625a);
                if (interfaceC4150h0 != null) {
                    interfaceC4150h0.a(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new N(scheduledFutureSchedule) : RunnableC4134D.f35569h.e(j, runnable, iVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Z) && ((Z) obj).f35605a == this.f35605a;
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        Executor executor = this.f35605a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new j6.b(13, this, c4155k), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e2);
                InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) c4155k.f35634e.get(C4148g0.f35625a);
                if (interfaceC4150h0 != null) {
                    interfaceC4150h0.a(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c4155k.v(new C4149h(scheduledFutureSchedule, 0));
        } else {
            RunnableC4134D.f35569h.f(j, c4155k);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f35605a);
    }

    @Override // ob.Y
    public final Executor l() {
        return this.f35605a;
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return this.f35605a.toString();
    }
}
