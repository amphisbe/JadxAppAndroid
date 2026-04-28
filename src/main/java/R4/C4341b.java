package r4;

import J9.A;
import W9.p;
import com.example.shortsky.modules.launch.LaunchActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: r4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4341b extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f36927b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4341b(LaunchActivity launchActivity, N9.d dVar) {
        super(2, dVar);
        this.f36927b = launchActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4341b(this.f36927b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4341b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            r0 = 1
            O9.a r1 = O9.a.f6161a
            int r2 = r12.f36926a
            com.example.shortsky.modules.launch.LaunchActivity r3 = r12.f36927b
            if (r2 == 0) goto L17
            if (r2 != r0) goto Lf
            I4.d.u(r13)
            goto L2b
        Lf:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L17:
            I4.d.u(r13)
            androidx.lifecycle.ViewModelLazy r13 = r3.f19341g
            java.lang.Object r13 = r13.getValue()
            r4.k r13 = (r4.k) r13
            r12.f36926a = r0
            java.lang.Object r13 = r13.d(r12)
            if (r13 != r1) goto L2b
            return r1
        L2b:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L77
            com.example.shortsky.Config r13 = com.example.shortsky.Config.INSTANCE
            boolean r13 = r13.getAudit()
            if (r13 == 0) goto L73
            E4.b0 r13 = E4.b0.f2232a
            boolean r13 = E4.b0.l()
            if (r13 != 0) goto L73
            c4.J r13 = new c4.J
            java.lang.String r1 = "paste_tips"
            java.lang.String r6 = com.example.shortsky.common.language.e.a(r1)
            java.lang.String r1 = "allow_no"
            java.lang.String r7 = com.example.shortsky.common.language.e.a(r1)
            java.lang.String r1 = "allow"
            java.lang.String r8 = com.example.shortsky.common.language.e.a(r1)
            ob.X r10 = new ob.X
            r1 = 21
            r10.<init>(r1)
            com.example.shortsky.modules.launch.LaunchActivity r5 = r12.f36927b
            r9 = 0
            r11 = 16
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r4.a r1 = new r4.a
            r1.<init>(r3, r0)
            r13.u(r1)
            r13.q()
            goto L9b
        L73:
            r3.t()
            goto L9b
        L77:
            c4.O r13 = new c4.O
            java.lang.String r0 = "error_network"
            java.lang.String r6 = com.example.shortsky.common.language.e.a(r0)
            java.lang.String r0 = "button_retry"
            java.lang.String r7 = com.example.shortsky.common.language.e.a(r0)
            r4.a r8 = new r4.a
            r0 = 2
            r8.<init>(r3, r0)
            ob.X r9 = new ob.X
            r0 = 22
            r9.<init>(r0)
            com.example.shortsky.modules.launch.LaunchActivity r5 = r12.f36927b
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r13.q()
        L9b:
            J9.A r13 = J9.A.f4453a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.C4341b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
