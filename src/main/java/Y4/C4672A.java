package y4;

import com.example.shortsky.data.WatchDramaData;

/* JADX INFO: renamed from: y4.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4672A extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f39320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WatchDramaData f39321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f39322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f39323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4672A(B b8, P9.c cVar) {
        super(cVar);
        this.f39323d = b8;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f39322c = obj;
        this.f39324e |= Integer.MIN_VALUE;
        return this.f39323d.j(this);
    }
}
