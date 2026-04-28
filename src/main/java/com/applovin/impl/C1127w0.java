package com.applovin.impl;

import android.os.Handler;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.applovin.impl.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1127w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f16210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f16211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f16212c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f16213d = new AtomicInteger();

    /* JADX INFO: renamed from: com.applovin.impl.w0$b */
    public interface b {
        void a();

        boolean b();
    }

    /* JADX INFO: renamed from: com.applovin.impl.w0$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f16215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f16216c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            String str = this.f16214a;
            String str2 = ((c) obj).f16214a;
            return str != null ? str.equalsIgnoreCase(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.f16214a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CountdownProxy{identifier='" + this.f16214a + "', countdownStepMillis=" + this.f16216c + '}';
        }

        private c(String str, long j, b bVar) {
            this.f16214a = str;
            this.f16216c = j;
            this.f16215b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b a() {
            return this.f16215b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long b() {
            return this.f16216c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            return this.f16214a;
        }
    }

    public C1127w0(Handler handler, com.applovin.impl.sdk.k kVar) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f16211b = handler;
        this.f16210a = kVar.O();
    }

    public void b() {
        HashSet<c> hashSet = new HashSet(this.f16212c);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16210a.a("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int iIncrementAndGet = this.f16213d.incrementAndGet();
        for (c cVar : hashSet) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16210a.a("CountdownManager", "Starting countdown: " + cVar.c() + " for generation " + iIncrementAndGet + "...");
            }
            a(cVar, iIncrementAndGet);
        }
    }

    public void c() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16210a.a("CountdownManager", "Stopping countdowns...");
        }
        this.f16213d.incrementAndGet();
        this.f16211b.removeCallbacksAndMessages(null);
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16210a.a("CountdownManager", "Removing all countdowns...");
        }
        c();
        this.f16212c.clear();
    }

    public void a(String str, long j, b bVar) {
        if (j > 0) {
            if (this.f16211b != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    Z1.a.y("Adding countdown: ", str, this.f16210a, "CountdownManager");
                }
                this.f16212c.add(new c(str, j, bVar));
                return;
            }
            throw new IllegalArgumentException("No handler specified.");
        }
        throw new IllegalArgumentException("Invalid step specified.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(c cVar, int i7) {
        b bVarA = cVar.a();
        if (bVarA.b()) {
            if (this.f16213d.get() == i7) {
                try {
                    bVarA.a();
                    a(cVar, i7);
                    return;
                } catch (Throwable th) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f16210a.a("CountdownManager", "Encountered error on countdown step for: " + cVar.c(), th);
                    }
                    a();
                    return;
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f16210a.k("CountdownManager", "Killing duplicate countdown from previous generation: " + cVar.c());
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16210a.a("CountdownManager", "Ending countdown for " + cVar.c());
        }
    }

    private void a(c cVar, int i7) {
        this.f16211b.postDelayed(new S0(this, i7, 0, cVar), cVar.b());
    }
}
