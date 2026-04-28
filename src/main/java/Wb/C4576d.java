package wb;

/* JADX INFO: renamed from: wb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4576d extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4577e f38641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f38642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4577e f38643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4576d(C4577e c4577e, P9.c cVar) {
        super(cVar);
        this.f38643c = c4577e;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38642b = obj;
        this.f38644d |= Integer.MIN_VALUE;
        return this.f38643c.d(this);
    }
}
