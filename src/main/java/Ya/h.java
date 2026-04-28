package Ya;

import D2.F;

/* JADX INFO: loaded from: classes4.dex */
public class h implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f8674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.a f8675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f8676c;

    public h(l lVar, W9.a aVar) {
        if (lVar == null) {
            a(0);
            throw null;
        }
        this.f8676c = k.f8681a;
        this.f8674a = lVar;
        this.f8675b = aVar;
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 2 || i7 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3) ? 2 : 3];
        if (i7 == 1) {
            objArr[0] = "computable";
        } else if (i7 == 2 || i7 == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i7 == 2) {
            objArr[1] = "recursionDetected";
        } else if (i7 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i7 != 2 && i7 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public void b(Object obj) {
    }

    public F c(boolean z3) {
        F fD = this.f8674a.d(null, "in a lazy value");
        if (fD != null) {
            return fD;
        }
        a(2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:16:0x002a, B:18:0x0035, B:20:0x003a, B:22:0x0043, B:23:0x0046, B:27:0x0055, B:29:0x005b, B:31:0x005f, B:32:0x0066, B:33:0x0072, B:34:0x0073, B:35:0x0079, B:24:0x0048), top: B:38:0x0011, inners: #1 }] */
    @Override // W9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f8676c
            boolean r1 = r0 instanceof Ya.k
            if (r1 != 0) goto La
            jb.m.l(r0)
            return r0
        La:
            Ya.l r0 = r5.f8674a
            Ya.n r0 = r0.f8687a
            r0.lock()
            java.lang.Object r0 = r5.f8676c     // Catch: java.lang.Throwable -> L22
            boolean r1 = r0 instanceof Ya.k     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L24
            jb.m.l(r0)     // Catch: java.lang.Throwable -> L22
        L1a:
            Ya.l r1 = r5.f8674a
            Ya.n r1 = r1.f8687a
            r1.unlock()
            return r0
        L22:
            r0 = move-exception
            goto L7a
        L24:
            Ya.k r1 = Ya.k.f8682b
            Ya.k r2 = Ya.k.f8683c
            if (r0 != r1) goto L38
            r5.f8676c = r2     // Catch: java.lang.Throwable -> L22
            r3 = 1
            D2.F r3 = r5.c(r3)     // Catch: java.lang.Throwable -> L22
            boolean r4 = r3.f1254b     // Catch: java.lang.Throwable -> L22
            if (r4 != 0) goto L38
            java.lang.Object r0 = r3.f1255c     // Catch: java.lang.Throwable -> L22
            goto L1a
        L38:
            if (r0 != r2) goto L46
            r0 = 0
            D2.F r0 = r5.c(r0)     // Catch: java.lang.Throwable -> L22
            boolean r2 = r0.f1254b     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L46
            java.lang.Object r0 = r0.f1255c     // Catch: java.lang.Throwable -> L22
            goto L1a
        L46:
            r5.f8676c = r1     // Catch: java.lang.Throwable -> L22
            W9.a r0 = r5.f8675b     // Catch: java.lang.Throwable -> L54
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L54
            r5.b(r0)     // Catch: java.lang.Throwable -> L54
            r5.f8676c = r0     // Catch: java.lang.Throwable -> L54
            goto L1a
        L54:
            r0 = move-exception
            boolean r2 = jb.m.i(r0)     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L73
            java.lang.Object r2 = r5.f8676c     // Catch: java.lang.Throwable -> L22
            if (r2 != r1) goto L66
            jb.l r1 = new jb.l     // Catch: java.lang.Throwable -> L22
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L22
            r5.f8676c = r1     // Catch: java.lang.Throwable -> L22
        L66:
            Ya.l r1 = r5.f8674a     // Catch: java.lang.Throwable -> L22
            Ya.a r1 = r1.f8688b     // Catch: java.lang.Throwable -> L22
            r1.getClass()     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L73:
            Ya.k r1 = Ya.k.f8681a     // Catch: java.lang.Throwable -> L22
            r5.f8676c = r1     // Catch: java.lang.Throwable -> L22
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L7a:
            Ya.l r1 = r5.f8674a
            Ya.n r1 = r1.f8687a
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ya.h.invoke():java.lang.Object");
    }
}
