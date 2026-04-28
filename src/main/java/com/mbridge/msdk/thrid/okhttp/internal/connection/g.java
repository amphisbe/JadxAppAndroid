package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.connection.f;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f28290o = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okhttp.a f28291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f28292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0 f28293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f28294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okhttp.d f28295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f28296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f28297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f28298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f28299i;
    private c j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f28300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f28301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.thrid.okhttp.internal.http.c f28302n;

    public static final class a extends WeakReference<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f28303a;

        public a(g gVar, Object obj) {
            super(gVar);
            this.f28303a = obj;
        }
    }

    public g(h hVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar, Object obj) {
        this.f28294d = hVar;
        this.f28291a = aVar;
        this.f28295e = dVar;
        this.f28296f = nVar;
        this.f28298h = new f(aVar, i(), dVar, nVar);
        this.f28297g = obj;
    }

    private Socket g() {
        if (!f28290o && !Thread.holdsLock(this.f28294d)) {
            throw new AssertionError();
        }
        c cVar = this.j;
        if (cVar == null || !cVar.k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28294d);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(t tVar, r.a aVar, boolean z3) {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http.c cVarA = a(aVar.a(), aVar.b(), aVar.c(), tVar.t(), tVar.z(), z3).a(tVar, aVar, this);
            synchronized (this.f28294d) {
                this.f28302n = cVarA;
            }
            return cVarA;
        } catch (IOException e2) {
            throw new e(e2);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c b() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        synchronized (this.f28294d) {
            cVar = this.f28302n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    public boolean d() {
        f.a aVar;
        return this.f28293c != null || ((aVar = this.f28292b) != null && aVar.b()) || this.f28298h.a();
    }

    public void e() {
        c cVar;
        Socket socketA;
        synchronized (this.f28294d) {
            cVar = this.j;
            socketA = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f28296f.connectionReleased(this.f28295e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket socketA;
        synchronized (this.f28294d) {
            cVar = this.j;
            socketA = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28295e, (IOException) null);
            this.f28296f.connectionReleased(this.f28295e, cVar);
            this.f28296f.callEnd(this.f28295e);
        }
    }

    public a0 h() {
        return this.f28293c;
    }

    public String toString() {
        c cVarC = c();
        return cVarC != null ? cVarC.toString() : this.f28291a.toString();
    }

    public Socket b(c cVar) {
        if (!f28290o && !Thread.holdsLock(this.f28294d)) {
            throw new AssertionError();
        }
        if (this.f28302n == null && this.j.f28275n.size() == 1) {
            Reference<g> reference = this.j.f28275n.get(0);
            Socket socketA = a(true, false, false);
            this.j = cVar;
            cVar.f28275n.add(reference);
            return socketA;
        }
        throw new IllegalStateException();
    }

    private c a(int i7, int i9, int i10, int i11, boolean z3, boolean z7) throws Throwable {
        while (true) {
            c cVarA = a(i7, i9, i10, i11, z3);
            synchronized (this.f28294d) {
                try {
                    if (cVarA.f28273l == 0 && !cVarA.f()) {
                        return cVarA;
                    }
                    if (cVarA.a(z7)) {
                        return cVarA;
                    }
                    e();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private c a(int i7, int i9, int i10, int i11, boolean z3) throws Throwable {
        c cVar;
        Socket socketG;
        c cVar2;
        Socket socketA;
        a0 a0VarC;
        boolean z7;
        boolean z10;
        f.a aVar;
        synchronized (this.f28294d) {
            try {
                if (!this.f28300l) {
                    if (this.f28302n == null) {
                        if (!this.f28301m) {
                            cVar = this.j;
                            socketG = g();
                            cVar2 = this.j;
                            socketA = null;
                            if (cVar2 != null) {
                                cVar = null;
                            } else {
                                cVar2 = null;
                            }
                            if (!this.k) {
                                cVar = null;
                            }
                            if (cVar2 == null) {
                                com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28294d, this.f28291a, this, null);
                                c cVar3 = this.j;
                                if (cVar3 != null) {
                                    z7 = true;
                                    cVar2 = cVar3;
                                    a0VarC = null;
                                } else {
                                    a0VarC = this.f28293c;
                                }
                            } else {
                                a0VarC = null;
                            }
                            z7 = false;
                        } else {
                            throw new IOException("Canceled");
                        }
                    } else {
                        throw new IllegalStateException("codec != null");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketG);
        if (cVar != null) {
            this.f28296f.connectionReleased(this.f28295e, cVar);
        }
        if (z7) {
            this.f28296f.connectionAcquired(this.f28295e, cVar2);
        }
        if (cVar2 != null) {
            this.f28293c = this.j.c();
            return cVar2;
        }
        if (a0VarC != null || ((aVar = this.f28292b) != null && aVar.b())) {
            z10 = false;
        } else {
            this.f28292b = this.f28298h.c();
            z10 = true;
        }
        synchronized (this.f28294d) {
            try {
                if (this.f28301m) {
                    throw new IOException("Canceled");
                }
                if (z10) {
                    List<a0> listA = this.f28292b.a();
                    int size = listA.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            break;
                        }
                        a0 a0Var = listA.get(i12);
                        com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28294d, this.f28291a, this, a0Var);
                        c cVar4 = this.j;
                        if (cVar4 != null) {
                            this.f28293c = a0Var;
                            z7 = true;
                            cVar2 = cVar4;
                            break;
                        }
                        i12++;
                    }
                }
                if (!z7) {
                    if (a0VarC == null) {
                        a0VarC = this.f28292b.c();
                    }
                    this.f28293c = a0VarC;
                    this.f28299i = 0;
                    cVar2 = new c(this.f28294d, a0VarC);
                    a(cVar2, false);
                }
            } finally {
            }
        }
        if (z7) {
            this.f28296f.connectionAcquired(this.f28295e, cVar2);
            return cVar2;
        }
        cVar2.a(i7, i9, i10, i11, z3, this.f28295e, this.f28296f);
        i().a(cVar2.c());
        synchronized (this.f28294d) {
            try {
                this.k = true;
                com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.b(this.f28294d, cVar2);
                if (cVar2.f()) {
                    socketA = com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28294d, this.f28291a, this);
                    cVar2 = this.j;
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        this.f28296f.connectionAcquired(this.f28295e, cVar2);
        return cVar2;
    }

    public void a(boolean z3, com.mbridge.msdk.thrid.okhttp.internal.http.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket socketA;
        boolean z7;
        this.f28296f.responseBodyEnd(this.f28295e, j);
        synchronized (this.f28294d) {
            if (cVar != null) {
                try {
                    if (cVar == this.f28302n) {
                        if (!z3) {
                            this.j.f28273l++;
                        }
                        cVar2 = this.j;
                        socketA = a(z3, false, true);
                        if (this.j != null) {
                            cVar2 = null;
                        }
                        z7 = this.f28300l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.f28302n + " but was " + cVar);
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar2 != null) {
            this.f28296f.connectionReleased(this.f28295e, cVar2);
        }
        if (iOException != null) {
            this.f28296f.callFailed(this.f28295e, com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28295e, iOException));
        } else if (z7) {
            com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(this.f28295e, (IOException) null);
            this.f28296f.callEnd(this.f28295e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.Socket a(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = com.mbridge.msdk.thrid.okhttp.internal.connection.g.f28290o
            if (r0 != 0) goto L13
            com.mbridge.msdk.thrid.okhttp.h r0 = r1.f28294d
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L13:
            r0 = 0
            if (r4 == 0) goto L18
            r1.f28302n = r0
        L18:
            r4 = 1
            if (r3 == 0) goto L1d
            r1.f28300l = r4
        L1d:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r3 = r1.j
            if (r3 == 0) goto L5d
            if (r2 == 0) goto L25
            r3.k = r4
        L25:
            com.mbridge.msdk.thrid.okhttp.internal.http.c r2 = r1.f28302n
            if (r2 != 0) goto L5d
            boolean r2 = r1.f28300l
            if (r2 != 0) goto L31
            boolean r2 = r3.k
            if (r2 == 0) goto L5d
        L31:
            r1.a(r3)
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            java.util.List<java.lang.ref.Reference<com.mbridge.msdk.thrid.okhttp.internal.connection.g>> r2 = r2.f28275n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            long r3 = java.lang.System.nanoTime()
            r2.f28276o = r3
            com.mbridge.msdk.thrid.okhttp.internal.a r2 = com.mbridge.msdk.thrid.okhttp.internal.a.f28227a
            com.mbridge.msdk.thrid.okhttp.h r3 = r1.f28294d
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r4 = r1.j
            boolean r2 = r2.a(r3, r4)
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            java.net.Socket r2 = r2.g()
            goto L5a
        L59:
            r2 = r0
        L5a:
            r1.j = r0
            r0 = r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.a(boolean, boolean, boolean):java.net.Socket");
    }

    public void a() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        c cVar2;
        synchronized (this.f28294d) {
            this.f28301m = true;
            cVar = this.f28302n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    public void a(IOException iOException) {
        c cVar;
        boolean z3;
        Socket socketA;
        synchronized (this.f28294d) {
            try {
                cVar = null;
                if (iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.n) {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = ((com.mbridge.msdk.thrid.okhttp.internal.http2.n) iOException).f28530a;
                    if (bVar == com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM) {
                        int i7 = this.f28299i + 1;
                        this.f28299i = i7;
                        if (i7 > 1) {
                            this.f28293c = null;
                            z3 = true;
                        }
                        z3 = false;
                    } else {
                        if (bVar != com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL) {
                            this.f28293c = null;
                            z3 = true;
                        }
                        z3 = false;
                    }
                } else {
                    c cVar2 = this.j;
                    if (cVar2 != null && (!cVar2.f() || (iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a))) {
                        if (this.j.f28273l == 0) {
                            a0 a0Var = this.f28293c;
                            if (a0Var != null && iOException != null) {
                                this.f28298h.a(a0Var, iOException);
                            }
                            this.f28293c = null;
                        }
                        z3 = true;
                    }
                    z3 = false;
                }
                c cVar3 = this.j;
                socketA = a(z3, false, true);
                if (this.j == null && this.k) {
                    cVar = cVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f28296f.connectionReleased(this.f28295e, cVar);
        }
    }

    public void a(c cVar, boolean z3) {
        if (!f28290o && !Thread.holdsLock(this.f28294d)) {
            throw new AssertionError();
        }
        if (this.j == null) {
            this.j = cVar;
            this.k = z3;
            cVar.f28275n.add(new a(this, this.f28297g));
            return;
        }
        throw new IllegalStateException();
    }

    private void a(c cVar) {
        int size = cVar.f28275n.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (cVar.f28275n.get(i7).get() == this) {
                cVar.f28275n.remove(i7);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
