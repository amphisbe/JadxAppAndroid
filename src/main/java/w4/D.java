package w4;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f38469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f38470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f38472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e2, P9.c cVar) {
        super(cVar);
        this.f38472d = e2;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38471c = obj;
        this.f38473e |= Integer.MIN_VALUE;
        return this.f38472d.f(null, null, this);
    }
}
