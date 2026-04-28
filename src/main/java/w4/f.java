package w4;

import com.example.shortsky.modules.point.PointRaceActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38487b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(PointRaceActivity pointRaceActivity, N9.d dVar) {
        super(2, dVar);
        this.f38487b = pointRaceActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f38487b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38486a;
        if (i7 == 0) {
            I4.d.u(obj);
            PointRaceActivity pointRaceActivity = this.f38487b;
            l lVarL = pointRaceActivity.l();
            this.f38486a = 1;
            if (lVarL.d(pointRaceActivity, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return J9.A.f4453a;
    }
}
