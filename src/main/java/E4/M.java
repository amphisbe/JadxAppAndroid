package E4;

import d.AbstractActivityC3295p;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P9.j f2185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f2186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W9.a f2189g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public M(String str, W9.l lVar, AbstractActivityC3295p abstractActivityC3295p, String str2, String str3, W9.a aVar, N9.d dVar) {
        super(3, dVar);
        this.f2184b = str;
        this.f2185c = (P9.j) lVar;
        this.f2186d = abstractActivityC3295p;
        this.f2187e = str2;
        this.f2188f = str3;
        this.f2189g = aVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P9.j, W9.l] */
    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ?? r22 = this.f2185c;
        String str = this.f2188f;
        W9.a aVar = this.f2189g;
        return new M(this.f2184b, r22, this.f2186d, this.f2187e, str, aVar, (N9.d) obj3).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Type inference failed for: r10v0, types: [P9.j, W9.l] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.M.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
