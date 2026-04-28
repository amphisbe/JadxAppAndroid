package dc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class B implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3339j f31175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f31176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E f31177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f31180f;

    public B(InterfaceC3339j upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f31175a = upstream;
        C3337h c3337hZ = upstream.z();
        this.f31176b = c3337hZ;
        E e2 = c3337hZ.f31222a;
        this.f31177c = e2;
        this.f31178d = e2 != null ? e2.f31188b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f31179e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f31188b) goto L15;
     */
    @Override // dc.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(dc.C3337h r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6f
            boolean r3 = r8.f31179e
            if (r3 != 0) goto L67
            dc.E r3 = r8.f31177c
            dc.h r4 = r8.f31176b
            if (r3 == 0) goto L2b
            dc.E r5 = r4.f31222a
            if (r3 != r5) goto L23
            int r3 = r8.f31178d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.f31188b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f31180f
            r2 = 1
            long r0 = r0 + r2
            dc.j r2 = r8.f31175a
            boolean r0 = r2.r(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            dc.E r0 = r8.f31177c
            if (r0 != 0) goto L4f
            dc.E r0 = r4.f31222a
            if (r0 == 0) goto L4f
            r8.f31177c = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.f31188b
            r8.f31178d = r0
        L4f:
            long r0 = r4.f31223b
            long r2 = r8.f31180f
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            dc.h r2 = r8.f31176b
            long r4 = r8.f31180f
            r3 = r9
            r6 = r10
            r2.m(r3, r4, r6)
            long r0 = r8.f31180f
            long r0 = r0 + r10
            r8.f31180f = r0
            return r10
        L67:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6f:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = Z1.a.f(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.B.read(dc.h, long):long");
    }

    @Override // dc.J
    public final L timeout() {
        return this.f31175a.timeout();
    }
}
