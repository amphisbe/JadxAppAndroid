package q3;

import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: q3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4262h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P9.j f36209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f36210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4262h(TransactionActivity transactionActivity, W9.p pVar, String str, N9.d dVar) {
        super(2, dVar);
        this.f36208b = transactionActivity;
        this.f36209c = (P9.j) pVar;
        this.f36210d = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4262h(this.f36208b, this.f36209c, this.f36210d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4262h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Type inference failed for: r1v1, types: [P9.j, W9.p] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r8.f36207a
            J9.A r2 = J9.A.f4453a
            r3 = 1
            r4 = 2
            com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity r5 = r8.f36208b
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r4) goto L14
            I4.d.u(r9)
            goto L65
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            I4.d.u(r9)
            goto L4e
        L20:
            I4.d.u(r9)
            int r9 = com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity.f19141c
            q3.H r9 = r5.i()
            androidx.lifecycle.MediatorLiveData r9 = r9.f36191f
            java.lang.Object r9 = r9.getValue()
            com.chuckerteam.chucker.internal.data.entity.HttpTransaction r9 = (com.chuckerteam.chucker.internal.data.entity.HttpTransaction) r9
            if (r9 != 0) goto L43
            r9 = 2131886214(0x7f120086, float:1.9407E38)
            java.lang.String r9 = r5.getString(r9)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            p3.AbstractActivityC4193a.h(r5, r9)
            return r2
        L43:
            r8.f36207a = r3
            P9.j r1 = r8.f36209c
            java.lang.Object r9 = r1.invoke(r9, r8)
            if (r9 != r0) goto L4e
            return r0
        L4e:
            o3.p r9 = (o3.p) r9
            vb.e r1 = ob.M.f35587a
            vb.d r1 = vb.ExecutorC4544d.f38378a
            q3.g r3 = new q3.g
            java.lang.String r6 = r8.f36210d
            r7 = 0
            r3.<init>(r9, r5, r6, r7)
            r8.f36207a = r4
            java.lang.Object r9 = ob.AbstractC4133C.G(r1, r3, r8)
            if (r9 != r0) goto L65
            return r0
        L65:
            android.content.Intent r9 = (android.content.Intent) r9
            if (r9 == 0) goto L6d
            r5.startActivity(r9)
            goto L7c
        L6d:
            android.content.Context r9 = r5.getApplicationContext()
            r0 = 2131886193(0x7f120071, float:1.9406958E38)
            r1 = 0
            android.widget.Toast r9 = android.widget.Toast.makeText(r9, r0, r1)
            r9.show()
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.C4262h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
