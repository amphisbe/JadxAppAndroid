package Wb;

import androidx.exifinterface.media.ExifInterface;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements Closeable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C f8206z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f8208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Sb.c f8213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Sb.b f8214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Sb.b f8215i;
    public final Sb.b j;
    public final B k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f8217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f8219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C f8220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C f8221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8222r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8223s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8224t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f8225u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Socket f8226v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final z f8227w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final l f8228x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinkedHashSet f8229y;

    static {
        C c5 = new C();
        c5.c(7, ExifInterface.COLOR_SPACE_UNCALIBRATED);
        c5.c(5, 16384);
        f8206z = c5;
    }

    public q(Ba.d builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f8207a = (i) builder.f597f;
        this.f8208b = new LinkedHashMap();
        String str = (String) builder.f594c;
        dc.D d9 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            str = null;
        }
        this.f8209c = str;
        this.f8211e = 3;
        Sb.c cVar = (Sb.c) builder.f592a;
        this.f8213g = cVar;
        this.f8214h = cVar.e();
        this.f8215i = cVar.e();
        this.j = cVar.e();
        this.k = B.f8139a;
        C c5 = new C();
        c5.c(7, 16777216);
        this.f8220p = c5;
        this.f8221q = f8206z;
        this.f8225u = r0.a();
        Socket socket = (Socket) builder.f593b;
        if (socket == null) {
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            socket = null;
        }
        this.f8226v = socket;
        dc.C c8 = (dc.C) builder.f596e;
        if (c8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            c8 = null;
        }
        this.f8227w = new z(c8);
        dc.D d10 = (dc.D) builder.f595d;
        if (d10 != null) {
            d9 = d10;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("source");
        }
        this.f8228x = new l(this, new u(d9));
        this.f8229y = new LinkedHashSet();
    }

    public final void a(EnumC0635b connectionCode, EnumC0635b streamCode, IOException iOException) {
        int i7;
        Object[] array;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        byte[] bArr = Qb.c.f6778a;
        try {
            f(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f8208b.isEmpty()) {
                array = null;
            } else {
                array = this.f8208b.values().toArray(new y[0]);
                this.f8208b.clear();
            }
        }
        y[] yVarArr = (y[]) array;
        if (yVarArr != null) {
            for (y yVar : yVarArr) {
                try {
                    yVar.c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f8227w.close();
        } catch (IOException unused3) {
        }
        try {
            this.f8226v.close();
        } catch (IOException unused4) {
        }
        this.f8214h.f();
        this.f8215i.f();
        this.j.f();
    }

    public final void c(IOException iOException) {
        EnumC0635b enumC0635b = EnumC0635b.PROTOCOL_ERROR;
        a(enumC0635b, enumC0635b, iOException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(EnumC0635b.NO_ERROR, EnumC0635b.CANCEL, null);
    }

    public final synchronized y d(int i7) {
        return (y) this.f8208b.get(Integer.valueOf(i7));
    }

    public final synchronized y e(int i7) {
        y yVar;
        yVar = (y) this.f8208b.remove(Integer.valueOf(i7));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return yVar;
    }

    public final void f(EnumC0635b statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.f8227w) {
            Ref.IntRef intRef = new Ref.IntRef();
            synchronized (this) {
                if (this.f8212f) {
                    return;
                }
                this.f8212f = true;
                int i7 = this.f8210d;
                intRef.element = i7;
                this.f8227w.e(i7, statusCode, Qb.c.f6778a);
            }
        }
    }

    public final void flush() {
        this.f8227w.flush();
    }

    public final synchronized void h(long j) {
        long j9 = this.f8222r + j;
        this.f8222r = j9;
        long j10 = j9 - this.f8223s;
        if (j10 >= this.f8220p.a() / 2) {
            k(0, j10);
            this.f8223s += j10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f8227w.f8274c);
        r6 = r2;
        r8.f8224t += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(int r9, boolean r10, dc.C3337h r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            Wb.z r12 = r8.f8227w
            r12.c(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L6d
            monitor-enter(r8)
        L12:
            long r4 = r8.f8224t     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            long r6 = r8.f8225u     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L39
            java.util.LinkedHashMap r2 = r8.f8208b     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            if (r2 == 0) goto L31
            java.lang.String r2 = "null cannot be cast to non-null type java.lang.Object"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r2)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            r8.wait()     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            goto L12
        L2f:
            r9 = move-exception
            goto L6b
        L31:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
            throw r9     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L5e
        L39:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2f
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2f
            Wb.z r4 = r8.f8227w     // Catch: java.lang.Throwable -> L2f
            int r4 = r4.f8274c     // Catch: java.lang.Throwable -> L2f
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2f
            long r4 = r8.f8224t     // Catch: java.lang.Throwable -> L2f
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2f
            long r4 = r4 + r6
            r8.f8224t = r4     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r8)
            long r12 = r12 - r6
            Wb.z r4 = r8.f8227w
            if (r10 == 0) goto L59
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L59
            r5 = 1
            goto L5a
        L59:
            r5 = r3
        L5a:
            r4.c(r5, r9, r11, r2)
            goto Ld
        L5e:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2f
            r9.interrupt()     // Catch: java.lang.Throwable -> L2f
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2f
            r9.<init>()     // Catch: java.lang.Throwable -> L2f
            throw r9     // Catch: java.lang.Throwable -> L2f
        L6b:
            monitor-exit(r8)
            throw r9
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.q.i(int, boolean, dc.h, long):void");
    }

    public final void j(int i7, EnumC0635b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f8214h.c(new o(this.f8209c + '[' + i7 + "] writeSynReset", this, i7, errorCode, 1), 0L);
    }

    public final void k(int i7, long j) {
        this.f8214h.c(new p(this.f8209c + '[' + i7 + "] windowUpdate", this, i7, j), 0L);
    }
}
