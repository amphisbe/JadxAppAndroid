package k0;

import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class F extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f33576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f33578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(K k, P9.c cVar) {
        super(cVar);
        this.f33578d = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33577c = obj;
        this.f33579e |= Integer.MIN_VALUE;
        return this.f33578d.g(this);
    }
}
