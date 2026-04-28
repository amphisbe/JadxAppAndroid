package qb;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f36473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36474c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, P9.c cVar) {
        super(cVar);
        this.f36473b = jVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36472a = obj;
        this.f36474c |= Integer.MIN_VALUE;
        Object objC = j.C(this.f36473b, this);
        return objC == O9.a.f6161a ? objC : new q(objC);
    }
}
