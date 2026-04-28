package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class a extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f28719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f28720i;

    @Nullable
    static a j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private a f28722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28723g;

    /* JADX INFO: renamed from: com.mbridge.msdk.thrid.okio.a$a, reason: collision with other inner class name */
    public class C0281a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f28724a;

        public C0281a(r rVar) {
            this.f28724a = rVar;
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            u.a(cVar.f28732b, 0L, j);
            while (true) {
                long j9 = 0;
                if (j <= 0) {
                    return;
                }
                o oVar = cVar.f28731a;
                while (true) {
                    if (j9 >= 65536) {
                        break;
                    }
                    j9 += (long) (oVar.f28765c - oVar.f28764b);
                    if (j9 >= j) {
                        j9 = j;
                        break;
                    }
                    oVar = oVar.f28768f;
                }
                a.this.h();
                try {
                    try {
                        this.f28724a.a(cVar, j9);
                        j -= j9;
                        a.this.a(true);
                    } catch (IOException e2) {
                        throw a.this.a(e2);
                    }
                } catch (Throwable th) {
                    a.this.a(false);
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public t b() {
            return a.this;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.h();
            try {
                try {
                    this.f28724a.close();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public void flush() throws IOException {
            a.this.h();
            try {
                try {
                    this.f28724a.flush();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f28724a + ")";
        }
    }

    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r1.j();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.mbridge.msdk.thrid.okio.a> r0 = com.mbridge.msdk.thrid.okio.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.mbridge.msdk.thrid.okio.a r1 = com.mbridge.msdk.thrid.okio.a.g()     // Catch: java.lang.Throwable -> Lb
                if (r1 != 0) goto Ld
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                goto L0
            Lb:
                r1 = move-exception
                goto L1b
            Ld:
                com.mbridge.msdk.thrid.okio.a r2 = com.mbridge.msdk.thrid.okio.a.j     // Catch: java.lang.Throwable -> Lb
                if (r1 != r2) goto L16
                r1 = 0
                com.mbridge.msdk.thrid.okio.a.j = r1     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                return
            L16:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                r1.j()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L1b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f28719h = millis;
        f28720i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private static synchronized void a(a aVar, long j9, boolean z3) {
        try {
            if (j == null) {
                j = new a();
                new c().start();
            }
            long jNanoTime = System.nanoTime();
            if (j9 != 0 && z3) {
                aVar.f28723g = Math.min(j9, aVar.c() - jNanoTime) + jNanoTime;
            } else if (j9 != 0) {
                aVar.f28723g = j9 + jNanoTime;
            } else {
                if (!z3) {
                    throw new AssertionError();
                }
                aVar.f28723g = aVar.c();
            }
            long jB = aVar.b(jNanoTime);
            a aVar2 = j;
            while (true) {
                a aVar3 = aVar2.f28722f;
                if (aVar3 == null || jB < aVar3.b(jNanoTime)) {
                    break;
                } else {
                    aVar2 = aVar2.f28722f;
                }
            }
            aVar.f28722f = aVar2.f28722f;
            aVar2.f28722f = aVar;
            if (aVar2 == j) {
                a.class.notify();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private long b(long j9) {
        return this.f28723g - j9;
    }

    @Nullable
    public static a g() throws InterruptedException {
        a aVar = j.f28722f;
        if (aVar == null) {
            long jNanoTime = System.nanoTime();
            a.class.wait(f28719h);
            if (j.f28722f != null || System.nanoTime() - jNanoTime < f28720i) {
                return null;
            }
            return j;
        }
        long jB = aVar.b(System.nanoTime());
        if (jB > 0) {
            long j9 = jB / 1000000;
            a.class.wait(j9, (int) (jB - (1000000 * j9)));
            return null;
        }
        j.f28722f = aVar.f28722f;
        aVar.f28722f = null;
        return aVar;
    }

    public final void h() {
        if (this.f28721e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jF = f();
        boolean zD = d();
        if (jF != 0 || zD) {
            this.f28721e = true;
            a(this, jF, zD);
        }
    }

    public final boolean i() {
        if (!this.f28721e) {
            return false;
        }
        this.f28721e = false;
        return a(this);
    }

    public void j() {
    }

    public IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f28726a;

        public b(s sVar) {
            this.f28726a = sVar;
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            a.this.h();
            try {
                try {
                    long jB = this.f28726a.b(cVar, j);
                    a.this.a(true);
                    return jB;
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.f28726a.close();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f28726a + ")";
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return a.this;
        }
    }

    private static synchronized boolean a(a aVar) {
        a aVar2 = j;
        while (aVar2 != null) {
            a aVar3 = aVar2.f28722f;
            if (aVar3 == aVar) {
                aVar2.f28722f = aVar.f28722f;
                aVar.f28722f = null;
                return false;
            }
            aVar2 = aVar3;
        }
        return true;
    }

    public final r a(r rVar) {
        return new C0281a(rVar);
    }

    public final s a(s sVar) {
        return new b(sVar);
    }

    public final void a(boolean z3) throws IOException {
        if (i() && z3) {
            throw b((IOException) null);
        }
    }

    public final IOException a(IOException iOException) throws IOException {
        return !i() ? iOException : b(iOException);
    }
}
