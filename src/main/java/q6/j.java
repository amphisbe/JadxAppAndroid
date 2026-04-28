package q6;

import D2.RunnableC0371a;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f36377f = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f36378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f36379b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36380c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f36381d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j6.b f36382e = new j6.b(this);

    public j(Executor executor) {
        this.f36378a = (Executor) Preconditions.checkNotNull(executor);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        synchronized (this.f36379b) {
            int i7 = this.f36380c;
            if (i7 != 4 && i7 != 3) {
                long j = this.f36381d;
                RunnableC0371a runnableC0371a = new RunnableC0371a(runnable, 2);
                this.f36379b.add(runnableC0371a);
                this.f36380c = 2;
                try {
                    this.f36378a.execute(this.f36382e);
                    if (this.f36380c != 2) {
                        return;
                    }
                    synchronized (this.f36379b) {
                        try {
                            if (this.f36381d == j && this.f36380c == 2) {
                                this.f36380c = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e2) {
                    synchronized (this.f36379b) {
                        try {
                            int i9 = this.f36380c;
                            boolean z3 = true;
                            if ((i9 != 1 && i9 != 2) || !this.f36379b.removeLastOccurrence(runnableC0371a)) {
                                z3 = false;
                            }
                            if (!(e2 instanceof RejectedExecutionException) || z3) {
                                throw e2;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f36379b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f36378a + "}";
    }
}
