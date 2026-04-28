package com.mbridge.msdk.thrid.okhttp.internal.http2;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.thrid.okhttp.internal.http2.h;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final /* synthetic */ boolean f28411A = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ExecutorService f28412z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Http2Connection", true));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f28413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f28414b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f28416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f28417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f28418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ScheduledExecutorService f28420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExecutorService f28421i;
    final com.mbridge.msdk.thrid.okhttp.internal.http2.l j;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f28429s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final m f28431u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Socket f28432v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.http2.j f28433w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final l f28434x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Set<Integer> f28435y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> f28415c = new LinkedHashMap();
    private long k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f28422l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f28423m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f28424n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f28425o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f28426p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f28427q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f28428r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    m f28430t = new m();

    public class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.b f28437c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            super(str, objArr);
            this.f28436b = i7;
            this.f28437c = bVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                g.this.b(this.f28436b, this.f28437c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    public class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f28440c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i7, long j) {
            super(str, objArr);
            this.f28439b = i7;
            this.f28440c = j;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                g.this.f28433w.a(this.f28439b, this.f28440c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    public class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.a(false, 2, 0);
        }
    }

    public class d extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f28444c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, int i7, List list) {
            super(str, objArr);
            this.f28443b = i7;
            this.f28444c = list;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            if (g.this.j.a(this.f28443b, this.f28444c)) {
                try {
                    g.this.f28433w.a(this.f28443b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                    synchronized (g.this) {
                        g.this.f28435y.remove(Integer.valueOf(this.f28443b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    public class e extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f28447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28448d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, int i7, List list, boolean z3) {
            super(str, objArr);
            this.f28446b = i7;
            this.f28447c = list;
            this.f28448d = z3;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            boolean zA = g.this.j.a(this.f28446b, this.f28447c, this.f28448d);
            if (zA) {
                try {
                    g.this.f28433w.a(this.f28446b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zA || this.f28448d) {
                synchronized (g.this) {
                    g.this.f28435y.remove(Integer.valueOf(this.f28446b));
                }
            }
        }
    }

    public class f extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okio.c f28451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f28452d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f28453e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, int i7, com.mbridge.msdk.thrid.okio.c cVar, int i9, boolean z3) {
            super(str, objArr);
            this.f28450b = i7;
            this.f28451c = cVar;
            this.f28452d = i9;
            this.f28453e = z3;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                boolean zA = g.this.j.a(this.f28450b, this.f28451c, this.f28452d, this.f28453e);
                if (zA) {
                    g.this.f28433w.a(this.f28450b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                }
                if (zA || this.f28453e) {
                    synchronized (g.this) {
                        g.this.f28435y.remove(Integer.valueOf(this.f28450b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.thrid.okhttp.internal.http2.g$g, reason: collision with other inner class name */
    public class C0279g extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.b f28456c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0279g(String str, Object[] objArr, int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            super(str, objArr);
            this.f28455b = i7;
            this.f28456c = bVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.j.a(this.f28455b, this.f28456c);
            synchronized (g.this) {
                g.this.f28435y.remove(Integer.valueOf(this.f28455b));
            }
        }
    }

    public final class i extends com.mbridge.msdk.thrid.okhttp.internal.b {
        public i() {
            super("OkHttp %s ping", g.this.f28416d);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            boolean z3;
            synchronized (g.this) {
                if (g.this.f28422l < g.this.k) {
                    z3 = true;
                } else {
                    g.e(g.this);
                    z3 = false;
                }
            }
            if (z3) {
                g.this.h();
            } else {
                g.this.a(false, 1, 0);
            }
        }
    }

    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f28467a = new a();

        public static class a extends j {
            @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.g.j
            public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) throws IOException {
                iVar.a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
            }
        }

        public void a(g gVar) {
        }

        public abstract void a(com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) throws IOException;
    }

    public final class k extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f28468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f28469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f28470d;

        public k(boolean z3, int i7, int i9) {
            super("OkHttp %s ping %08x%08x", g.this.f28416d, Integer.valueOf(i7), Integer.valueOf(i9));
            this.f28468b = z3;
            this.f28469c = i7;
            this.f28470d = i9;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.a(this.f28468b, this.f28469c, this.f28470d);
        }
    }

    public class l extends com.mbridge.msdk.thrid.okhttp.internal.b implements h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.mbridge.msdk.thrid.okhttp.internal.http2.h f28472b;

        public class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.i f28474b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) {
                super(str, objArr);
                this.f28474b = iVar;
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                try {
                    g.this.f28414b.a(this.f28474b);
                } catch (IOException e2) {
                    com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(4, "Http2Connection.Listener failure for " + g.this.f28416d, e2);
                    try {
                        this.f28474b.a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f28476b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m f28477c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object[] objArr, boolean z3, m mVar) {
                super(str, objArr);
                this.f28476b = z3;
                this.f28477c = mVar;
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                l.this.b(this.f28476b, this.f28477c);
            }
        }

        public class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
            public c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                g gVar = g.this;
                gVar.f28414b.a(gVar);
            }
        }

        public l(com.mbridge.msdk.thrid.okhttp.internal.http2.h hVar) {
            super("OkHttp %s", g.this.f28416d);
            this.f28472b = hVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() throws Throwable {
            Throwable th;
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar;
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar2 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.INTERNAL_ERROR;
            try {
                try {
                    this.f28472b.a(this);
                    while (this.f28472b.a(false, (h.b) this)) {
                    }
                    bVar = com.mbridge.msdk.thrid.okhttp.internal.http2.b.NO_ERROR;
                } catch (IOException unused) {
                    bVar = bVar2;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVar2;
                    try {
                        g.this.a(bVar, bVar2);
                    } catch (IOException unused2) {
                    }
                    com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28472b);
                    throw th;
                }
                try {
                    try {
                        g.this.a(bVar, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                    } catch (Throwable th3) {
                        th = th3;
                        g.this.a(bVar, bVar2);
                        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28472b);
                        throw th;
                    }
                } catch (IOException unused3) {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar3 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR;
                    g.this.a(bVar3, bVar3);
                }
            } catch (IOException unused4) {
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28472b);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i7, int i9, int i10, boolean z3) {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z3, int i7, com.mbridge.msdk.thrid.okio.e eVar, int i9) throws IOException {
            if (g.this.b(i7)) {
                g.this.a(i7, eVar, i9, z3);
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i7);
            if (iVarA == null) {
                g.this.c(i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                long j = i9;
                g.this.g(j);
                eVar.skip(j);
                return;
            }
            iVarA.a(eVar, i9);
            if (z3) {
                iVarA.i();
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z3, int i7, int i9, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
            if (g.this.b(i7)) {
                g.this.b(i7, list, z3);
                return;
            }
            synchronized (g.this) {
                try {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i7);
                    if (iVarA == null) {
                        if (g.this.f28419g) {
                            return;
                        }
                        g gVar = g.this;
                        if (i7 <= gVar.f28417e) {
                            return;
                        }
                        if (i7 % 2 == gVar.f28418f % 2) {
                            return;
                        }
                        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar = new com.mbridge.msdk.thrid.okhttp.internal.http2.i(i7, g.this, false, z3, com.mbridge.msdk.thrid.okhttp.internal.c.b(list));
                        g gVar2 = g.this;
                        gVar2.f28417e = i7;
                        gVar2.f28415c.put(Integer.valueOf(i7), iVar);
                        g.f28412z.execute(new a("OkHttp %s stream %d", new Object[]{g.this.f28416d, Integer.valueOf(i7)}, iVar));
                        return;
                    }
                    iVarA.a(list);
                    if (z3) {
                        iVarA.i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(boolean z3, m mVar) {
            com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr;
            long j;
            synchronized (g.this.f28433w) {
                synchronized (g.this) {
                    try {
                        int iC = g.this.f28431u.c();
                        if (z3) {
                            g.this.f28431u.a();
                        }
                        g.this.f28431u.a(mVar);
                        int iC2 = g.this.f28431u.c();
                        iVarArr = null;
                        if (iC2 == -1 || iC2 == iC) {
                            j = 0;
                        } else {
                            j = iC2 - iC;
                            if (!g.this.f28415c.isEmpty()) {
                                iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) g.this.f28415c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[g.this.f28415c.size()]);
                            }
                        }
                    } finally {
                    }
                }
                try {
                    g gVar = g.this;
                    gVar.f28433w.a(gVar.f28431u);
                } catch (IOException unused) {
                    g.this.h();
                }
            }
            if (iVarArr != null) {
                for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(j);
                    }
                }
            }
            g.f28412z.execute(new c("OkHttp %s settings", g.this.f28416d));
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            if (g.this.b(i7)) {
                g.this.a(i7, bVar);
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarC = g.this.c(i7);
            if (iVarC != null) {
                iVarC.d(bVar);
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z3, m mVar) {
            try {
                g.this.f28420h.execute(new b("OkHttp %s ACK Settings", new Object[]{g.this.f28416d}, z3, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z3, int i7, int i9) {
            if (!z3) {
                try {
                    g.this.f28420h.execute(g.this.new k(true, i7, i9));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (g.this) {
                try {
                    if (i7 == 1) {
                        g.c(g.this);
                    } else if (i7 == 2) {
                        g.h(g.this);
                    } else if (i7 == 3) {
                        g.i(g.this);
                        g.this.notifyAll();
                    }
                } finally {
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okio.f fVar) {
            com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr;
            fVar.e();
            synchronized (g.this) {
                iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) g.this.f28415c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[g.this.f28415c.size()]);
                g.this.f28419g = true;
            }
            for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                if (iVar.c() > i7 && iVar.f()) {
                    iVar.d(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
                    g.this.c(iVar.c());
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i7, long j) {
            if (i7 == 0) {
                synchronized (g.this) {
                    g gVar = g.this;
                    gVar.f28429s += j;
                    gVar.notifyAll();
                }
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i7);
            if (iVarA != null) {
                synchronized (iVarA) {
                    iVarA.a(j);
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i7, int i9, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
            g.this.a(i9, list);
        }
    }

    public g(h hVar) {
        m mVar = new m();
        this.f28431u = mVar;
        this.f28435y = new LinkedHashSet();
        this.j = hVar.f28463f;
        boolean z3 = hVar.f28464g;
        this.f28413a = z3;
        this.f28414b = hVar.f28462e;
        int i7 = z3 ? 1 : 2;
        this.f28418f = i7;
        if (z3) {
            this.f28418f = i7 + 2;
        }
        if (z3) {
            this.f28430t.a(7, 16777216);
        }
        String str = hVar.f28459b;
        this.f28416d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Writer", str), false));
        this.f28420h = scheduledThreadPoolExecutor;
        if (hVar.f28465h != 0) {
            i iVar = new i();
            long j9 = hVar.f28465h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, j9, j9, TimeUnit.MILLISECONDS);
        }
        this.f28421i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Push Observer", str), true));
        mVar.a(7, ExifInterface.COLOR_SPACE_UNCALIBRATED);
        mVar.a(5, 16384);
        this.f28429s = mVar.c();
        this.f28432v = hVar.f28458a;
        this.f28433w = new com.mbridge.msdk.thrid.okhttp.internal.http2.j(hVar.f28461d, z3);
        this.f28434x = new l(new com.mbridge.msdk.thrid.okhttp.internal.http2.h(hVar.f28460c, z3));
    }

    public static /* synthetic */ long c(g gVar) {
        long j9 = gVar.f28422l;
        gVar.f28422l = 1 + j9;
        return j9;
    }

    public static /* synthetic */ long e(g gVar) {
        long j9 = gVar.k;
        gVar.k = 1 + j9;
        return j9;
    }

    public static /* synthetic */ long h(g gVar) {
        long j9 = gVar.f28424n;
        gVar.f28424n = 1 + j9;
        return j9;
    }

    public static /* synthetic */ long i(g gVar) {
        long j9 = gVar.f28426p;
        gVar.f28426p = 1 + j9;
        return j9;
    }

    public boolean b(int i7) {
        return i7 != 0 && (i7 & 1) == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.NO_ERROR, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
    }

    public void flush() throws IOException {
        this.f28433w.flush();
    }

    public synchronized int k() {
        return this.f28431u.b(Integer.MAX_VALUE);
    }

    public void l() {
        synchronized (this) {
            try {
                long j9 = this.f28424n;
                long j10 = this.f28423m;
                if (j9 < j10) {
                    return;
                }
                this.f28423m = j10 + 1;
                this.f28427q = System.nanoTime() + 1000000000;
                try {
                    this.f28420h.execute(new c("OkHttp %s ping", this.f28416d));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m() throws IOException {
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR;
            a(bVar, bVar);
        } catch (IOException unused) {
        }
    }

    public synchronized com.mbridge.msdk.thrid.okhttp.internal.http2.i c(int i7) {
        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarRemove;
        iVarRemove = this.f28415c.remove(Integer.valueOf(i7));
        notifyAll();
        return iVarRemove;
    }

    public synchronized boolean f(long j9) {
        if (this.f28419g) {
            return false;
        }
        if (this.f28424n < this.f28423m) {
            if (j9 >= this.f28427q) {
                return false;
            }
        }
        return true;
    }

    public synchronized void g(long j9) {
        long j10 = this.f28428r + j9;
        this.f28428r = j10;
        if (j10 >= this.f28430t.c() / 2) {
            a(0, this.f28428r);
            this.f28428r = 0L;
        }
    }

    public synchronized com.mbridge.msdk.thrid.okhttp.internal.http2.i a(int i7) {
        return this.f28415c.get(Integer.valueOf(i7));
    }

    public void b(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) throws IOException {
        this.f28433w.a(i7, bVar);
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Socket f28458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f28459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        com.mbridge.msdk.thrid.okio.e f28460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.mbridge.msdk.thrid.okio.d f28461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        j f28462e = j.f28467a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.internal.http2.l f28463f = com.mbridge.msdk.thrid.okhttp.internal.http2.l.f28527a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f28464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f28465h;

        public h(boolean z3) {
            this.f28464g = z3;
        }

        public h a(Socket socket, String str, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
            this.f28458a = socket;
            this.f28459b = str;
            this.f28460c = eVar;
            this.f28461d = dVar;
            return this;
        }

        public h a(j jVar) {
            this.f28462e = jVar;
            return this;
        }

        public h a(int i7) {
            this.f28465h = i7;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http2.i a(List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z3) throws IOException {
        return a(0, list, z3);
    }

    public void b(int i7, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z3) {
        try {
            a(new e("OkHttp %s Push Headers[%s]", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, list, z3));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void c(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        try {
            this.f28420h.execute(new a("OkHttp %s stream %d", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    private com.mbridge.msdk.thrid.okhttp.internal.http2.i a(int i7, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z3) throws IOException {
        int i9;
        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar;
        boolean z7;
        boolean z10 = !z3;
        synchronized (this.f28433w) {
            try {
                synchronized (this) {
                    try {
                        if (this.f28418f > 1073741823) {
                            a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
                        }
                        if (!this.f28419g) {
                            i9 = this.f28418f;
                            this.f28418f = i9 + 2;
                            iVar = new com.mbridge.msdk.thrid.okhttp.internal.http2.i(i9, this, z10, false, null);
                            z7 = !z3 || this.f28429s == 0 || iVar.f28493b == 0;
                            if (iVar.g()) {
                                this.f28415c.put(Integer.valueOf(i9), iVar);
                            }
                        } else {
                            throw new com.mbridge.msdk.thrid.okhttp.internal.http2.a();
                        }
                    } finally {
                    }
                }
                if (i7 == 0) {
                    this.f28433w.a(z10, i9, i7, list);
                } else if (!this.f28413a) {
                    this.f28433w.a(i7, i9, list);
                } else {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            this.f28433w.flush();
        }
        return iVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f28433w.h());
        r6 = r2;
        r8.f28429s -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r9, boolean r10, com.mbridge.msdk.thrid.okio.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r12 = r8.f28433w
            r12.a(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L67
            monitor-enter(r8)
        L12:
            long r4 = r8.f28429s     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L32
            java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r2 = r8.f28415c     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            if (r2 == 0) goto L2a
            r8.wait()     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            goto L12
        L28:
            r9 = move-exception
            goto L65
        L2a:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
        L32:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L28
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L28
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.f28433w     // Catch: java.lang.Throwable -> L28
            int r4 = r4.h()     // Catch: java.lang.Throwable -> L28
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L28
            long r4 = r8.f28429s     // Catch: java.lang.Throwable -> L28
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r4 = r4 - r6
            r8.f28429s = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            long r12 = r12 - r6
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.f28433w
            if (r10 == 0) goto L53
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L53
            r5 = 1
            goto L54
        L53:
            r5 = r3
        L54:
            r4.a(r5, r9, r11, r2)
            goto Ld
        L58:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L28
            r9.interrupt()     // Catch: java.lang.Throwable -> L28
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            throw r9     // Catch: java.lang.Throwable -> L28
        L65:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            throw r9
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.a(int, boolean, com.mbridge.msdk.thrid.okio.c, long):void");
    }

    public void a(int i7, long j9) {
        try {
            this.f28420h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, j9));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void a(boolean z3, int i7, int i9) {
        try {
            this.f28433w.a(z3, i7, i9);
        } catch (IOException unused) {
            h();
        }
    }

    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) throws IOException {
        synchronized (this.f28433w) {
            synchronized (this) {
                if (this.f28419g) {
                    return;
                }
                this.f28419g = true;
                this.f28433w.a(this.f28417e, bVar, com.mbridge.msdk.thrid.okhttp.internal.c.f28229a);
            }
        }
    }

    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar2) throws IOException {
        if (!f28411A && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            try {
                if (!this.f28415c.isEmpty()) {
                    iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) this.f28415c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[this.f28415c.size()]);
                    this.f28415c.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVarArr != null) {
            for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e10) {
                    if (e != null) {
                        e = e10;
                    }
                }
            }
        }
        try {
            this.f28433w.close();
        } catch (IOException e11) {
            if (e == null) {
                e = e11;
            }
        }
        try {
            this.f28432v.close();
        } catch (IOException e12) {
            e = e12;
        }
        this.f28420h.shutdown();
        this.f28421i.shutdown();
        if (e != null) {
            throw e;
        }
    }

    public void a(boolean z3) throws IOException {
        if (z3) {
            this.f28433w.d();
            this.f28433w.b(this.f28430t);
            if (this.f28430t.c() != 65535) {
                this.f28433w.a(0, r5 - ExifInterface.COLOR_SPACE_UNCALIBRATED);
            }
        }
        new Thread(this.f28434x).start();
    }

    public void a(int i7, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
        synchronized (this) {
            try {
                if (this.f28435y.contains(Integer.valueOf(i7))) {
                    c(i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                    return;
                }
                this.f28435y.add(Integer.valueOf(i7));
                try {
                    a(new d("OkHttp %s Push Request[%s]", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, list));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i7, com.mbridge.msdk.thrid.okio.e eVar, int i9, boolean z3) throws IOException {
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        long j9 = i9;
        eVar.e(j9);
        eVar.b(cVar, j9);
        if (cVar.size() == j9) {
            a(new f("OkHttp %s Push Data[%s]", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, cVar, i9, z3));
            return;
        }
        throw new IOException(cVar.size() + " != " + i9);
    }

    public void a(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        a(new C0279g("OkHttp %s Push Reset[%s]", new Object[]{this.f28416d, Integer.valueOf(i7)}, i7, bVar));
    }

    private synchronized void a(com.mbridge.msdk.thrid.okhttp.internal.b bVar) {
        if (!this.f28419g) {
            this.f28421i.execute(bVar);
        }
    }
}
