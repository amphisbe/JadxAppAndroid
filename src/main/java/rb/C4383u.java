package rb;

/* JADX INFO: renamed from: rb.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4383u extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4384v f37141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4384v f37143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4383u(C4384v c4384v, N9.d dVar) {
        super(dVar);
        this.f37143c = c4384v;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37142b = obj;
        this.f37144d |= Integer.MIN_VALUE;
        return this.f37143c.emit(null, this);
    }
}
