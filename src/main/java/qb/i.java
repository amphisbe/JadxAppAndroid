package qb;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f36476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36477c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, P9.c cVar) {
        super(cVar);
        this.f36476b = jVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36475a = obj;
        this.f36477c |= Integer.MIN_VALUE;
        Object objD = this.f36476b.D(null, 0, 0L, this);
        return objD == O9.a.f6161a ? objD : new q(objD);
    }
}
