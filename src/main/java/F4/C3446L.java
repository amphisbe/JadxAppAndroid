package f4;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3446L extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f31835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31836b;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3446L(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        ((C3446L) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
        return O9.a.f6161a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0025 -> B:6:0x000e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3446L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
