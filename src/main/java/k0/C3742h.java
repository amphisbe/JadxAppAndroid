package k0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: k0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3742h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC3738d f33623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f33627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f33628g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3742h(List list, ArrayList arrayList, N9.d dVar) {
        super(2, dVar);
        this.f33627f = list;
        this.f33628g = arrayList;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C3742h c3742h = new C3742h(this.f33627f, this.f33628g, dVar);
        c3742h.f33626e = obj;
        return c3742h;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3742h) create(obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[RETURN] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r9.f33625d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f33622a
            java.lang.Object r4 = r9.f33626e
            java.util.List r4 = (java.util.List) r4
            I4.d.u(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.f33624c
            k0.d r4 = r9.f33623b
            java.util.Iterator r5 = r9.f33622a
            java.lang.Object r6 = r9.f33626e
            java.util.List r6 = (java.util.List) r6
            I4.d.u(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            I4.d.u(r10)
            java.lang.Object r10 = r9.f33626e
            java.util.List r1 = r9.f33627f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r9.f33628g
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            k0.d r5 = (k0.InterfaceC3738d) r5
            r9.f33626e = r4
            r9.f33622a = r1
            r9.f33623b = r5
            r9.f33624c = r10
            r9.f33625d = r3
            java.lang.Object r6 = r5.shouldMigrate(r10, r9)
            if (r6 != r0) goto L5b
            return r0
        L5b:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L84
            k0.g r10 = new k0.g
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.f33626e = r4
            r9.f33622a = r5
            r9.f33623b = r7
            r9.f33624c = r7
            r9.f33625d = r2
            java.lang.Object r10 = r6.migrate(r1, r9)
            if (r10 != r0) goto L82
            return r0
        L82:
            r1 = r5
            goto L3e
        L84:
            r10 = r1
            goto L82
        L86:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.C3742h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
