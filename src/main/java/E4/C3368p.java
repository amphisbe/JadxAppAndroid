package e4;

/* JADX INFO: renamed from: e4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3368p extends P3.e {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int r11, N9.d r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r12 instanceof e4.C3367o
            if (r2 == 0) goto L15
            r2 = r12
            e4.o r2 = (e4.C3367o) r2
            int r3 = r2.f31440d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f31440d = r3
            goto L1c
        L15:
            e4.o r2 = new e4.o
            P9.c r12 = (P9.c) r12
            r2.<init>(r10, r12)
        L1c:
            java.lang.Object r12 = r2.f31438b
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f31440d
            K9.w r5 = K9.w.f4882a
            if (r4 == 0) goto L36
            if (r4 != r1) goto L2e
            int r11 = r2.f31437a
            I4.d.u(r12)
            goto La1
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            I4.d.u(r12)
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
            J9.j r4 = new J9.j
            java.lang.String r6 = "page"
            r4.<init>(r6, r12)
            java.util.Map r12 = K9.F.B(r4)
            W3.a r4 = new W3.a
            r6 = 23
            r4.<init>(r6)
            nc.a r6 = V3.b.b()
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.String r8 = "/mobile.gift_card/exchange_record"
            tc.f r12 = w1.AbstractC4549a.l(r8, r7, r1, r6, r12)
            java.lang.String r6 = ""
            java.lang.Class<com.example.shortsky.data.RedeemRecordData> r7 = com.example.shortsky.data.RedeemRecordData.class
            java.lang.String r8 = "type"
            java.lang.reflect.Type r6 = com.applovin.impl.N.p(r12, r6, r5, r7, r8)
            java.lang.reflect.Type r7 = wc.d.c(r6)
            if (r7 != 0) goto L6d
            r7 = r6
        L6d:
            V3.a r9 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            java.lang.reflect.Type[] r8 = new java.lang.reflect.Type[r1]
            r8[r0] = r7
            r9.<init>(r8)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto L80
            goto L87
        L80:
            pa.c r6 = new pa.c
            r7 = 6
            r6.<init>(r9, r7)
            r9 = r6
        L87:
            Za.J r12 = P4.f.J(r12, r9)
            r6 = 2
            h1.c r12 = M4.l.z(r12, r6)
            W3.b r6 = new W3.b
            r6.<init>(r1, r4)
            r2.f31437a = r11
            r2.f31440d = r1
            java.lang.Object r12 = M4.l.J(r12, r6, r2)
            if (r12 != r3) goto La1
            return r3
        La1:
            com.example.shortsky.data.RedeemRecordData r12 = (com.example.shortsky.data.RedeemRecordData) r12
            if (r12 == 0) goto Lba
            com.example.shortsky.model.PageModel r2 = new com.example.shortsky.model.PageModel
            int r3 = r12.getTotalPage()
            if (r11 >= r3) goto Lae
            r0 = r1
        Lae:
            java.util.List r11 = r12.getExchangeData()
            if (r11 != 0) goto Lb5
            goto Lb6
        Lb5:
            r5 = r11
        Lb6:
            r2.<init>(r0, r5)
            goto Lbb
        Lba:
            r2 = 0
        Lbb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.C3368p.d(int, N9.d):java.lang.Object");
    }
}
