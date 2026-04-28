package k4;

import androidx.view.MutableLiveData;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends P3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f33872c = new MutableLiveData(K9.w.f4882a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f33873d = new MutableLiveData();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(N9.d r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r10 instanceof k4.x
            if (r2 == 0) goto L15
            r2 = r10
            k4.x r2 = (k4.x) r2
            int r3 = r2.f33871d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f33871d = r3
            goto L1c
        L15:
            k4.x r2 = new k4.x
            P9.c r10 = (P9.c) r10
            r2.<init>(r9, r10)
        L1c:
            java.lang.Object r10 = r2.f33869b
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f33871d
            if (r4 == 0) goto L34
            if (r4 != r1) goto L2c
            k4.y r0 = r2.f33868a
            I4.d.u(r10)
            goto L97
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L34:
            I4.d.u(r10)
            A4.a r10 = new A4.a
            r4 = 18
            r10.<init>(r9, r4)
            K9.F.x()
            K9.x r4 = K9.x.f4883a
            K9.w r5 = K9.w.f4882a
            nc.a r6 = V3.b.b()
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.String r8 = "/mobile.gift_card/index"
            tc.f r4 = w1.AbstractC4549a.k(r8, r7, r1, r6, r4)
            java.lang.String r6 = ""
            java.lang.Class<com.example.shortsky.data.GiftCardData> r7 = com.example.shortsky.data.GiftCardData.class
            java.lang.String r8 = "type"
            java.lang.reflect.Type r5 = com.applovin.impl.N.p(r4, r6, r5, r7, r8)
            java.lang.reflect.Type r6 = wc.d.c(r5)
            if (r6 != 0) goto L62
            r6 = r5
        L62:
            V3.a r7 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
            java.lang.reflect.Type[] r8 = new java.lang.reflect.Type[r1]
            r8[r0] = r6
            r7.<init>(r8)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r0 == 0) goto L75
            goto L7c
        L75:
            pa.c r0 = new pa.c
            r5 = 6
            r0.<init>(r7, r5)
            r7 = r0
        L7c:
            Za.J r0 = P4.f.J(r4, r7)
            r4 = 2
            h1.c r0 = M4.l.z(r0, r4)
            W3.b r4 = new W3.b
            r4.<init>(r1, r10)
            r2.f33868a = r9
            r2.f33871d = r1
            java.lang.Object r10 = M4.l.J(r0, r4, r2)
            if (r10 != r3) goto L96
            return r3
        L96:
            r0 = r9
        L97:
            com.example.shortsky.data.GiftCardData r10 = (com.example.shortsky.data.GiftCardData) r10
            if (r10 == 0) goto Lb0
            androidx.lifecycle.MutableLiveData r1 = r0.f33872c
            java.util.List r2 = r10.getGiftCardList()
            r1.setValue(r2)
            androidx.lifecycle.MutableLiveData r1 = r0.f33873d
            com.example.shortsky.data.Yue r10 = r10.getYue()
            r1.setValue(r10)
            r0.a()
        Lb0:
            J9.A r10 = J9.A.f4453a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.y.d(N9.d):java.lang.Object");
    }
}
