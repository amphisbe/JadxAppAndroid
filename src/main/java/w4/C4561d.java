package w4;

import com.example.shortsky.modules.point.PointRaceActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: w4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4561d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38483b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4561d(PointRaceActivity pointRaceActivity, N9.d dVar) {
        super(2, dVar);
        this.f38483b = pointRaceActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4561d(this.f38483b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4561d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38482a;
        if (i7 == 0) {
            I4.d.u(obj);
            PointRaceActivity pointRaceActivity = this.f38483b;
            l lVarL = pointRaceActivity.l();
            this.f38482a = 1;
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
