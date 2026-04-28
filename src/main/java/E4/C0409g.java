package E4;

/* JADX INFO: renamed from: E4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0409g extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0413k f2254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0409g(C0413k c0413k, P9.c cVar) {
        super(cVar);
        this.f2254b = c0413k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2253a = obj;
        this.f2255c |= Integer.MIN_VALUE;
        return this.f2254b.c(null, null, this);
    }
}
