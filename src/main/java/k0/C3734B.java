package k0;

import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: k0.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3734B extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref.ObjectRef f33558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K f33559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f33560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C f33561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33562h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3734B(C c5, P9.c cVar) {
        super(cVar);
        this.f33561g = c5;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33560f = obj;
        this.f33562h |= Integer.MIN_VALUE;
        return this.f33561g.a(null, this);
    }
}
