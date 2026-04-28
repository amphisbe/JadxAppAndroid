package k0;

import ob.C4162q;

/* JADX INFO: loaded from: classes.dex */
public final class z extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K f33659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4162q f33660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K f33662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33663f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(K k, P9.c cVar) {
        super(cVar);
        this.f33662e = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33661d = obj;
        this.f33663f |= Integer.MIN_VALUE;
        return K.b(this.f33662e, null, this);
    }
}
