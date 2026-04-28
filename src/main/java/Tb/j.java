package Tb;

import Pb.AbstractC0616y;
import Pb.C0611t;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.N;
import Pb.Q;
import Pb.X;
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements InterfaceC0602j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f7648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f7649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f7650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0616y f7651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f7652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f7653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f7655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f7656i;
    public boolean j;
    public e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f7660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile e f7661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile l f7662q;

    public j(N client, Q originalRequest) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.f7648a = client;
        this.f7649b = originalRequest;
        this.f7650c = (m) client.f6468b.f6940b;
        this.f7651d = client.f6471e.create(this);
        i iVar = new i(this);
        iVar.g(client.f6487w, TimeUnit.MILLISECONDS);
        this.f7652e = iVar;
        this.f7653f = new AtomicBoolean();
        this.f7659n = true;
    }

    public final void a(l connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        byte[] bArr = Qb.c.f6778a;
        if (this.f7656i != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f7656i = connection;
        connection.f7676p.add(new h(this, this.f7654g));
    }

    public final IOException b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketJ;
        byte[] bArr = Qb.c.f6778a;
        l lVar = this.f7656i;
        if (lVar != null) {
            synchronized (lVar) {
                socketJ = j();
            }
            if (this.f7656i == null) {
                if (socketJ != null) {
                    Qb.c.d(socketJ);
                }
                this.f7651d.connectionReleased(this, lVar);
            } else if (socketJ != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.j && this.f7652e.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            AbstractC0616y abstractC0616y = this.f7651d;
            Intrinsics.checkNotNull(interruptedIOException);
            abstractC0616y.callFailed(this, interruptedIOException);
        } else {
            this.f7651d.callEnd(this);
        }
        return interruptedIOException;
    }

    public final void c(InterfaceC0603k responseCallback) {
        g other;
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.f7653f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        Yb.n nVar = Yb.n.f8716a;
        this.f7654g = Yb.n.f8716a.g();
        this.f7651d.callStart(this);
        C0611t c0611t = this.f7648a.f6467a;
        g call = new g(this, responseCallback);
        c0611t.getClass();
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (c0611t) {
            c0611t.f6642b.add(call);
            String str = this.f7649b.f6504a.f6416d;
            Iterator it = c0611t.f6643c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = c0611t.f6642b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            other = null;
                            break;
                        } else {
                            other = (g) it2.next();
                            if (Intrinsics.areEqual(other.f7645c.f7649b.f6504a.f6416d, str)) {
                                break;
                            }
                        }
                    }
                } else {
                    other = (g) it.next();
                    if (Intrinsics.areEqual(other.f7645c.f7649b.f6504a.f6416d, str)) {
                        break;
                    }
                }
            }
            if (other != null) {
                Intrinsics.checkNotNullParameter(other, "other");
                call.f7644b = other.f7644b;
            }
        }
        c0611t.c();
    }

    public final void cancel() {
        Socket socket;
        if (this.f7660o) {
            return;
        }
        this.f7660o = true;
        e eVar = this.f7661p;
        if (eVar != null) {
            eVar.f7630d.cancel();
        }
        l lVar = this.f7662q;
        if (lVar != null && (socket = lVar.f7665c) != null) {
            Qb.c.d(socket);
        }
        this.f7651d.canceled(this);
    }

    public final Object clone() {
        return new j(this.f7648a, this.f7649b);
    }

    public final X e() {
        if (!this.f7653f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f7652e.h();
        Yb.n nVar = Yb.n.f8716a;
        this.f7654g = Yb.n.f8716a.g();
        this.f7651d.callStart(this);
        try {
            C0611t c0611t = this.f7648a.f6467a;
            synchronized (c0611t) {
                Intrinsics.checkNotNullParameter(this, "call");
                c0611t.f6644d.add(this);
            }
            return g();
        } finally {
            C0611t c0611t2 = this.f7648a.f6467a;
            c0611t2.getClass();
            Intrinsics.checkNotNullParameter(this, NotificationCompat.CATEGORY_CALL);
            c0611t2.a(c0611t2.f6644d, this);
        }
    }

    public final void f(boolean z3) {
        e eVar;
        synchronized (this) {
            if (!this.f7659n) {
                throw new IllegalStateException("released");
            }
        }
        if (z3 && (eVar = this.f7661p) != null) {
            eVar.f7630d.cancel();
            eVar.f7627a.h(eVar, true, true, null);
        }
        this.k = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Pb.X g() throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            Pb.N r0 = r11.f7648a
            java.util.List r0 = r0.f6469c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            K9.r.o0(r0, r2)
            Ub.a r0 = new Ub.a
            Pb.N r1 = r11.f7648a
            r0.<init>(r1)
            r2.add(r0)
            Ub.a r0 = new Ub.a
            Pb.N r1 = r11.f7648a
            Pb.s r1 = r1.j
            r0.<init>(r1)
            r2.add(r0)
            Rb.b r0 = new Rb.b
            Pb.N r1 = r11.f7648a
            Pb.g r1 = r1.k
            r0.<init>(r1)
            r2.add(r0)
            Tb.a r0 = Tb.a.f7611a
            r2.add(r0)
            Pb.N r0 = r11.f7648a
            java.util.List r0 = r0.f6470d
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            K9.r.o0(r0, r2)
            Ub.b r0 = new Ub.b
            r0.<init>()
            r2.add(r0)
            Ub.g r9 = new Ub.g
            Pb.Q r5 = r11.f7649b
            Pb.N r0 = r11.f7648a
            int r6 = r0.f6488x
            int r7 = r0.f6489y
            int r8 = r0.f6490z
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            Pb.Q r2 = r11.f7649b     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            Pb.X r2 = r9.b(r2)     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            boolean r3 = r11.f7660o     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            if (r3 != 0) goto L69
            r11.i(r0)
            return r2
        L69:
            Qb.c.c(r2)     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
            throw r2     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L76
        L74:
            r2 = move-exception
            goto L86
        L76:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r11.i(r1)     // Catch: java.lang.Throwable -> L82
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)     // Catch: java.lang.Throwable -> L82
            throw r1     // Catch: java.lang.Throwable -> L82
        L82:
            r1 = move-exception
            r10 = r2
            r2 = r1
            r1 = r10
        L86:
            if (r1 != 0) goto L8b
            r11.i(r0)
        L8b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Tb.j.g():Pb.X");
    }

    public final IOException h(e exchange, boolean z3, boolean z7, IOException iOException) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (!Intrinsics.areEqual(exchange, this.f7661p)) {
            return iOException;
        }
        synchronized (this) {
            z10 = false;
            if (z3) {
                try {
                    if (!this.f7657l) {
                        if (z7 || !this.f7658m) {
                            z11 = false;
                        }
                    }
                    if (z3) {
                        this.f7657l = false;
                    }
                    if (z7) {
                        this.f7658m = false;
                    }
                    boolean z12 = this.f7657l;
                    boolean z13 = (z12 || this.f7658m) ? false : true;
                    if (!z12 && !this.f7658m) {
                        if (!this.f7659n) {
                            z10 = true;
                        }
                    }
                    z11 = z10;
                    z10 = z13;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z7) {
                }
                z11 = false;
            }
        }
        if (z10) {
            this.f7661p = null;
            l lVar = this.f7656i;
            if (lVar != null) {
                synchronized (lVar) {
                    lVar.f7673m++;
                }
            }
        }
        return z11 ? b(iOException) : iOException;
    }

    public final IOException i(IOException iOException) {
        boolean z3;
        synchronized (this) {
            z3 = false;
            if (this.f7659n) {
                this.f7659n = false;
                if (!this.f7657l) {
                    if (!this.f7658m) {
                        z3 = true;
                    }
                }
            }
        }
        return z3 ? b(iOException) : iOException;
    }

    public final Socket j() {
        l connection = this.f7656i;
        Intrinsics.checkNotNull(connection);
        byte[] bArr = Qb.c.f6778a;
        ArrayList arrayList = connection.f7676p;
        Iterator it = arrayList.iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            }
            if (Intrinsics.areEqual(((Reference) it.next()).get(), this)) {
                break;
            }
            i7++;
        }
        if (i7 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i7);
        this.f7656i = null;
        if (arrayList.isEmpty()) {
            connection.f7677q = System.nanoTime();
            m mVar = this.f7650c;
            mVar.getClass();
            Intrinsics.checkNotNullParameter(connection, "connection");
            byte[] bArr2 = Qb.c.f6778a;
            boolean z3 = connection.j;
            Sb.b bVar = mVar.f7679b;
            if (z3) {
                connection.j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = mVar.f7681d;
                concurrentLinkedQueue.remove(connection);
                if (concurrentLinkedQueue.isEmpty()) {
                    bVar.a();
                }
                Socket socket = connection.f7666d;
                Intrinsics.checkNotNull(socket);
                return socket;
            }
            bVar.c(mVar.f7680c, 0L);
        }
        return null;
    }
}
