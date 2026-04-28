package E4;

import com.example.shortsky.model.VideoModel;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public VideoModel f2261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VideoModel f2262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f2264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(l0 l0Var, P9.c cVar) {
        super(cVar);
        this.f2264e = l0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2263d = obj;
        this.f2265f |= Integer.MIN_VALUE;
        return this.f2264e.e(0L, null, this);
    }
}
