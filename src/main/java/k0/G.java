package k0;

/* JADX INFO: loaded from: classes.dex */
public final class G extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f33583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(K k, P9.c cVar) {
        super(cVar);
        this.f33583d = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33582c = obj;
        this.f33584e |= Integer.MIN_VALUE;
        return this.f33583d.h(this);
    }
}
