package rb;

/* JADX INFO: renamed from: rb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4365b extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qb.x f37056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4366c f37058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4365b(C4366c c4366c, P9.c cVar) {
        super(cVar);
        this.f37058c = c4366c;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37057b = obj;
        this.f37059d |= Integer.MIN_VALUE;
        return this.f37058c.b(null, this);
    }
}
