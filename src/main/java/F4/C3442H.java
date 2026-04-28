package f4;

import com.example.shortsky.model.VideoModel;

/* JADX INFO: renamed from: f4.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3442H extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3444J f31818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public VideoModel f31819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f31821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3444J f31822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31823f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3442H(C3444J c3444j, P9.c cVar) {
        super(cVar);
        this.f31822e = c3444j;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31821d = obj;
        this.f31823f |= Integer.MIN_VALUE;
        return this.f31822e.f(false, this);
    }
}
