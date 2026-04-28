package w4;

import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.modules.point.PointTaskActivity;
import i4.C3677h;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RewardTaskModel f38531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(PointTaskActivity pointTaskActivity, RewardTaskModel rewardTaskModel, N9.d dVar, int i7) {
        super(3, dVar);
        this.f38528a = i7;
        this.f38530c = pointTaskActivity;
        this.f38531d = rewardTaskModel;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f38528a) {
            case 0:
                return new r(this.f38530c, this.f38531d, dVar, 0).invokeSuspend(J9.A.f4453a);
            case 1:
                return new r(this.f38530c, this.f38531d, dVar, 1).invokeSuspend(J9.A.f4453a);
            case 2:
                return new r(this.f38530c, this.f38531d, dVar, 2).invokeSuspend(J9.A.f4453a);
            case 3:
                return new r(this.f38530c, this.f38531d, dVar, 3).invokeSuspend(J9.A.f4453a);
            default:
                return new r(this.f38530c, this.f38531d, dVar, 4).invokeSuspend(J9.A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f38528a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f38529b;
                if (i7 == 0) {
                    I4.d.u(obj);
                    E eL = this.f38530c.l();
                    String tid = this.f38531d.getTid();
                    this.f38529b = 1;
                    if (eL.e(tid, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            case 1:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f38529b;
                if (i9 == 0) {
                    I4.d.u(obj);
                    E eL2 = this.f38530c.l();
                    String tid2 = this.f38531d.getTid();
                    this.f38529b = 1;
                    if (eL2.e(tid2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            case 2:
                O9.a aVar3 = O9.a.f6161a;
                int i10 = this.f38529b;
                if (i10 == 0) {
                    I4.d.u(obj);
                    E eL3 = this.f38530c.l();
                    String tid3 = this.f38531d.getTid();
                    this.f38529b = 1;
                    if (eL3.d(tid3, new C3677h(1), this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            case 3:
                O9.a aVar4 = O9.a.f6161a;
                int i11 = this.f38529b;
                if (i11 == 0) {
                    I4.d.u(obj);
                    PointTaskActivity pointTaskActivity = this.f38530c;
                    E eL4 = pointTaskActivity.l();
                    RewardTaskModel rewardTaskModel = this.f38531d;
                    String tid4 = rewardTaskModel.getTid();
                    o oVar = new o(pointTaskActivity, rewardTaskModel, 3);
                    this.f38529b = 1;
                    if (eL4.f(tid4, oVar, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            default:
                O9.a aVar5 = O9.a.f6161a;
                int i12 = this.f38529b;
                if (i12 == 0) {
                    I4.d.u(obj);
                    E eL5 = this.f38530c.l();
                    String tid5 = this.f38531d.getTid();
                    this.f38529b = 1;
                    if (eL5.f(tid5, new C3677h(1), this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
        }
    }
}
