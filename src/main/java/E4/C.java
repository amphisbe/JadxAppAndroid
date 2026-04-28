package E4;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0404b f2140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C0404b c0404b, P9.c cVar) {
        super(cVar);
        this.f2140c = c0404b;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2139b = obj;
        this.f2141d |= Integer.MIN_VALUE;
        return this.f2140c.h(null, this);
    }
}
