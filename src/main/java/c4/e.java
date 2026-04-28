package C4;

import E4.C0404b;
import E4.r;
import J9.A;
import K9.F;
import K9.w;
import android.util.Log;
import androidx.view.LifecycleOwnerKt;
import com.applovin.impl.N;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.JinbiInfoWrapData;
import com.example.shortsky.data.PointTaskReceiveData;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import d.AbstractActivityC3295p;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n0.C4005b;
import ob.AbstractC4133C;
import pa.C4227c;
import rb.InterfaceC4369f;
import w1.AbstractC4549a;
import w4.C4561d;
import y4.B;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i7, N9.d dVar) {
        super(i7, dVar);
        this.f875a = 2;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f875a) {
            case 0:
                return new e((BuyVipActivity) this.f877c, (VipItemModel) this.f878d, (N9.d) obj3, 0).invokeSuspend(A.f4453a);
            case 1:
                return new e((String) this.f877c, (AbstractActivityC3295p) this.f878d, (N9.d) obj3, 1).invokeSuspend(A.f4453a);
            case 2:
                e eVar = new e(3, (N9.d) obj3);
                eVar.f877c = (InterfaceC4369f) obj;
                eVar.f878d = (Throwable) obj2;
                return eVar.invokeSuspend(A.f4453a);
            case 3:
                return new e((PointRaceActivity) this.f877c, (PointRaceTaskModel) this.f878d, (N9.d) obj3, 3).invokeSuspend(A.f4453a);
            default:
                return new e((B) this.f877c, (RewardTaskModel) this.f878d, (N9.d) obj3, 4).invokeSuspend(A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        A a3 = A.f4453a;
        int i7 = 1;
        switch (this.f875a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i9 = this.f876b;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                    return a3;
                }
                I4.d.u(obj);
                BuyVipActivity buyVipActivity = (BuyVipActivity) this.f877c;
                b bVar = new b(buyVipActivity, i7);
                this.f876b = 1;
                return q.d(buyVipActivity, (VipItemModel) this.f878d, bVar, null, this, 20) == aVar ? aVar : a3;
            case 1:
                O9.a aVar2 = O9.a.f6161a;
                int i10 = this.f876b;
                C0404b c0404b = C0404b.f2230a;
                if (i10 == 0) {
                    I4.d.u(obj);
                    this.f876b = 1;
                    obj = c0404b.h((String) this.f877c, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                JinbiInfoWrapData jinbiInfoWrapData = (JinbiInfoWrapData) obj;
                if (jinbiInfoWrapData == null) {
                    return a3;
                }
                LiveEventBus.get("reward_refresh").post(new Integer(0));
                t4.h hVar = t4.h.f37449a;
                t4.h.e();
                C0404b.q((AbstractActivityC3295p) this.f878d, jinbiInfoWrapData.getJinbiXinxi(), null, null, 60);
                return a3;
            case 2:
                O9.a aVar3 = O9.a.f6161a;
                int i11 = this.f876b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                    return a3;
                }
                I4.d.u(obj);
                InterfaceC4369f interfaceC4369f = (InterfaceC4369f) this.f877c;
                Log.e("FirebaseSessionsRepo", "Error reading stored session data.", (Throwable) this.f878d);
                C4005b c4005b = new C4005b(true);
                this.f877c = null;
                this.f876b = 1;
                return interfaceC4369f.emit(c4005b, this) == aVar3 ? aVar3 : a3;
            case 3:
                O9.a aVar4 = O9.a.f6161a;
                int i12 = this.f876b;
                if (i12 == 0) {
                    I4.d.u(obj);
                    w4.l lVarL = ((PointRaceActivity) this.f877c).l();
                    String type = ((PointRaceTaskModel) this.f878d).getType();
                    this.f876b = 1;
                    lVarL.getClass();
                    Map mapB = F.B(new J9.j("type", type));
                    w wVar = w.f4882a;
                    nc.a aVarB = V3.b.b();
                    W3.c cVar = W3.c.f8090a;
                    tc.f fVarL = AbstractC4549a.l("/v1.scoreRace/receive", new Object[0], true, aVarB, mapB);
                    Type typeP = N.p(fVarL, "", wVar, PointTaskReceiveData.class, "type");
                    Type type2 = wc.d.c(typeP);
                    if (type2 == null) {
                        type2 = typeP;
                    }
                    Intrinsics.checkNotNullParameter(type2, "type");
                    uc.a aVar5 = new V3.a(new Type[]{type2});
                    if (!Intrinsics.areEqual(type2, typeP)) {
                        aVar5 = new C4227c(aVar5, 6);
                    }
                    obj = M4.l.J(M4.l.z(P4.f.J(fVarL, aVar5), 2L), new W3.b(1, cVar), this);
                    if (obj == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                PointTaskReceiveData pointTaskReceiveData = (PointTaskReceiveData) obj;
                if (pointTaskReceiveData == null) {
                    return a3;
                }
                PointRaceActivity activity = (PointRaceActivity) this.f877c;
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new C4561d(activity, null), 3);
                String strA = com.example.shortsky.common.language.e.a("receiving_title");
                JinbiInfoData jinbiInfo = pointTaskReceiveData.toJinbiInfoData();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jinbiInfo, "jinbiInfo");
                new x4.k(activity, strA, null, jinbiInfo.getJifen(), jinbiInfo.getTips(), Integer.valueOf(jinbiInfo.getBtnIcon()), jinbiInfo.getBtnText(), new r(0, activity, jinbiInfo)).q();
                return a3;
            default:
                O9.a aVar6 = O9.a.f6161a;
                int i13 = this.f876b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                    return a3;
                }
                I4.d.u(obj);
                String tid = ((RewardTaskModel) this.f878d).getTid();
                this.f876b = 1;
                return ((B) this.f877c).f(tid, this) == aVar6 ? aVar6 : a3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, N9.d dVar, int i7) {
        super(3, dVar);
        this.f875a = i7;
        this.f877c = obj;
        this.f878d = obj2;
    }
}
