package M4;

import A0.p;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5646a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f5647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f5648c;

    public f(g this$0, p runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f5647b = this$0;
        this.f5648c = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047 A[Catch: Exception -> 0x000f, all -> 0x004a, TryCatch #1 {Exception -> 0x000f, blocks: (B:9:0x0019, B:17:0x002c, B:24:0x003c, B:26:0x0047, B:32:0x0050, B:39:0x0065, B:41:0x0074, B:48:0x0086, B:47:0x0083, B:38:0x0061, B:23:0x0038, B:16:0x0028), top: B:57:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.List r9) {
        /*
            r8 = this;
            java.lang.String r0 = "productId"
            java.lang.Class<M4.g> r1 = M4.g.class
            boolean r2 = Y4.a.b(r8)
            if (r2 == 0) goto Lb
            return
        Lb:
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L4a
        Lf:
            boolean r2 = r9.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L99
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Throwable -> L4a
            boolean r3 = Y4.a.b(r1)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            M4.g r4 = r8.f5647b
            r5 = 0
            if (r3 == 0) goto L24
        L22:
            r3 = r5
            goto L2c
        L24:
            java.lang.Class r3 = r4.f5661g     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r3 = move-exception
            Y4.a.a(r1, r3)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            goto L22
        L2c:
            boolean r6 = Y4.a.b(r1)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            if (r6 == 0) goto L34
        L32:
            r6 = r5
            goto L3c
        L34:
            java.lang.reflect.Method r6 = r4.f5666n     // Catch: java.lang.Throwable -> L37
            goto L3c
        L37:
            r6 = move-exception
            Y4.a.a(r1, r6)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            goto L32
        L3c:
            r7 = 0
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            java.lang.Object r2 = M4.l.s(r3, r6, r2, r7)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            boolean r3 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            if (r3 == 0) goto L4c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            goto L4d
        L4a:
            r9 = move-exception
            goto La1
        L4c:
            r2 = r5
        L4d:
            if (r2 != 0) goto L50
            goto Lf
        L50:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            r3.<init>(r2)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            boolean r2 = Y4.a.b(r1)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            if (r2 == 0) goto L5d
        L5b:
            r2 = r5
            goto L65
        L5d:
            android.content.Context r2 = r4.f5655a     // Catch: java.lang.Throwable -> L60
            goto L65
        L60:
            r2 = move-exception
            Y4.a.a(r1, r2)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            goto L5b
        L65:
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            java.lang.String r6 = "packageName"
            r3.put(r6, r2)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            boolean r2 = r3.has(r0)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            if (r2 == 0) goto Lf
            java.lang.String r2 = r3.getString(r0)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            boolean r6 = Y4.a.b(r1)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            if (r6 == 0) goto L7f
            goto L86
        L7f:
            java.util.concurrent.CopyOnWriteArraySet r5 = r4.f5670r     // Catch: java.lang.Throwable -> L82
            goto L86
        L82:
            r4 = move-exception
            Y4.a.a(r1, r4)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
        L86:
            r5.add(r2)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            M4.d r4 = M4.g.f5649s     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            java.util.concurrent.ConcurrentHashMap r4 = M4.d.b()     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            java.lang.String r5 = "skuID"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            r4.put(r2, r3)     // Catch: java.lang.Exception -> Lf java.lang.Throwable -> L4a
            goto Lf
        L99:
            java.lang.Runnable r9 = r8.f5648c     // Catch: java.lang.Throwable -> L4a
            A0.p r9 = (A0.p) r9     // Catch: java.lang.Throwable -> L4a
            r9.run()     // Catch: java.lang.Throwable -> L4a
            return
        La1:
            Y4.a.a(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.f.a(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c A[Catch: Exception -> 0x0014, all -> 0x004f, TryCatch #3 {Exception -> 0x0014, blocks: (B:9:0x001e, B:17:0x0031, B:24:0x0041, B:26:0x004c, B:32:0x0055, B:34:0x0060, B:41:0x0074, B:40:0x0071, B:23:0x003d, B:16:0x002d), top: B:54:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0054 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.List r8) {
        /*
            r7 = this;
            java.lang.String r0 = "productId"
            java.lang.Class<M4.g> r1 = M4.g.class
            boolean r2 = Y4.a.b(r7)
            if (r2 == 0) goto Lb
            return
        Lb:
            java.lang.String r2 = "skuDetailsObjectList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L4f
        L14:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Throwable -> L4f
            boolean r3 = Y4.a.b(r1)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            r4 = 0
            M4.g r5 = r7.f5647b
            if (r3 == 0) goto L29
        L27:
            r3 = r4
            goto L31
        L29:
            java.lang.Class r3 = r5.f5660f     // Catch: java.lang.Throwable -> L2c
            goto L31
        L2c:
            r3 = move-exception
            Y4.a.a(r1, r3)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            goto L27
        L31:
            boolean r6 = Y4.a.b(r1)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            if (r6 == 0) goto L39
        L37:
            r5 = r4
            goto L41
        L39:
            java.lang.reflect.Method r5 = r5.f5665m     // Catch: java.lang.Throwable -> L3c
            goto L41
        L3c:
            r5 = move-exception
            Y4.a.a(r1, r5)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            goto L37
        L41:
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            java.lang.Object r2 = M4.l.s(r3, r5, r2, r6)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            boolean r3 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            if (r3 == 0) goto L51
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            goto L52
        L4f:
            r8 = move-exception
            goto L83
        L51:
            r2 = r4
        L52:
            if (r2 != 0) goto L55
            goto L14
        L55:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            r3.<init>(r2)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            boolean r2 = r3.has(r0)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            if (r2 == 0) goto L14
            java.lang.String r2 = r3.getString(r0)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            M4.d r5 = M4.g.f5649s     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            boolean r5 = Y4.a.b(r1)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            if (r5 == 0) goto L6d
            goto L74
        L6d:
            java.util.concurrent.ConcurrentHashMap r4 = M4.g.f5654x     // Catch: java.lang.Throwable -> L70
            goto L74
        L70:
            r5 = move-exception
            Y4.a.a(r1, r5)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
        L74:
            java.lang.String r5 = "skuID"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L4f
            goto L14
        L7d:
            java.lang.Runnable r8 = r7.f5648c     // Catch: java.lang.Throwable -> L4f
            r8.run()     // Catch: java.lang.Throwable -> L4f
            return
        L83:
            Y4.a.a(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.f.b(java.util.List):void");
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) {
        switch (this.f5646a) {
            case 0:
                if (!Y4.a.b(this)) {
                    try {
                        Intrinsics.checkNotNullParameter(proxy, "proxy");
                        Intrinsics.checkNotNullParameter(method, "method");
                        if (Intrinsics.areEqual(method.getName(), "onPurchaseHistoryResponse")) {
                            Object obj = objArr == null ? null : objArr[1];
                            if (obj != null && (obj instanceof List)) {
                                a((List) obj);
                            }
                        }
                    } catch (Throwable th) {
                        Y4.a.a(this, th);
                    }
                }
                break;
            default:
                if (!Y4.a.b(this)) {
                    try {
                        Intrinsics.checkNotNullParameter(proxy, "proxy");
                        Intrinsics.checkNotNullParameter(method, "m");
                        if (Intrinsics.areEqual(method.getName(), "onSkuDetailsResponse")) {
                            Object obj2 = objArr == null ? null : objArr[1];
                            if (obj2 != null && (obj2 instanceof List)) {
                                b((List) obj2);
                            }
                        }
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                    }
                }
                break;
        }
        return null;
        return null;
    }

    public f(g this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f5647b = this$0;
        this.f5648c = runnable;
    }
}
