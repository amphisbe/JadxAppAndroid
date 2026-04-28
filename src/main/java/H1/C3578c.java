package h1;

import A0.A;
import R0.B;
import R0.r;
import R0.s;

/* JADX INFO: renamed from: h1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3578c implements InterfaceC3583h, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f32546d;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf A[PHI: r14
  0x00bf: PHI (r14v14 java.lang.Object) = (r14v6 java.lang.Object), (r14v13 java.lang.Object), (r14v1 java.lang.Object), (r14v1 java.lang.Object) binds: [B:26:0x0066, B:46:0x00bc, B:20:0x004d, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // pc.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(P9.c r14) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r14 instanceof jc.b
            if (r0 == 0) goto L13
            r0 = r14
            jc.b r0 = (jc.b) r0
            int r1 = r0.f33534f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33534f = r1
            goto L18
        L13:
            jc.b r0 = new jc.b
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.f33532d
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33534f
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L57
            if (r2 == r7) goto L4b
            if (r2 == r6) goto L41
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            I4.d.u(r14)
            goto Lbf
        L32:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L3a:
            h1.c r2 = r0.f33529a
            I4.d.u(r14)
            goto Lb4
        L41:
            long r6 = r0.f33531c
            java.lang.Throwable r2 = r0.f33530b
            h1.c r8 = r0.f33529a
            I4.d.u(r14)
            goto L96
        L4b:
            h1.c r2 = r0.f33529a
            I4.d.u(r14)     // Catch: java.lang.Throwable -> L52
            goto Lbf
        L52:
            r14 = move-exception
            r11 = r2
            r2 = r14
            r14 = r11
            goto L6e
        L57:
            I4.d.u(r14)
            java.lang.Object r14 = r13.f32545c     // Catch: java.lang.Throwable -> L6c
            Za.J r14 = (Za.J) r14     // Catch: java.lang.Throwable -> L6c
            r0.f33529a = r13     // Catch: java.lang.Throwable -> L6c
            r0.f33534f = r7     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r14 = r14.c(r0)     // Catch: java.lang.Throwable -> L6c
            if (r14 != r1) goto Lbf
            return r1
        L69:
            r2 = r14
            r14 = r13
            goto L6e
        L6c:
            r14 = move-exception
            goto L69
        L6e:
            long r7 = r14.f32543a
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 == 0) goto L7f
            r9 = 1
            long r9 = r7 - r9
            r14.f32543a = r9
        L7f:
            r0.f33529a = r14
            r0.f33530b = r2
            r0.f33531c = r7
            r0.f33534f = r6
            java.lang.Object r6 = r14.f32546d
            W9.p r6 = (W9.p) r6
            java.lang.Object r6 = r6.invoke(r2, r0)
            if (r6 != r1) goto L92
            return r1
        L92:
            r11 = r7
            r8 = r14
            r14 = r6
            r6 = r11
        L96:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            r9 = 0
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 <= 0) goto Lc0
            if (r14 == 0) goto Lc0
            long r6 = r8.f32544b
            r0.f33529a = r8
            r0.f33530b = r3
            r0.f33534f = r5
            java.lang.Object r14 = ob.AbstractC4133C.k(r6, r0)
            if (r14 != r1) goto Lb3
            return r1
        Lb3:
            r2 = r8
        Lb4:
            r0.f33529a = r3
            r0.f33534f = r4
            java.lang.Object r14 = r2.c(r0)
            if (r14 != r1) goto Lbf
            return r1
        Lbf:
            return r14
        Lc0:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C3578c.c(P9.c):java.lang.Object");
    }

    @Override // h1.InterfaceC3583h
    public B createSeekMap() {
        A0.b.g(this.f32543a != -1);
        return new r((s) this.f32545c, this.f32543a);
    }

    @Override // h1.InterfaceC3583h
    public long h(R0.k kVar) {
        long j = this.f32544b;
        if (j < 0) {
            return -1L;
        }
        long j9 = -(j + 2);
        this.f32544b = -1L;
        return j9;
    }

    @Override // h1.InterfaceC3583h
    public void startSeek(long j) {
        long[] jArr = (long[]) ((qc.c) this.f32546d).f36529b;
        this.f32544b = jArr[A.f(jArr, j, true)];
    }
}
