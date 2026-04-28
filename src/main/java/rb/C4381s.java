package rb;

/* JADX INFO: renamed from: rb.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4381s extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.viewpager.widget.b f37135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.viewpager.widget.b f37136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC4369f f37137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4381s(androidx.viewpager.widget.b bVar, N9.d dVar) {
        super(dVar);
        this.f37135c = bVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37133a = obj;
        this.f37134b |= Integer.MIN_VALUE;
        return this.f37135c.collect(null, this);
    }
}
