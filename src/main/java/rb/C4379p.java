package rb;

/* JADX INFO: renamed from: rb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4379p implements InterfaceC4368e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Za.J f37125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.q f37126b;

    public C4379p(Za.J j, W9.q qVar) {
        this.f37125a = j;
        this.f37126b = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(rb.InterfaceC4369f r9, N9.d r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof rb.C4378o
            if (r0 == 0) goto L13
            r0 = r10
            rb.o r0 = (rb.C4378o) r0
            int r1 = r0.f37121b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37121b = r1
            goto L18
        L13:
            rb.o r0 = new rb.o
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f37120a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37121b
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.f37123d
            sb.s r9 = (sb.s) r9
            I4.d.u(r10)     // Catch: java.lang.Throwable -> L32
            goto L84
        L32:
            r10 = move-exception
            goto L8e
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.f37123d
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            I4.d.u(r10)
            goto La8
        L44:
            rb.f r9 = r0.f37124e
            java.lang.Object r2 = r0.f37123d
            rb.p r2 = (rb.C4379p) r2
            I4.d.u(r10)     // Catch: java.lang.Throwable -> L4e
            goto L63
        L4e:
            r9 = move-exception
            goto L94
        L50:
            I4.d.u(r10)
            Za.J r10 = r8.f37125a     // Catch: java.lang.Throwable -> L92
            r0.f37123d = r8     // Catch: java.lang.Throwable -> L92
            r0.f37124e = r9     // Catch: java.lang.Throwable -> L92
            r0.f37121b = r5     // Catch: java.lang.Throwable -> L92
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L92
            if (r10 != r1) goto L62
            return r1
        L62:
            r2 = r8
        L63:
            sb.s r10 = new sb.s
            N9.i r4 = r0.getContext()
            r10.<init>(r9, r4)
            W9.q r9 = r2.f37126b     // Catch: java.lang.Throwable -> L8a
            r0.f37123d = r10     // Catch: java.lang.Throwable -> L8a
            r0.f37124e = r6     // Catch: java.lang.Throwable -> L8a
            r0.f37121b = r3     // Catch: java.lang.Throwable -> L8a
            r2 = 6
            kotlin.jvm.internal.InlineMarker.mark(r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L8a
            r0 = 7
            kotlin.jvm.internal.InlineMarker.mark(r0)     // Catch: java.lang.Throwable -> L8a
            if (r9 != r1) goto L83
            return r1
        L83:
            r9 = r10
        L84:
            r9.releaseIntercepted()
            J9.A r9 = J9.A.f4453a
            return r9
        L8a:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L8e:
            r9.releaseIntercepted()
            throw r10
        L92:
            r9 = move-exception
            r2 = r8
        L94:
            rb.h0 r10 = new rb.h0
            r10.<init>(r9)
            W9.q r2 = r2.f37126b
            r0.f37123d = r9
            r0.f37124e = r6
            r0.f37121b = r4
            java.lang.Object r10 = rb.r.a(r10, r2, r9, r0)
            if (r10 != r1) goto La8
            return r1
        La8:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4379p.collect(rb.f, N9.d):java.lang.Object");
    }
}
