package k0;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes.dex */
public final class o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W9.p f33635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y1.h f33637c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Y1.h hVar, N9.d dVar) {
        super(2, dVar);
        this.f33637c = hVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new o(this.f33637c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x013b, code lost:
    
        if (r9 == qb.l.f36500n) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013d, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0140, code lost:
    
        if (r3 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0142, code lost:
    
        r0 = new qb.C4295e(r8, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014a, code lost:
    
        r7.n(r9, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0153, code lost:
    
        throw new java.lang.IllegalStateException("unexpected");
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0191 -> B:90:0x0193). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
