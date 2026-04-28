package y4;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f39395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W9.a f39396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f39397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f39398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39399e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(B b8, P9.c cVar) {
        super(cVar);
        this.f39398d = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39397c = obj;
        this.f39399e |= Integer.MIN_VALUE;
        return this.f39398d.e(null, null, this);
    }
}
