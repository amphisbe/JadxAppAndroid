package com.bytedance.adsdk.ed;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class TH<T> {
    public static Executor ZAy = Executors.newCachedThreadPool();
    private final Set<par<Throwable>> JXf;
    private final Set<par<T>> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Handler f17159pc;
    private volatile QgL<T> ys;

    public class ZAy extends FutureTask<QgL<T>> {
        public ZAy(Callable<QgL<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                TH.this.ZAy((QgL) get());
            } catch (InterruptedException | ExecutionException e2) {
                TH.this.ZAy(new QgL(e2));
            }
        }
    }

    public TH(Callable<QgL<T>> callable) {
        this(callable, false);
    }

    public synchronized TH<T> JXf(par<Throwable> parVar) {
        try {
            QgL<T> qgL = this.ys;
            if (qgL != null && qgL.ed() != null) {
                parVar.ZAy(qgL.ed());
            }
            this.JXf.add(parVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized TH<T> ed(par<T> parVar) {
        this.ed.remove(parVar);
        return this;
    }

    public synchronized TH<T> pc(par<Throwable> parVar) {
        this.JXf.remove(parVar);
        return this;
    }

    public TH(Callable<QgL<T>> callable, boolean z3) {
        this.ed = new LinkedHashSet(1);
        this.JXf = new LinkedHashSet(1);
        this.f17159pc = new Handler(Looper.getMainLooper());
        this.ys = null;
        if (!z3) {
            ZAy.execute(new ZAy(callable));
            return;
        }
        try {
            ZAy((QgL) callable.call());
        } catch (Throwable th) {
            ZAy((QgL) new QgL<>(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(QgL<T> qgL) {
        if (this.ys == null) {
            this.ys = qgL;
            ZAy();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized TH<T> ZAy(par<T> parVar) {
        try {
            QgL<T> qgL = this.ys;
            if (qgL != null && qgL.ZAy() != null) {
                parVar.ZAy(qgL.ZAy());
            }
            this.ed.add(parVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void ZAy() {
        this.f17159pc.post(new Runnable() { // from class: com.bytedance.adsdk.ed.TH.1
            @Override // java.lang.Runnable
            public void run() {
                QgL qgL = TH.this.ys;
                if (qgL == null) {
                    return;
                }
                if (qgL.ZAy() != null) {
                    TH.this.ZAy(qgL.ZAy());
                } else {
                    TH.this.ZAy(qgL.ed());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(T t10) {
        Iterator it = new ArrayList(this.ed).iterator();
        while (it.hasNext()) {
            ((par) it.next()).ZAy(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ZAy(Throwable th) {
        ArrayList arrayList = new ArrayList(this.JXf);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((par) it.next()).ZAy(th);
        }
    }
}
