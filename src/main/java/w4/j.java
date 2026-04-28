package w4;

import com.example.shortsky.modules.point.PointRaceActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f38493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointRaceActivity f38494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f38496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f38497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38498f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, P9.c cVar) {
        super(cVar);
        this.f38497e = lVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f38496d = obj;
        this.f38498f |= Integer.MIN_VALUE;
        return this.f38497e.d(null, false, this);
    }
}
