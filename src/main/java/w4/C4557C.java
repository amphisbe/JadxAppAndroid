package w4;

/* JADX INFO: renamed from: w4.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4557C extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f38464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f38465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f38467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4557C(E e2, P9.c cVar) {
        super(cVar);
        this.f38467d = e2;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38466c = obj;
        this.f38468e |= Integer.MIN_VALUE;
        return this.f38467d.e(null, this);
    }
}
