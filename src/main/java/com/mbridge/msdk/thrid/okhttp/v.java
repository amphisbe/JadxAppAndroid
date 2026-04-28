package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class v implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f28673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.http.j f28674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.a f28675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f28676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final w f28677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f28678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28679g;

    public class a extends com.mbridge.msdk.thrid.okio.a {
        public a() {
        }

        @Override // com.mbridge.msdk.thrid.okio.a
        public void j() {
            v.this.cancel();
        }
    }

    public final class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ boolean f28680c = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f28681b;

        public void a(ExecutorService executorService) {
            if (!f28680c && Thread.holdsLock(this.f28681b.f28673a.j())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    this.f28681b.f28676d.callFailed(this.f28681b, interruptedIOException);
                    throw null;
                }
            } catch (Throwable th) {
                this.f28681b.f28673a.j().a(this);
                throw th;
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            boolean z3;
            Throwable th;
            this.f28681b.f28675c.h();
            try {
                try {
                    this.f28681b.c();
                } catch (IOException e2) {
                    this.f28681b.f28676d.callFailed(this.f28681b, this.f28681b.a(e2));
                    throw null;
                } catch (Throwable th2) {
                    z3 = false;
                    th = th2;
                }
                try {
                    throw null;
                } catch (Throwable th3) {
                    th = th3;
                    z3 = true;
                    this.f28681b.cancel();
                    if (z3) {
                        throw th;
                    }
                    new IOException("canceled due to " + th);
                    throw null;
                }
            } catch (Throwable th4) {
                this.f28681b.f28673a.j().a(this);
                throw th4;
            }
        }

        public v c() {
            return this.f28681b;
        }

        public String d() {
            return this.f28681b.f28677e.g().g();
        }
    }

    private v(t tVar, w wVar, boolean z3) {
        this.f28673a = tVar;
        this.f28677e = wVar;
        this.f28678f = z3;
        this.f28674b = new com.mbridge.msdk.thrid.okhttp.internal.http.j(tVar, z3);
        a aVar = new a();
        this.f28675c = aVar;
        aVar.a(tVar.b(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v clone() {
        return a(this.f28673a, this.f28677e, this.f28678f);
    }

    public y c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f28673a.p());
        arrayList.add(this.f28674b);
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.a(this.f28673a.i()));
        this.f28673a.q();
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.cache.a(null));
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.connection.a(this.f28673a));
        if (!this.f28678f) {
            arrayList.addAll(this.f28673a.r());
        }
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.b(this.f28678f));
        y yVarA = new com.mbridge.msdk.thrid.okhttp.internal.http.g(arrayList, null, null, null, 0, this.f28677e, this, this.f28676d, this.f28673a.e(), this.f28673a.y(), this.f28673a.C()).a(this.f28677e);
        if (!this.f28674b.b()) {
            return yVarA;
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(yVarA);
        throw new IOException("Canceled");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public void cancel() {
        this.f28674b.a();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public y d() throws IOException {
        synchronized (this) {
            if (this.f28679g) {
                throw new IllegalStateException("Already Executed");
            }
            this.f28679g = true;
        }
        a();
        this.f28675c.h();
        this.f28676d.callStart(this);
        try {
            try {
                this.f28673a.j().a(this);
                y yVarC = c();
                if (yVarC != null) {
                    return yVarC;
                }
                throw new IOException("Canceled");
            } catch (IOException e2) {
                IOException iOExceptionA = a(e2);
                this.f28676d.callFailed(this, iOExceptionA);
                throw iOExceptionA;
            }
        } finally {
            this.f28673a.j().b(this);
        }
        this.f28673a.j().b(this);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public boolean h() {
        return this.f28674b.b();
    }

    public static v a(t tVar, w wVar, boolean z3) {
        v vVar = new v(tVar, wVar, z3);
        vVar.f28676d = tVar.l().a(vVar);
        return vVar;
    }

    public IOException a(IOException iOException) {
        if (!this.f28675c.i()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private void a() {
        this.f28674b.a(com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("response.body().close()"));
    }
}
