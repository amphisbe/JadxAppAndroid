package com.applovin.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Executor f13997h = new T.c(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Executor f13998i = new T.c(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14000b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f14004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Object f14005g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f13999a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14001c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f14002d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f14003e = false;

    public interface a {
        void a(Object obj);
    }

    public interface b {
        void a(boolean z3, Object obj, Object obj2);
    }

    public g4(String str) {
        this.f14000b = str;
    }

    public String toString() {
        String str;
        if (!this.f14002d) {
            str = "Waiting";
        } else if (this.f14003e) {
            str = "Success -> " + this.f14004f;
        } else {
            str = "Failed -> " + this.f14005g;
        }
        return "Promise(" + b() + ": " + str + ")";
    }

    public static g4 a(String str, Object obj) {
        return new g4(str).b(obj);
    }

    public g4 b(Object obj) {
        a(true, obj, (Object) null);
        return this;
    }

    public boolean c() {
        return this.f14002d;
    }

    public boolean d() {
        return this.f14002d && !this.f14003e;
    }

    private Runnable c(Executor executor, b bVar) {
        return new F0.F(12, this, executor, bVar);
    }

    public g4 a(Object obj) {
        a(false, (Object) null, obj);
        return this;
    }

    public String b() {
        String str = this.f14000b;
        return str != null ? str : super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Executor executor, b bVar) {
        try {
            executor.execute(new E(7, this, bVar));
        } catch (Throwable th) {
            a(th);
        }
    }

    public void a(Executor executor, Runnable runnable) {
        a(executor, new F(runnable, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, boolean z3, Object obj, Object obj2) {
        if (z3) {
            runnable.run();
        }
    }

    public void a(Executor executor, a aVar) {
        a(executor, new F(aVar, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, boolean z3, Object obj, Object obj2) {
        if (z3) {
            return;
        }
        aVar.a(obj2);
    }

    public void a(Executor executor, b bVar) {
        Runnable runnableC = c(executor, bVar);
        synchronized (this.f13999a) {
            try {
                if (!this.f14002d) {
                    this.f14001c.add(runnableC);
                } else {
                    runnableC.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object a() {
        g1.a(d());
        return this.f14005g;
    }

    private void a(boolean z3, Object obj, Object obj2) {
        synchronized (this.f13999a) {
            try {
                if (this.f14002d) {
                    return;
                }
                this.f14004f = obj;
                this.f14005g = obj2;
                this.f14003e = z3;
                this.f14002d = true;
                Iterator it = this.f14001c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                this.f14001c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        try {
            bVar.a(this.f14003e, this.f14004f, this.f14005g);
        } catch (Throwable th) {
            a(th);
        }
    }

    private void a(Throwable th) {
        g1.a(th);
        com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.f15684C0;
        if (kVar != null) {
            kVar.E().a("Promise", "PromiseCallback: " + b(), th);
        }
    }
}
