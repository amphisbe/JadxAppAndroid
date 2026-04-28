package r4;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f36941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36942c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, P9.c cVar) {
        super(cVar);
        this.f36941b = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36940a = obj;
        this.f36942c |= Integer.MIN_VALUE;
        return this.f36941b.e(this);
    }
}
