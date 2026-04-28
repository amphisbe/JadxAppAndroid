package M4;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5644a = new d();

    /* JADX WARN: Removed duplicated region for block: B:126:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r27) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.d.a(android.content.Context):void");
    }

    public static ConcurrentHashMap b() {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            return g.f5653w;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public static AtomicBoolean c() {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            return g.f5652v;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #2 {, blocks: (B:10:0x001a, B:18:0x0032, B:20:0x0038, B:25:0x0040, B:32:0x0053, B:31:0x0050, B:17:0x002e, B:14:0x002a, B:28:0x004c), top: B:52:0x001a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:10:0x001a, B:18:0x0032, B:20:0x0038, B:25:0x0040, B:32:0x0053, B:31:0x0050, B:17:0x002e, B:14:0x002a, B:28:0x004c), top: B:52:0x001a, outer: #0, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(android.content.Context r4) {
        /*
            java.lang.Class<M4.d> r0 = M4.d.class
            boolean r0 = Y4.a.b(r0)
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "com.android.billingclient.api.Purchase"
            java.lang.Class r0 = M4.l.l(r0)     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L17
            return
        L17:
            M4.d r0 = M4.g.f5649s     // Catch: java.lang.Throwable -> L79
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L79
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)     // Catch: java.lang.Throwable -> L3e
            java.lang.Class<M4.g> r1 = M4.g.class
            boolean r2 = Y4.a.b(r1)     // Catch: java.lang.Throwable -> L3e
            r3 = 0
            if (r2 == 0) goto L2a
        L28:
            r1 = r3
            goto L32
        L2a:
            java.util.concurrent.atomic.AtomicBoolean r1 = M4.g.f5650t     // Catch: java.lang.Throwable -> L2d
            goto L32
        L2d:
            r2 = move-exception
            Y4.a.a(r1, r2)     // Catch: java.lang.Throwable -> L3e
            goto L28
        L32:
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L40
            M4.g r4 = M4.g.a()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            goto L5c
        L3e:
            r4 = move-exception
            goto L85
        L40:
            a(r4)     // Catch: java.lang.Throwable -> L3e
            java.lang.Class<M4.g> r4 = M4.g.class
            boolean r1 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L4c
            goto L53
        L4c:
            java.util.concurrent.atomic.AtomicBoolean r3 = M4.g.f5650t     // Catch: java.lang.Throwable -> L4f
            goto L53
        L4f:
            r1 = move-exception
            Y4.a.a(r4, r1)     // Catch: java.lang.Throwable -> L3e
        L53:
            r4 = 1
            r3.set(r4)     // Catch: java.lang.Throwable -> L3e
            M4.g r4 = M4.g.a()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
        L5c:
            if (r4 != 0) goto L5f
            return
        L5f:
            java.util.concurrent.atomic.AtomicBoolean r0 = c()     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L84
            boolean r0 = M4.i.d()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L7b
            H4.a r0 = new H4.a     // Catch: java.lang.Throwable -> L79
            r1 = 3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L79
            r4.c(r0)     // Catch: java.lang.Throwable -> L79
            goto L84
        L79:
            r4 = move-exception
            goto L87
        L7b:
            H4.a r0 = new H4.a     // Catch: java.lang.Throwable -> L79
            r1 = 4
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L79
            r4.b(r0)     // Catch: java.lang.Throwable -> L79
        L84:
            return
        L85:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r4     // Catch: java.lang.Throwable -> L79
        L87:
            java.lang.Class<M4.d> r0 = M4.d.class
            Y4.a.a(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.d.e(android.content.Context):void");
    }

    public void d() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            i iVar = i.f5677a;
            d dVar = g.f5649s;
            ConcurrentHashMap concurrentHashMapB = b();
            ConcurrentHashMap concurrentHashMap = null;
            if (!Y4.a.b(g.class)) {
                try {
                    concurrentHashMap = g.f5654x;
                } catch (Throwable th) {
                    Y4.a.a(g.class, th);
                }
            }
            i.e(concurrentHashMapB, concurrentHashMap);
            b().clear();
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }
}
