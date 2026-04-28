package X6;

/* JADX INFO: loaded from: classes3.dex */
public final class K extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L f8354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f8356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8357d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(L l9, P9.c cVar) {
        super(cVar);
        this.f8356c = l9;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8355b = obj;
        this.f8357d |= Integer.MIN_VALUE;
        return L.a(this.f8356c, this);
    }
}
