package Sb;

import A4.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f7387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f7390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7392f;

    public b(c taskRunner, String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f7387a = taskRunner;
        this.f7388b = name;
        this.f7391e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = Qb.c.f6778a;
        synchronized (this.f7387a) {
            if (b()) {
                this.f7387a.d(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f7390d;
        if (aVar != null) {
            Intrinsics.checkNotNull(aVar);
            if (aVar.f7384b) {
                this.f7392f = true;
            }
        }
        ArrayList arrayList = this.f7391e;
        boolean z3 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f7384b) {
                a aVar2 = (a) arrayList.get(size);
                if (c.f7394i.isLoggable(Level.FINE)) {
                    S3.b.d(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z3 = true;
            }
        }
        return z3;
    }

    public final void c(a task, long j) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.f7387a) {
            if (!this.f7389c) {
                if (e(task, j, false)) {
                    this.f7387a.d(this);
                }
            } else if (task.f7384b) {
                if (c.f7394i.isLoggable(Level.FINE)) {
                    S3.b.d(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (c.f7394i.isLoggable(Level.FINE)) {
                    S3.b.d(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean e(a task, long j, boolean z3) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.getClass();
        Intrinsics.checkNotNullParameter(this, "queue");
        b bVar = task.f7385c;
        if (bVar != this) {
            if (bVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f7385c = this;
        }
        i iVar = this.f7387a.f7395a;
        long jNanoTime = System.nanoTime();
        long j9 = jNanoTime + j;
        ArrayList arrayList = this.f7391e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf != -1) {
            if (task.f7386d <= j9) {
                if (c.f7394i.isLoggable(Level.FINE)) {
                    S3.b.d(task, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        task.f7386d = j9;
        if (c.f7394i.isLoggable(Level.FINE)) {
            S3.b.d(task, this, z3 ? "run again after ".concat(S3.b.t(j9 - jNanoTime)) : "scheduled after ".concat(S3.b.t(j9 - jNanoTime)));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).f7386d - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, task);
        return size == 0;
    }

    public final void f() {
        byte[] bArr = Qb.c.f6778a;
        synchronized (this.f7387a) {
            this.f7389c = true;
            if (b()) {
                this.f7387a.d(this);
            }
        }
    }

    public final String toString() {
        return this.f7388b;
    }
}
