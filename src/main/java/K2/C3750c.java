package k2;

import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: k2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3750c extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3756i f33724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p2.h f33725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref.ObjectRef f33728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ref.ObjectRef f33729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ref.ObjectRef f33730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ref.ObjectRef f33731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f33732i;
    public final /* synthetic */ C3756i j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3750c(C3756i c3756i, P9.c cVar) {
        super(cVar);
        this.j = c3756i;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33732i = obj;
        this.k |= Integer.MIN_VALUE;
        return C3756i.b(this.j, null, null, null, null, this);
    }
}
