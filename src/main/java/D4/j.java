package D4;

import J9.A;
import W9.q;
import b4.z3;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.WithdrawModel;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import k4.w;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WithdrawModel f1451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8.f f1452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(WithdrawActivity withdrawActivity, int i7, WithdrawModel withdrawModel, t8.f fVar, N9.d dVar) {
        super(3, dVar);
        this.f1449b = withdrawActivity;
        this.f1450c = i7;
        this.f1451d = withdrawModel;
        this.f1452e = fVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new j(this.f1449b, this.f1450c, this.f1451d, this.f1452e, (N9.d) obj3).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f1448a;
        WithdrawActivity withdrawActivity = this.f1449b;
        if (i7 == 0) {
            I4.d.u(obj);
            w wVar = (w) withdrawActivity.f19382e.getValue();
            this.f1448a = 1;
            obj = wVar.j(this.f1450c, this.f1451d, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            int i9 = WithdrawActivity.f19380f;
            StateLayout stateLayout = ((z3) withdrawActivity.j()).f11737u;
            stateLayout.getClass();
            StateLayout.j(stateLayout, null, true, false, 5);
            this.f1452e.c();
            w wVar2 = (w) withdrawActivity.f19382e.getValue();
            String strA = com.example.shortsky.common.language.e.a("card_cash_tips");
            wVar2.getClass();
            w.i(null, strA);
        }
        return A.f4453a;
    }
}
