package X6;

/* JADX INFO: loaded from: classes3.dex */
public final class A extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f8322c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b8, N9.d dVar) {
        super(dVar);
        this.f8322c = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8320a = obj;
        this.f8321b |= Integer.MIN_VALUE;
        return this.f8322c.emit(null, this);
    }
}
