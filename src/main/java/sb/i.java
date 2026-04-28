package sb;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f37315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37316c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, N9.d dVar) {
        super(dVar);
        this.f37315b = jVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37314a = obj;
        this.f37316c |= Integer.MIN_VALUE;
        return this.f37315b.emit(null, this);
    }
}
