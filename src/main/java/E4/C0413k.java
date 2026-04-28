package E4;

import com.android.billingclient.api.BillingClient;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: renamed from: E4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0413k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0413k f2275a = new C0413k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J9.n f2276b = C8.a.l(new C0405c(0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B4.b f2277c = new B4.b(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static W9.l f2278d = new A4.e(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static W9.l f2279e = new A4.e(9);

    public static BillingClient b() {
        return (BillingClient) f2276b.getValue();
    }

    public static Object e(P9.c frame) {
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        try {
            if (Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                c4155k.resumeWith(Boolean.FALSE);
            } else if (b().isReady()) {
                c4155k.resumeWith(Boolean.TRUE);
            } else {
                b().startConnection(new C0412j(c4155k));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Object objR = c4155k.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.android.billingclient.api.Purchase r9, P9.c r10) {
        /*
            r8 = this;
            java.lang.String r0 = "acknowledgePurchase: isAcknowledged = "
            java.lang.String r1 = "acknowledgePurchase: "
            boolean r2 = r10 instanceof E4.C0406d
            if (r2 == 0) goto L17
            r2 = r10
            E4.d r2 = (E4.C0406d) r2
            int r3 = r2.f2241d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f2241d = r3
            goto L1c
        L17:
            E4.d r2 = new E4.d
            r2.<init>(r8, r10)
        L1c:
            java.lang.Object r10 = r2.f2239b
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f2241d
            r5 = 1
            if (r4 == 0) goto L37
            if (r4 != r5) goto L2f
            com.android.billingclient.api.Purchase r9 = r2.f2238a
            I4.d.u(r10)     // Catch: java.lang.Exception -> L2d
            goto L64
        L2d:
            r10 = move-exception
            goto L91
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            I4.d.u(r10)
            com.android.billingclient.api.AcknowledgePurchaseParams$Builder r10 = com.android.billingclient.api.AcknowledgePurchaseParams.newBuilder()     // Catch: java.lang.Exception -> L2d
            java.lang.String r4 = r9.getPurchaseToken()     // Catch: java.lang.Exception -> L2d
            com.android.billingclient.api.AcknowledgePurchaseParams$Builder r10 = r10.setPurchaseToken(r4)     // Catch: java.lang.Exception -> L2d
            com.android.billingclient.api.AcknowledgePurchaseParams r10 = r10.build()     // Catch: java.lang.Exception -> L2d
            java.lang.String r4 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)     // Catch: java.lang.Exception -> L2d
            vb.e r4 = ob.M.f35587a     // Catch: java.lang.Exception -> L2d
            vb.d r4 = vb.ExecutorC4544d.f38378a     // Catch: java.lang.Exception -> L2d
            E4.e r6 = new E4.e     // Catch: java.lang.Exception -> L2d
            r7 = 0
            r6.<init>(r10, r7)     // Catch: java.lang.Exception -> L2d
            r2.f2238a = r9     // Catch: java.lang.Exception -> L2d
            r2.f2241d = r5     // Catch: java.lang.Exception -> L2d
            java.lang.Object r10 = ob.AbstractC4133C.G(r4, r6, r2)     // Catch: java.lang.Exception -> L2d
            if (r10 != r3) goto L64
            return r3
        L64:
            com.android.billingclient.api.BillingResult r10 = (com.android.billingclient.api.BillingResult) r10     // Catch: java.lang.Exception -> L2d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2d
            r2.<init>(r1)     // Catch: java.lang.Exception -> L2d
            r2.append(r10)     // Catch: java.lang.Exception -> L2d
            java.lang.String r10 = r2.toString()     // Catch: java.lang.Exception -> L2d
            java.lang.Object[] r10 = new java.lang.Object[]{r10}     // Catch: java.lang.Exception -> L2d
            y2.g.a(r10)     // Catch: java.lang.Exception -> L2d
            boolean r10 = r9.isAcknowledged()     // Catch: java.lang.Exception -> L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2d
            r1.<init>(r0)     // Catch: java.lang.Exception -> L2d
            r1.append(r10)     // Catch: java.lang.Exception -> L2d
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Exception -> L2d
            java.lang.Object[] r10 = new java.lang.Object[]{r10}     // Catch: java.lang.Exception -> L2d
            y2.g.a(r10)     // Catch: java.lang.Exception -> L2d
            goto L94
        L91:
            r10.printStackTrace()
        L94:
            boolean r9 = r9.isAcknowledged()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0413k.a(com.android.billingclient.api.Purchase, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.util.List r6, java.lang.String r7, P9.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof E4.C0409g
            if (r0 == 0) goto L13
            r0 = r8
            E4.g r0 = (E4.C0409g) r0
            int r1 = r0.f2255c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2255c = r1
            goto L18
        L13:
            E4.g r0 = new E4.g
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f2253a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f2255c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            I4.d.u(r8)
            goto L82
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            I4.d.u(r8)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r2 = 10
            int r2 = K9.q.k0(r6, r2)
            r8.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
        L43:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L63
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            com.android.billingclient.api.QueryProductDetailsParams$Product$Builder r4 = com.android.billingclient.api.QueryProductDetailsParams.Product.newBuilder()
            com.android.billingclient.api.QueryProductDetailsParams$Product$Builder r2 = r4.setProductId(r2)
            com.android.billingclient.api.QueryProductDetailsParams$Product$Builder r2 = r2.setProductType(r7)
            com.android.billingclient.api.QueryProductDetailsParams$Product r2 = r2.build()
            r8.add(r2)
            goto L43
        L63:
            com.android.billingclient.api.QueryProductDetailsParams$Builder r6 = com.android.billingclient.api.QueryProductDetailsParams.newBuilder()
            java.lang.String r7 = "newBuilder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r6.setProductList(r8)
            vb.e r7 = ob.M.f35587a
            vb.d r7 = vb.ExecutorC4544d.f38378a
            E4.h r8 = new E4.h
            r2 = 0
            r8.<init>(r6, r2)
            r0.f2255c = r3
            java.lang.Object r8 = ob.AbstractC4133C.G(r7, r8, r0)
            if (r8 != r1) goto L82
            return r1
        L82:
            com.android.billingclient.api.ProductDetailsResult r8 = (com.android.billingclient.api.ProductDetailsResult) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0413k.c(java.util.List, java.lang.String, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(P9.c r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof E4.C0411i
            if (r0 == 0) goto L13
            r0 = r6
            E4.i r0 = (E4.C0411i) r0
            int r1 = r0.f2268c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2268c = r1
            goto L18
        L13:
            E4.i r0 = new E4.i
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f2266a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f2268c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            I4.d.u(r6)
            goto L52
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            I4.d.u(r6)
            com.android.billingclient.api.BillingClient r6 = b()
            com.android.billingclient.api.QueryPurchasesParams$Builder r2 = com.android.billingclient.api.QueryPurchasesParams.newBuilder()
            java.lang.String r4 = "subs"
            com.android.billingclient.api.QueryPurchasesParams$Builder r2 = r2.setProductType(r4)
            com.android.billingclient.api.QueryPurchasesParams r2 = r2.build()
            java.lang.String r4 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r0.f2268c = r3
            java.lang.Object r6 = com.android.billingclient.api.BillingClientKotlinKt.queryPurchasesAsync(r6, r2, r0)
            if (r6 != r1) goto L52
            return r1
        L52:
            com.android.billingclient.api.PurchasesResult r6 = (com.android.billingclient.api.PurchasesResult) r6
            java.util.List r6 = r6.getPurchasesList()
            r0 = 0
            java.lang.Object r6 = K9.t.F0(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.C0413k.d(P9.c):java.lang.Object");
    }
}
