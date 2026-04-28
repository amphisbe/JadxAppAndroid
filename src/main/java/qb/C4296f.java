package qb;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: qb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4296f extends FunctionReferenceImpl implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4296f f36470a = new C4296f(3, j.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        return J9.A.f4453a;
     */
    @Override // W9.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            r9 = this;
            qb.j r10 = (qb.j) r10
            wb.f r11 = (wb.InterfaceC4578f) r11
            java.util.concurrent.atomic.AtomicLongFieldUpdater r12 = qb.j.f36478d
            r10.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = qb.j.f36483i
            java.lang.Object r12 = r12.get(r10)
            qb.r r12 = (qb.r) r12
        L11:
            boolean r0 = r10.w()
            if (r0 == 0) goto L1e
            G1.a r10 = qb.l.f36498l
            wb.e r11 = (wb.C4577e) r11
            r11.f38650e = r10
            goto L70
        L1e:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = qb.j.f36479e
            long r6 = r0.getAndIncrement(r10)
            int r0 = qb.l.f36490b
            long r0 = (long) r0
            long r2 = r6 / r0
            long r0 = r6 % r0
            int r8 = (int) r0
            long r0 = r12.f37691c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3a
            qb.r r0 = r10.p(r2, r12)
            if (r0 != 0) goto L39
            goto L11
        L39:
            r12 = r0
        L3a:
            r0 = r10
            r1 = r12
            r2 = r8
            r3 = r6
            r5 = r11
            java.lang.Object r0 = r0.H(r1, r2, r3, r5)
            G1.a r1 = qb.l.f36499m
            if (r0 != r1) goto L55
            boolean r10 = r11 instanceof ob.J0
            if (r10 == 0) goto L4e
            ob.J0 r11 = (ob.J0) r11
            goto L4f
        L4e:
            r11 = 0
        L4f:
            if (r11 == 0) goto L70
            r11.c(r12, r8)
            goto L70
        L55:
            G1.a r1 = qb.l.f36501o
            if (r0 != r1) goto L65
            long r0 = r10.t()
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L11
            r12.b()
            goto L11
        L65:
            G1.a r10 = qb.l.f36500n
            if (r0 == r10) goto L73
            r12.b()
            wb.e r11 = (wb.C4577e) r11
            r11.f38650e = r0
        L70:
            J9.A r10 = J9.A.f4453a
            return r10
        L73:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "unexpected"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.C4296f.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
