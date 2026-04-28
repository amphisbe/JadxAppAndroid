package o3;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f35390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, P9.c cVar) {
        super(cVar);
        this.f35390b = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f35389a = obj;
        this.f35391c |= Integer.MIN_VALUE;
        return this.f35390b.a(this, null, null, null);
    }
}
