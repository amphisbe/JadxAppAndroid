package Wb;

import Pb.F;
import Pb.N;
import Pb.O;
import Pb.Q;
import Pb.W;
import Pb.X;
import com.ss.texturerender.TextureRenderKeys;
import dc.C3340k;
import dc.H;
import dc.J;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Ub.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f8230g = Qb.c.k("connection", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f8231h = Qb.c.k("connection", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tb.l f8232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ub.g f8233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f8234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile y f8235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O f8236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f8237f;

    public r(N client, Tb.l connection, Ub.g chain, q http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.f8232a = connection;
        this.f8233b = chain;
        this.f8234c = http2Connection;
        List list = client.f6483s;
        O o9 = O.H2_PRIOR_KNOWLEDGE;
        this.f8236e = list.contains(o9) ? o9 : O.HTTP_2;
    }

    @Override // Ub.e
    public final void a() {
        y yVar = this.f8235d;
        Intrinsics.checkNotNull(yVar);
        yVar.f().close();
    }

    @Override // Ub.e
    public final Tb.l b() {
        return this.f8232a;
    }

    @Override // Ub.e
    public final void c(Q request) throws IOException {
        int i7;
        y yVar;
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f8235d != null) {
            return;
        }
        boolean z3 = true;
        boolean z7 = request.f6507d != null;
        Intrinsics.checkNotNullParameter(request, "request");
        Pb.D d9 = request.f6506c;
        ArrayList requestHeaders = new ArrayList(d9.size() + 4);
        requestHeaders.add(new C0636c(C0636c.f8153f, request.f6505b));
        C3340k c3340k = C0636c.f8154g;
        F url = request.f6504a;
        Intrinsics.checkNotNullParameter(url, "url");
        String strB = url.b();
        String strD = url.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        requestHeaders.add(new C0636c(c3340k, strB));
        String strB2 = request.b("Host");
        if (strB2 != null) {
            requestHeaders.add(new C0636c(C0636c.f8156i, strB2));
        }
        requestHeaders.add(new C0636c(C0636c.f8155h, url.f6413a));
        int size = d9.size();
        for (int i9 = 0; i9 < size; i9++) {
            String strG = d9.g(i9);
            Locale locale = Locale.US;
            String strJ = AbstractC4549a.j(locale, "US", strG, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!f8230g.contains(strJ) || (Intrinsics.areEqual(strJ, "te") && Intrinsics.areEqual(d9.j(i9), "trailers"))) {
                requestHeaders.add(new C0636c(strJ, d9.j(i9)));
            }
        }
        q qVar = this.f8234c;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        boolean z10 = !z7;
        synchronized (qVar.f8227w) {
            synchronized (qVar) {
                try {
                    if (qVar.f8211e > 1073741823) {
                        qVar.f(EnumC0635b.REFUSED_STREAM);
                    }
                    if (qVar.f8212f) {
                        throw new C0634a();
                    }
                    i7 = qVar.f8211e;
                    qVar.f8211e = i7 + 2;
                    yVar = new y(i7, qVar, z10, false, null);
                    if (z7 && qVar.f8224t < qVar.f8225u && yVar.f8263e < yVar.f8264f) {
                        z3 = false;
                    }
                    if (yVar.h()) {
                        qVar.f8208b.put(Integer.valueOf(i7), yVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            qVar.f8227w.f(z10, i7, requestHeaders);
        }
        if (z3) {
            qVar.f8227w.flush();
        }
        this.f8235d = yVar;
        if (this.f8237f) {
            y yVar2 = this.f8235d;
            Intrinsics.checkNotNull(yVar2);
            yVar2.e(EnumC0635b.CANCEL);
            throw new IOException("Canceled");
        }
        y yVar3 = this.f8235d;
        Intrinsics.checkNotNull(yVar3);
        x xVar = yVar3.k;
        long j = this.f8233b.f7893g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVar.g(j, timeUnit);
        y yVar4 = this.f8235d;
        Intrinsics.checkNotNull(yVar4);
        yVar4.f8268l.g(this.f8233b.f7894h, timeUnit);
    }

    @Override // Ub.e
    public final void cancel() {
        this.f8237f = true;
        y yVar = this.f8235d;
        if (yVar != null) {
            yVar.e(EnumC0635b.CANCEL);
        }
    }

    @Override // Ub.e
    public final long d(X response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (Ub.f.a(response)) {
            return Qb.c.j(response);
        }
        return 0L;
    }

    @Override // Ub.e
    public final J e(X response) {
        Intrinsics.checkNotNullParameter(response, "response");
        y yVar = this.f8235d;
        Intrinsics.checkNotNull(yVar);
        return yVar.f8267i;
    }

    @Override // Ub.e
    public final W f(boolean z3) throws IOException {
        Pb.D headerBlock;
        y yVar = this.f8235d;
        if (yVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (yVar) {
            yVar.k.h();
            while (yVar.f8265g.isEmpty() && yVar.f8269m == null) {
                try {
                    yVar.k();
                } catch (Throwable th) {
                    yVar.k.k();
                    throw th;
                }
            }
            yVar.k.k();
            if (yVar.f8265g.isEmpty()) {
                IOException iOException = yVar.f8270n;
                if (iOException != null) {
                    throw iOException;
                }
                EnumC0635b enumC0635b = yVar.f8269m;
                Intrinsics.checkNotNull(enumC0635b);
                throw new D(enumC0635b);
            }
            Object objRemoveFirst = yVar.f8265g.removeFirst();
            Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "headersQueue.removeFirst()");
            headerBlock = (Pb.D) objRemoveFirst;
        }
        O protocol = this.f8236e;
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = headerBlock.size();
        Ub.h hVarX = null;
        for (int i7 = 0; i7 < size; i7++) {
            String name = headerBlock.g(i7);
            String value = headerBlock.j(i7);
            if (Intrinsics.areEqual(name, ":status")) {
                hVarX = M4.l.x("HTTP/1.1 " + value);
            } else if (!f8231h.contains(name)) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                arrayList.add(name);
                arrayList.add(mb.u.s0(value).toString());
            }
        }
        if (hVarX == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        W w9 = new W();
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        w9.f6518b = protocol;
        w9.f6519c = hVarX.f7897b;
        String message = hVarX.f7898c;
        Intrinsics.checkNotNullParameter(message, "message");
        w9.f6520d = message;
        w9.c(new Pb.D((String[]) arrayList.toArray(new String[0])));
        if (z3 && w9.f6519c == 100) {
            return null;
        }
        return w9;
    }

    @Override // Ub.e
    public final void g() {
        this.f8234c.flush();
    }

    @Override // Ub.e
    public final H h(Q request, long j) {
        Intrinsics.checkNotNullParameter(request, "request");
        y yVar = this.f8235d;
        Intrinsics.checkNotNull(yVar);
        return yVar.f();
    }
}
