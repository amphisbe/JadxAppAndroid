package g2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xb.i f32164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f32165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f32166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, P9.c cVar) {
        super(cVar);
        this.f32166d = dVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f32165c = obj;
        this.f32167e |= Integer.MIN_VALUE;
        return this.f32166d.a(this);
    }
}
