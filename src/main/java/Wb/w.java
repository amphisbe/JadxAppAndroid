package Wb;

import dc.C3337h;
import dc.J;
import dc.L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3337h f8254c = new C3337h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3337h f8255d = new C3337h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f8257f;

    public w(y yVar, long j, boolean z3) {
        this.f8257f = yVar;
        this.f8252a = j;
        this.f8253b = z3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        y yVar = this.f8257f;
        synchronized (yVar) {
            this.f8256e = true;
            C3337h c3337h = this.f8255d;
            j = c3337h.f31223b;
            c3337h.k();
            Intrinsics.checkNotNull(yVar, "null cannot be cast to non-null type java.lang.Object");
            yVar.notifyAll();
        }
        if (j > 0) {
            byte[] bArr = Qb.c.f6778a;
            this.f8257f.f8260b.h(j);
        }
        this.f8257f.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0089 A[LOOP:0: B:4:0x0010->B:45:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008c A[SYNTHETIC] */
    @Override // dc.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(dc.C3337h r16, long r17) throws java.lang.Throwable {
        /*
            r15 = this;
            r1 = r15
            r0 = r16
            r2 = r17
            java.lang.String r4 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto Laa
        L10:
            Wb.y r6 = r1.f8257f
            monitor-enter(r6)
            Wb.x r7 = r6.k     // Catch: java.lang.Throwable -> L95
            r7.h()     // Catch: java.lang.Throwable -> L95
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L33
            Wb.b r7 = r6.f8269m     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto L39
            boolean r7 = r1.f8253b     // Catch: java.lang.Throwable -> L33
            if (r7 != 0) goto L39
            java.io.IOException r7 = r6.f8270n     // Catch: java.lang.Throwable -> L33
            if (r7 != 0) goto L3a
            Wb.D r7 = new Wb.D     // Catch: java.lang.Throwable -> L33
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L33
            Wb.b r8 = r6.f8269m     // Catch: java.lang.Throwable -> L36
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L33
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L33
            goto L3a
        L33:
            r0 = move-exception
            goto La2
        L36:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L36
            throw r0     // Catch: java.lang.Throwable -> L33
        L39:
            r7 = 0
        L3a:
            boolean r8 = r1.f8256e     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L97
            dc.h r8 = r1.f8255d     // Catch: java.lang.Throwable -> L33
            long r9 = r8.f31223b     // Catch: java.lang.Throwable -> L33
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r12 = -1
            r14 = 0
            if (r11 <= 0) goto L76
            long r9 = java.lang.Math.min(r2, r9)     // Catch: java.lang.Throwable -> L33
            long r8 = r8.read(r0, r9)     // Catch: java.lang.Throwable -> L33
            long r10 = r6.f8261c     // Catch: java.lang.Throwable -> L33
            long r10 = r10 + r8
            r6.f8261c = r10     // Catch: java.lang.Throwable -> L33
            long r4 = r6.f8262d     // Catch: java.lang.Throwable -> L33
            long r10 = r10 - r4
            if (r7 != 0) goto L81
            Wb.q r4 = r6.f8260b     // Catch: java.lang.Throwable -> L33
            Wb.C r4 = r4.f8220p     // Catch: java.lang.Throwable -> L33
            int r4 = r4.a()     // Catch: java.lang.Throwable -> L33
            int r4 = r4 / 2
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L33
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 < 0) goto L81
            Wb.q r4 = r6.f8260b     // Catch: java.lang.Throwable -> L33
            int r5 = r6.f8259a     // Catch: java.lang.Throwable -> L33
            r4.k(r5, r10)     // Catch: java.lang.Throwable -> L33
            long r4 = r6.f8261c     // Catch: java.lang.Throwable -> L33
            r6.f8262d = r4     // Catch: java.lang.Throwable -> L33
            goto L81
        L76:
            boolean r4 = r1.f8253b     // Catch: java.lang.Throwable -> L33
            if (r4 != 0) goto L80
            if (r7 != 0) goto L80
            r6.k()     // Catch: java.lang.Throwable -> L33
            r14 = 1
        L80:
            r8 = r12
        L81:
            Wb.x r4 = r6.k     // Catch: java.lang.Throwable -> L95
            r4.k()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r6)
            if (r14 == 0) goto L8c
            r4 = 0
            goto L10
        L8c:
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r0 == 0) goto L91
            return r8
        L91:
            if (r7 != 0) goto L94
            return r12
        L94:
            throw r7
        L95:
            r0 = move-exception
            goto La8
        L97:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "stream closed"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L33
            throw r0     // Catch: java.lang.Throwable -> L33
        L9f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9f
            throw r0     // Catch: java.lang.Throwable -> L33
        La2:
            Wb.x r2 = r6.k     // Catch: java.lang.Throwable -> L95
            r2.k()     // Catch: java.lang.Throwable -> L95
            throw r0     // Catch: java.lang.Throwable -> L95
        La8:
            monitor-exit(r6)
            throw r0
        Laa:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = Z1.a.f(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.w.read(dc.h, long):long");
    }

    @Override // dc.J
    public final L timeout() {
        return this.f8257f.k;
    }
}
