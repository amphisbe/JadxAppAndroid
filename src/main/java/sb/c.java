package Sb;

import A4.i;
import C1.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f7393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f7394i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f7395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f7400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f7401g;

    static {
        String name = Qb.c.f6784g + " TaskRunner";
        Intrinsics.checkNotNullParameter(name, "name");
        f7393h = new c(new i(new Qb.b(name, true)));
        Logger logger = Logger.getLogger(c.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(TaskRunner::class.java.name)");
        f7394i = logger;
    }

    public c(i backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.f7395a = backend;
        this.f7396b = 10000;
        this.f7399e = new ArrayList();
        this.f7400f = new ArrayList();
        this.f7401g = new p(this, 9);
    }

    public static final void a(c cVar, a aVar) {
        cVar.getClass();
        byte[] bArr = Qb.c.f6778a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.f7383a);
        try {
            long jA = aVar.a();
            synchronized (cVar) {
                cVar.b(aVar, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (cVar) {
                cVar.b(aVar, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(a aVar, long j) {
        byte[] bArr = Qb.c.f6778a;
        b bVar = aVar.f7385c;
        Intrinsics.checkNotNull(bVar);
        if (bVar.f7390d != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z3 = bVar.f7392f;
        bVar.f7392f = false;
        bVar.f7390d = null;
        this.f7399e.remove(bVar);
        if (j != -1 && !z3 && !bVar.f7389c) {
            bVar.e(aVar, j, true);
        }
        if (bVar.f7391e.isEmpty()) {
            return;
        }
        this.f7400f.add(bVar);
    }

    public final a c() {
        boolean z3;
        c taskRunner = this;
        byte[] bArr = Qb.c.f6778a;
        while (true) {
            ArrayList arrayList = taskRunner.f7400f;
            if (arrayList.isEmpty()) {
                return null;
            }
            i iVar = taskRunner.f7395a;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    taskRunner = this;
                    z3 = false;
                    break;
                }
                a aVar2 = (a) ((b) it.next()).f7391e.get(0);
                long jMax = Math.max(0L, aVar2.f7386d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        taskRunner = this;
                        z3 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            ArrayList arrayList2 = taskRunner.f7399e;
            if (aVar != null) {
                byte[] bArr2 = Qb.c.f6778a;
                aVar.f7386d = -1L;
                b bVar = aVar.f7385c;
                Intrinsics.checkNotNull(bVar);
                bVar.f7391e.remove(aVar);
                arrayList.remove(bVar);
                bVar.f7390d = aVar;
                arrayList2.add(bVar);
                if (z3 || (!taskRunner.f7397c && !arrayList.isEmpty())) {
                    p runnable = taskRunner.f7401g;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    ((ThreadPoolExecutor) iVar.f153b).execute(runnable);
                }
                return aVar;
            }
            if (taskRunner.f7397c) {
                if (jMin < taskRunner.f7398d - jNanoTime) {
                    Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
                    notify();
                }
                return null;
            }
            taskRunner.f7397c = true;
            taskRunner.f7398d = jNanoTime + jMin;
            try {
                try {
                    Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
                    long j = jMin / 1000000;
                    long j9 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        taskRunner.wait(j, (int) j9);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((b) arrayList2.get(size)).b();
                    }
                    int i7 = -1;
                    for (int size2 = arrayList.size() - 1; i7 < size2; size2--) {
                        b bVar2 = (b) arrayList.get(size2);
                        bVar2.b();
                        if (bVar2.f7391e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                        i7 = -1;
                    }
                }
            } finally {
                taskRunner.f7397c = false;
            }
        }
    }

    public final void d(b taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        byte[] bArr = Qb.c.f6778a;
        if (taskQueue.f7390d == null) {
            boolean zIsEmpty = taskQueue.f7391e.isEmpty();
            ArrayList arrayList = this.f7400f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        boolean z3 = this.f7397c;
        i iVar = this.f7395a;
        if (z3) {
            Intrinsics.checkNotNullParameter(this, "taskRunner");
            notify();
        } else {
            p runnable = this.f7401g;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            ((ThreadPoolExecutor) iVar.f153b).execute(runnable);
        }
    }

    public final b e() {
        int i7;
        synchronized (this) {
            i7 = this.f7396b;
            this.f7396b = i7 + 1;
        }
        return new b(this, AbstractC3879d.k(i7, "Q"));
    }
}
