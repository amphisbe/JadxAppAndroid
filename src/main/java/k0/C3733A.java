package k0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: renamed from: k0.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3733A extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f33548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C f33550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f33551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f33552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K f33553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33554i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3733A(K k, P9.c cVar) {
        super(cVar);
        this.f33553h = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33552g = obj;
        this.f33554i |= Integer.MIN_VALUE;
        return this.f33553h.d(this);
    }
}
