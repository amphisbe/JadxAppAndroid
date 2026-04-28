package w4;

/* JADX INFO: renamed from: w4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4556B extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f38459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W9.a f38460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f38462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4556B(E e2, P9.c cVar) {
        super(cVar);
        this.f38462d = e2;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38461c = obj;
        this.f38463e |= Integer.MIN_VALUE;
        return this.f38462d.d(null, null, this);
    }
}
