package g4;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f32303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f32304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f32305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, P9.c cVar) {
        super(cVar);
        this.f32305c = rVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f32304b = obj;
        this.f32306d |= Integer.MIN_VALUE;
        return this.f32305c.d(this);
    }
}
