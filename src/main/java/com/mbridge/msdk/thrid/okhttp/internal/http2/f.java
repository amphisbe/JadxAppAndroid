package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.s;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.mbridge.msdk.thrid.okhttp.internal.http.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f28401f = com.mbridge.msdk.thrid.okhttp.internal.c.a("connection", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f28402g = com.mbridge.msdk.thrid.okhttp.internal.c.a("connection", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f28403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.connection.g f28404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f28405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f28406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f28407e;

    public class a extends com.mbridge.msdk.thrid.okio.h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f28408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f28409c;

        public a(s sVar) {
            super(sVar);
            this.f28408b = false;
            this.f28409c = 0L;
        }

        private void a(IOException iOException) {
            if (this.f28408b) {
                return;
            }
            this.f28408b = true;
            f fVar = f.this;
            fVar.f28404b.a(false, fVar, this.f28409c, iOException);
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            try {
                long jB = d().b(cVar, j);
                if (jB > 0) {
                    this.f28409c += jB;
                }
                return jB;
            } catch (IOException e2) {
                a(e2);
                throw e2;
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.h, com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }
    }

    public f(t tVar, r.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, g gVar2) {
        this.f28403a = aVar;
        this.f28404b = gVar;
        this.f28405c = gVar2;
        List<u> listU = tVar.u();
        u uVar = u.H2_PRIOR_KNOWLEDGE;
        this.f28407e = listU.contains(uVar) ? uVar : u.HTTP_2;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public com.mbridge.msdk.thrid.okio.r a(w wVar, long j) {
        return this.f28406d.d();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void b() throws IOException {
        this.f28405c.flush();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void cancel() {
        i iVar = this.f28406d;
        if (iVar != null) {
            iVar.c(b.CANCEL);
        }
    }

    public static List<c> b(w wVar) {
        p pVarC = wVar.c();
        ArrayList arrayList = new ArrayList(pVarC.b() + 4);
        arrayList.add(new c(c.f28371f, wVar.e()));
        arrayList.add(new c(c.f28372g, com.mbridge.msdk.thrid.okhttp.internal.http.i.a(wVar.g())));
        String strA = wVar.a("Host");
        if (strA != null) {
            arrayList.add(new c(c.f28374i, strA));
        }
        arrayList.add(new c(c.f28373h, wVar.g().l()));
        int iB = pVarC.b();
        for (int i7 = 0; i7 < iB; i7++) {
            com.mbridge.msdk.thrid.okio.f fVarC = com.mbridge.msdk.thrid.okio.f.c(pVarC.a(i7).toLowerCase(Locale.US));
            if (!f28401f.contains(fVarC.h())) {
                arrayList.add(new c(fVarC, pVarC.b(i7)));
            }
        }
        return arrayList;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a(w wVar) throws IOException {
        if (this.f28406d != null) {
            return;
        }
        i iVarA = this.f28405c.a(b(wVar), wVar.a() != null);
        this.f28406d = iVarA;
        com.mbridge.msdk.thrid.okio.t tVarH = iVarA.h();
        long jB = this.f28403a.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        tVarH.a(jB, timeUnit);
        this.f28406d.l().a(this.f28403a.c(), timeUnit);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a() throws IOException {
        this.f28406d.d().close();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public y.a a(boolean z3) throws IOException {
        y.a aVarA = a(this.f28406d.j(), this.f28407e);
        if (z3 && com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    public static y.a a(p pVar, u uVar) throws IOException {
        p.a aVar = new p.a();
        int iB = pVar.b();
        com.mbridge.msdk.thrid.okhttp.internal.http.k kVarA = null;
        for (int i7 = 0; i7 < iB; i7++) {
            String strA = pVar.a(i7);
            String strB = pVar.b(i7);
            if (strA.equals(":status")) {
                kVarA = com.mbridge.msdk.thrid.okhttp.internal.http.k.a("HTTP/1.1 " + strB);
            } else if (!f28402g.contains(strA)) {
                com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(aVar, strA, strB);
            }
        }
        if (kVarA != null) {
            return new y.a().a(uVar).a(kVarA.f28331b).a(kVarA.f28332c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public z a(y yVar) throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f28404b;
        gVar.f28296f.responseBodyStart(gVar.f28295e);
        return new com.mbridge.msdk.thrid.okhttp.internal.http.h(yVar.b(CommonGatewayClient.HEADER_CONTENT_TYPE), com.mbridge.msdk.thrid.okhttp.internal.http.e.a(yVar), com.mbridge.msdk.thrid.okio.l.a(new a(this.f28406d.e())));
    }
}
