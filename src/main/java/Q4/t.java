package q4;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f36308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f36310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, P9.c cVar) {
        super(cVar);
        this.f36310c = uVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36309b = obj;
        this.f36311d |= Integer.MIN_VALUE;
        return this.f36310c.d(this);
    }
}
