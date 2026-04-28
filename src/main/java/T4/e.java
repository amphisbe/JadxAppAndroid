package t4;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f37444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37445c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, P9.c cVar) {
        super(cVar);
        this.f37444b = hVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37443a = obj;
        this.f37445c |= Integer.MIN_VALUE;
        return this.f37444b.d(this);
    }
}
