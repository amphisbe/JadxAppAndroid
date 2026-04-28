package u4;

import J9.A;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f37808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f37809c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j, j jVar, N9.d dVar) {
        super(2, dVar);
        this.f37808b = j;
        this.f37809c = jVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new i(this.f37808b, this.f37809c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d A[SYNTHETIC] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r11.f37807a
            r2 = 2
            r3 = 1
            u4.j r4 = r11.f37809c
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L1b
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            I4.d.u(r12)
            goto L61
        L1b:
            I4.d.u(r12)
        L1e:
            long r5 = java.lang.System.currentTimeMillis()
            r12 = 1000(0x3e8, float:1.401E-42)
            long r7 = (long) r12
            long r5 = r5 / r7
            long r7 = r11.f37808b
            long r7 = r7 - r5
            r5 = 0
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r9 = 1000(0x3e8, double:4.94E-321)
            if (r12 <= 0) goto L3d
            u4.j.v(r4, r7)
            r11.f37807a = r2
            java.lang.Object r12 = ob.AbstractC4133C.k(r9, r11)
            if (r12 != r0) goto L1e
            return r0
        L3d:
            u4.j.v(r4, r5)
            boolean r12 = r4.getComplete()
            if (r12 == 0) goto L58
            h0.m r12 = r4.getBinding()
            b4.n2 r12 = (b4.AbstractC0924n2) r12
            com.hjq.shape.layout.ShapeLinearLayout r12 = r12.f11447z
            java.lang.String r1 = "timeLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            r1 = 8
            r12.setVisibility(r1)
        L58:
            r11.f37807a = r3
            java.lang.Object r12 = ob.AbstractC4133C.k(r9, r11)
            if (r12 != r0) goto L61
            return r0
        L61:
            int r12 = u4.j.f37810B
            h0.m r12 = r4.getBinding()
            b4.n2 r12 = (b4.AbstractC0924n2) r12
            com.drake.statelayout.StateLayout r12 = r12.f11446y
            r0 = 7
            r1 = 0
            r2 = 0
            com.drake.statelayout.StateLayout.j(r12, r1, r2, r2, r0)
            J9.A r12 = J9.A.f4453a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u4.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
