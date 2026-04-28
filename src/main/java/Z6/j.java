package Z6;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f8890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f8892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, P9.c cVar) {
        super(cVar);
        this.f8892c = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8891b = obj;
        this.f8893d |= Integer.MIN_VALUE;
        return this.f8892c.b(this);
    }
}
