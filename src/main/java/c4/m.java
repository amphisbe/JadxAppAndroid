package C4;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f895c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, P9.c cVar) {
        super(cVar);
        this.f894b = qVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f893a = obj;
        this.f895c |= Integer.MIN_VALUE;
        return this.f894b.a(0, null, this);
    }
}
