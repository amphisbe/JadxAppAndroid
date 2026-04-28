package w4;

import com.example.shortsky.modules.point.PointRaceActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PointRaceActivity f38499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f38500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f38501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, P9.c cVar) {
        super(cVar);
        this.f38501c = lVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38500b = obj;
        this.f38502d |= Integer.MIN_VALUE;
        return this.f38501c.e(null, this);
    }
}
