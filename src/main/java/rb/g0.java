package rb;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.viewpager.widget.b f37091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37092c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.viewpager.widget.b bVar, N9.d dVar) {
        super(dVar);
        this.f37091b = bVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37090a = obj;
        this.f37092c |= Integer.MIN_VALUE;
        this.f37091b.collect(null, this);
        return O9.a.f6161a;
    }
}
