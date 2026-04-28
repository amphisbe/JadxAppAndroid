package q4;

/* JADX INFO: renamed from: q4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4265b extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4269f f36269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f36272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4269f f36273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4265b(C4269f c4269f, P9.c cVar) {
        super(cVar);
        this.f36273e = c4269f;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36272d = obj;
        this.f36274f |= Integer.MIN_VALUE;
        return C4269f.v(this.f36273e, 0, 0, this);
    }
}
