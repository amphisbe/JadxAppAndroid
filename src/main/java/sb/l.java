package sb;

import J9.A;
import ob.InterfaceC4131A;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qb.n f37324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f37325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f37329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4368e[] f37330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A4.j f37331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37332i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(InterfaceC4368e[] interfaceC4368eArr, A4.j jVar, InterfaceC4369f interfaceC4369f, N9.d dVar) {
        super(2, dVar);
        this.f37330g = interfaceC4368eArr;
        this.f37331h = jVar;
        this.f37332i = interfaceC4369f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        l lVar = new l(this.f37330g, this.f37331h, this.f37332i, dVar);
        lVar.f37329f = obj;
        return lVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        if (r6 != 0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf A[LOOP:0: B:29:0x00cf->B:46:?, LOOP_START, PHI: r6 r12
  0x00cf: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:27:0x00cc, B:46:?] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r12v7 K9.A) = (r12v6 K9.A), (r12v13 K9.A) binds: [B:27:0x00cc, B:46:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0108 -> B:19:0x00af). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
