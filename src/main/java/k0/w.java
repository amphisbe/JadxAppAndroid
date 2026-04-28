package k0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f33652c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, N9.d dVar) {
        super(dVar);
        this.f33652c = xVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33650a = obj;
        this.f33651b |= Integer.MIN_VALUE;
        return this.f33652c.emit(null, this);
    }
}
