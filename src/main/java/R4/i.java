package r4;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f36943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f36946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36947e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, P9.c cVar) {
        super(cVar);
        this.f36946d = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36945c = obj;
        this.f36947e |= Integer.MIN_VALUE;
        return this.f36946d.f(this);
    }
}
