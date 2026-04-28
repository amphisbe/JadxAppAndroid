package com.mbridge.msdk.thrid.okhttp.internal.http1;

import com.mbridge.msdk.thrid.okhttp.internal.http.h;
import com.mbridge.msdk.thrid.okhttp.internal.http.k;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.i;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.r;
import com.mbridge.msdk.thrid.okio.s;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.mbridge.msdk.thrid.okhttp.internal.http.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f28333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.connection.g f28334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.e f28335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.d f28336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f28337e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f28338f = 262144;

    public abstract class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final i f28339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f28340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected long f28341c;

        private b() {
            this.f28339a = new i(a.this.f28335c.b());
            this.f28341c = 0L;
        }

        public final void a(boolean z3, IOException iOException) throws IOException {
            a aVar = a.this;
            int i7 = aVar.f28337e;
            if (i7 == 6) {
                return;
            }
            if (i7 != 5) {
                throw new IllegalStateException("state: " + a.this.f28337e);
            }
            aVar.a(this.f28339a);
            a aVar2 = a.this;
            aVar2.f28337e = 6;
            com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = aVar2.f28334b;
            if (gVar != null) {
                gVar.a(!z3, aVar2, this.f28341c, iOException);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public com.mbridge.msdk.thrid.okio.t b() {
            return this.f28339a;
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            try {
                long jB = a.this.f28335c.b(cVar, j);
                if (jB > 0) {
                    this.f28341c += jB;
                }
                return jB;
            } catch (IOException e2) {
                a(false, e2);
                throw e2;
            }
        }
    }

    public final class c implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f28343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28344b;

        public c() {
            this.f28343a = new i(a.this.f28336d.b());
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (this.f28344b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.f28336d.a(j);
            a.this.f28336d.a("\r\n");
            a.this.f28336d.a(cVar, j);
            a.this.f28336d.a("\r\n");
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public com.mbridge.msdk.thrid.okio.t b() {
            return this.f28343a;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f28344b) {
                return;
            }
            this.f28344b = true;
            a.this.f28336d.a("0\r\n\r\n");
            a.this.a(this.f28343a);
            a.this.f28337e = 3;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f28344b) {
                return;
            }
            a.this.f28336d.flush();
        }
    }

    public class d extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final q f28346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f28347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f28348g;

        public d(q qVar) {
            super();
            this.f28347f = -1L;
            this.f28348g = true;
            this.f28346e = qVar;
        }

        private void d() throws IOException {
            if (this.f28347f != -1) {
                a.this.f28335c.c();
            }
            try {
                this.f28347f = a.this.f28335c.i();
                String strTrim = a.this.f28335c.c().trim();
                if (this.f28347f < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f28347f + strTrim + "\"");
                }
                if (this.f28347f == 0) {
                    this.f28348g = false;
                    com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a.this.f28333a.i(), this.f28346e, a.this.f());
                    a(true, null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
            }
            if (this.f28340b) {
                throw new IllegalStateException("closed");
            }
            if (!this.f28348g) {
                return -1L;
            }
            long j9 = this.f28347f;
            if (j9 == 0 || j9 == -1) {
                d();
                if (!this.f28348g) {
                    return -1L;
                }
            }
            long jB = super.b(cVar, Math.min(j, this.f28347f));
            if (jB != -1) {
                this.f28347f -= jB;
                return jB;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f28340b) {
                return;
            }
            if (this.f28348g && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f28340b = true;
        }
    }

    public final class e implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f28350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f28352c;

        public e(long j) {
            this.f28350a = new i(a.this.f28336d.b());
            this.f28352c = j;
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (this.f28351b) {
                throw new IllegalStateException("closed");
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(cVar.size(), 0L, j);
            if (j <= this.f28352c) {
                a.this.f28336d.a(cVar, j);
                this.f28352c -= j;
            } else {
                throw new ProtocolException("expected " + this.f28352c + " bytes but received " + j);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public com.mbridge.msdk.thrid.okio.t b() {
            return this.f28350a;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f28351b) {
                return;
            }
            this.f28351b = true;
            if (this.f28352c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.f28350a);
            a.this.f28337e = 3;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.f28351b) {
                return;
            }
            a.this.f28336d.flush();
        }
    }

    public class f extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f28354e;

        public f(long j) throws IOException {
            super();
            this.f28354e = j;
            if (j == 0) {
                a(true, null);
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
            }
            if (this.f28340b) {
                throw new IllegalStateException("closed");
            }
            long j9 = this.f28354e;
            if (j9 == 0) {
                return -1L;
            }
            long jB = super.b(cVar, Math.min(j9, j));
            if (jB == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j10 = this.f28354e - jB;
            this.f28354e = j10;
            if (j10 == 0) {
                a(true, null);
            }
            return jB;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f28340b) {
                return;
            }
            if (this.f28354e != 0 && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f28340b = true;
        }
    }

    public class g extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f28356e;

        public g() {
            super();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
            }
            if (this.f28340b) {
                throw new IllegalStateException("closed");
            }
            if (this.f28356e) {
                return -1L;
            }
            long jB = super.b(cVar, j);
            if (jB != -1) {
                return jB;
            }
            this.f28356e = true;
            a(true, null);
            return -1L;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f28340b) {
                return;
            }
            if (!this.f28356e) {
                a(false, null);
            }
            this.f28340b = true;
        }
    }

    public a(t tVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
        this.f28333a = tVar;
        this.f28334b = gVar;
        this.f28335c = eVar;
        this.f28336d = dVar;
    }

    private String e() throws IOException {
        String strD = this.f28335c.d(this.f28338f);
        this.f28338f -= (long) strD.length();
        return strD;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public r a(w wVar, long j) {
        if ("chunked".equalsIgnoreCase(wVar.a("Transfer-Encoding"))) {
            return c();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void b() throws IOException {
        this.f28336d.flush();
    }

    public r c() {
        if (this.f28337e == 1) {
            this.f28337e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f28337e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void cancel() {
        com.mbridge.msdk.thrid.okhttp.internal.connection.c cVarC = this.f28334b.c();
        if (cVarC != null) {
            cVarC.d();
        }
    }

    public s d() throws IOException {
        if (this.f28337e != 4) {
            throw new IllegalStateException("state: " + this.f28337e);
        }
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f28334b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f28337e = 5;
        gVar.e();
        return new g();
    }

    public p f() throws IOException {
        p.a aVar = new p.a();
        while (true) {
            String strE = e();
            if (strE.length() == 0) {
                return aVar.a();
            }
            com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(aVar, strE);
        }
    }

    public s b(long j) throws IOException {
        if (this.f28337e == 4) {
            this.f28337e = 5;
            return new f(j);
        }
        throw new IllegalStateException("state: " + this.f28337e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a(w wVar) throws IOException {
        a(wVar.c(), com.mbridge.msdk.thrid.okhttp.internal.http.i.a(wVar, this.f28334b.c().c().b().type()));
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public z a(y yVar) throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f28334b;
        gVar.f28296f.responseBodyStart(gVar.f28295e);
        String strB = yVar.b(CommonGatewayClient.HEADER_CONTENT_TYPE);
        if (!com.mbridge.msdk.thrid.okhttp.internal.http.e.b(yVar)) {
            return new h(strB, 0L, l.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(yVar.b("Transfer-Encoding"))) {
            return new h(strB, -1L, l.a(a(yVar.r().g())));
        }
        long jA = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(yVar);
        if (jA != -1) {
            return new h(strB, jA, l.a(b(jA)));
        }
        return new h(strB, -1L, l.a(d()));
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a() throws IOException {
        this.f28336d.flush();
    }

    public void a(p pVar, String str) throws IOException {
        if (this.f28337e == 0) {
            this.f28336d.a(str).a("\r\n");
            int iB = pVar.b();
            for (int i7 = 0; i7 < iB; i7++) {
                this.f28336d.a(pVar.a(i7)).a(": ").a(pVar.b(i7)).a("\r\n");
            }
            this.f28336d.a("\r\n");
            this.f28337e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f28337e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public y.a a(boolean z3) throws IOException {
        int i7 = this.f28337e;
        if (i7 != 1 && i7 != 3) {
            throw new IllegalStateException("state: " + this.f28337e);
        }
        try {
            k kVarA = k.a(e());
            y.a aVarA = new y.a().a(kVarA.f28330a).a(kVarA.f28331b).a(kVarA.f28332c).a(f());
            if (z3 && kVarA.f28331b == 100) {
                return null;
            }
            if (kVarA.f28331b == 100) {
                this.f28337e = 3;
                return aVarA;
            }
            this.f28337e = 4;
            return aVarA;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.f28334b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public r a(long j) {
        if (this.f28337e == 1) {
            this.f28337e = 2;
            return new e(j);
        }
        throw new IllegalStateException("state: " + this.f28337e);
    }

    public s a(q qVar) throws IOException {
        if (this.f28337e == 4) {
            this.f28337e = 5;
            return new d(qVar);
        }
        throw new IllegalStateException("state: " + this.f28337e);
    }

    public void a(i iVar) {
        com.mbridge.msdk.thrid.okio.t tVarG = iVar.g();
        iVar.a(com.mbridge.msdk.thrid.okio.t.f28774d);
        tVarG.a();
        tVarG.b();
    }
}
