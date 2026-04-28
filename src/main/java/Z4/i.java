package z4;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f39922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f39923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f39924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, P9.c cVar) {
        super(cVar);
        this.f39924c = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39923b = obj;
        this.f39925d |= Integer.MIN_VALUE;
        return this.f39924c.d(this);
    }
}
