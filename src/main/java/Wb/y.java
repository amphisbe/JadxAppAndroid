package Wb;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f8260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f8265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f8267i;
    public final v j;
    public final x k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x f8268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EnumC0635b f8269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f8270n;

    public y(int i7, q connection, boolean z3, boolean z7, Pb.D d9) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f8259a = i7;
        this.f8260b = connection;
        this.f8264f = connection.f8221q.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f8265g = arrayDeque;
        this.f8267i = new w(this, connection.f8220p.a(), z7);
        this.j = new v(this, z3);
        this.k = new x(this);
        this.f8268l = new x(this);
        if (d9 == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(d9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r2 = this;
            byte[] r0 = Qb.c.f6778a
            monitor-enter(r2)
            Wb.w r0 = r2.f8267i     // Catch: java.lang.Throwable -> L19
            boolean r1 = r0.f8253b     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L1b
            boolean r0 = r0.f8256e     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            Wb.v r0 = r2.j     // Catch: java.lang.Throwable -> L19
            boolean r1 = r0.f8248a     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            boolean r0 = r0.f8250c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
        L17:
            r0 = 1
            goto L1c
        L19:
            r0 = move-exception
            goto L34
        L1b:
            r0 = 0
        L1c:
            boolean r1 = r2.h()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)
            if (r0 == 0) goto L2a
            Wb.b r0 = Wb.EnumC0635b.CANCEL
            r1 = 0
            r2.c(r0, r1)
            goto L33
        L2a:
            if (r1 != 0) goto L33
            Wb.q r0 = r2.f8260b
            int r1 = r2.f8259a
            r0.e(r1)
        L33:
            return
        L34:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.y.a():void");
    }

    public final void b() throws IOException {
        v vVar = this.j;
        if (vVar.f8250c) {
            throw new IOException("stream closed");
        }
        if (vVar.f8248a) {
            throw new IOException("stream finished");
        }
        if (this.f8269m != null) {
            IOException iOException = this.f8270n;
            if (iOException != null) {
                throw iOException;
            }
            EnumC0635b enumC0635b = this.f8269m;
            Intrinsics.checkNotNull(enumC0635b);
            throw new D(enumC0635b);
        }
    }

    public final void c(EnumC0635b statusCode, IOException iOException) {
        Intrinsics.checkNotNullParameter(statusCode, "rstStatusCode");
        if (d(statusCode, iOException)) {
            q qVar = this.f8260b;
            qVar.getClass();
            Intrinsics.checkNotNullParameter(statusCode, "statusCode");
            qVar.f8227w.i(this.f8259a, statusCode);
        }
    }

    public final boolean d(EnumC0635b enumC0635b, IOException iOException) {
        byte[] bArr = Qb.c.f6778a;
        synchronized (this) {
            if (this.f8269m != null) {
                return false;
            }
            this.f8269m = enumC0635b;
            this.f8270n = iOException;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f8267i.f8253b) {
                if (this.j.f8248a) {
                    return false;
                }
            }
            this.f8260b.e(this.f8259a);
            return true;
        }
    }

    public final void e(EnumC0635b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (d(errorCode, null)) {
            this.f8260b.j(this.f8259a, errorCode);
        }
    }

    public final v f() {
        synchronized (this) {
            if (!this.f8266h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z3 = (this.f8259a & 1) == 1;
        this.f8260b.getClass();
        return true == z3;
    }

    public final synchronized boolean h() {
        if (this.f8269m != null) {
            return false;
        }
        w wVar = this.f8267i;
        if (wVar.f8253b || wVar.f8256e) {
            v vVar = this.j;
            if (vVar.f8248a || vVar.f8250c) {
                if (this.f8266h) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void i(Pb.D headers, boolean z3) {
        boolean zH;
        Intrinsics.checkNotNullParameter(headers, "headers");
        byte[] bArr = Qb.c.f6778a;
        synchronized (this) {
            try {
                if (this.f8266h && z3) {
                    this.f8267i.getClass();
                } else {
                    this.f8266h = true;
                    this.f8265g.add(headers);
                }
                if (z3) {
                    this.f8267i.f8253b = true;
                }
                zH = h();
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.f8260b.e(this.f8259a);
    }

    public final synchronized void j(EnumC0635b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f8269m == null) {
            this.f8269m = errorCode;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void k() throws InterruptedIOException {
        try {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
