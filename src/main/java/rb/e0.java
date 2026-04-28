package rb;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f37077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public sb.s f37078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f37080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, P9.c cVar) {
        super(cVar);
        this.f37080d = f0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f37079c = obj;
        this.f37081e |= Integer.MIN_VALUE;
        return this.f37080d.a(this);
    }
}
