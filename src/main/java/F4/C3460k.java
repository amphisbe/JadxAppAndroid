package f4;

import E4.C0404b;
import android.app.Activity;
import b4.AbstractC0879d1;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.JinbiInfoWrapData;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.hjq.toast.Toaster;
import com.jeremyliao.liveeventbus.LiveEventBus;
import d.AbstractActivityC3295p;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: f4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3460k extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31877a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3460k(int i7, u4.e eVar, N9.d dVar) {
        super(3, dVar);
        this.f31879c = i7;
        this.f31880d = eVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f31877a) {
            case 0:
                return new C3460k((DramaPlayActivity) this.f31880d, this.f31879c, dVar).invokeSuspend(J9.A.f4453a);
            default:
                return new C3460k(this.f31879c, (u4.e) this.f31880d, dVar).invokeSuspend(J9.A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        int i7;
        J9.A a3 = J9.A.f4453a;
        Object obj2 = this.f31880d;
        int i9 = this.f31879c;
        switch (this.f31877a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i10 = this.f31878b;
                if (i10 == 0) {
                    I4.d.u(obj);
                    this.f31878b = 1;
                    if (AbstractC4133C.k(2000L, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                Toaster.show((CharSequence) "模拟看视频广告成功");
                DramaPlayActivity dramaPlayActivity = (DramaPlayActivity) obj2;
                C3444J c3444jL = dramaPlayActivity.l();
                c3444jL.f31831f++;
                UnlockModel unlockModelD = c3444jL.d(i9);
                if (unlockModelD == null) {
                    return a3;
                }
                DramaPlayActivity.u(dramaPlayActivity, unlockModelD);
                return a3;
            default:
                O9.a aVar2 = O9.a.f6161a;
                int i11 = this.f31878b;
                if (i11 == 0) {
                    I4.d.u(obj);
                    Map mapB = K9.F.B(new J9.j("step", new Integer(i9)));
                    K9.w wVar = K9.w.f4882a;
                    nc.a aVarB = V3.b.b();
                    W3.c cVar = W3.c.f8090a;
                    tc.f fVarL = AbstractC4549a.l("/mobile.promo/get_invite_overlay_reward", new Object[0], true, aVarB, mapB);
                    Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, JinbiInfoWrapData.class, "type");
                    Type type = wc.d.c(typeP);
                    if (type == null) {
                        type = typeP;
                    }
                    Intrinsics.checkNotNullParameter(type, "type");
                    uc.a aVar3 = new V3.a(new Type[]{type});
                    if (!Intrinsics.areEqual(type, typeP)) {
                        aVar3 = new C4227c(aVar3, 6);
                    }
                    C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar3), 2L);
                    W3.b bVar = new W3.b(1, cVar);
                    this.f31878b = 1;
                    obj = M4.l.J(c3578cZ, bVar, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                JinbiInfoWrapData jinbiInfoWrapData = (JinbiInfoWrapData) obj;
                if (jinbiInfoWrapData == null) {
                    return a3;
                }
                t4.h hVar = t4.h.f37449a;
                t4.h.e();
                int i12 = u4.e.f37792F;
                u4.e eVar = (u4.e) obj2;
                Activity activity = eVar.getActivity();
                AbstractActivityC3295p abstractActivityC3295p = activity instanceof AbstractActivityC3295p ? (AbstractActivityC3295p) activity : null;
                if (abstractActivityC3295p != null) {
                    jinbiInfoWrapData.getJinbiXinxi().setVipDays(com.facebook.appevents.i.D(jinbiInfoWrapData.getVipDays()));
                    if (jinbiInfoWrapData.getJinbiXinxi().getVipDays() > 0) {
                        LiveEventBus.get("vip_state_refresh").post(Boolean.TRUE);
                        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new u4.c(2, null), 3);
                    }
                    C0404b.q(abstractActivityC3295p, jinbiInfoWrapData.getJinbiXinxi(), null, null, 60);
                    List<InviteExtraRewardsModel> list = eVar.getList();
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i7 = 0;
                    } else {
                        Iterator<T> it = list.iterator();
                        i7 = 0;
                        while (it.hasNext()) {
                            if (((InviteExtraRewardsModel) it.next()).getState() == 2 && (i7 = i7 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    }
                    if (i7 == eVar.getList().size() - 1) {
                        eVar.c();
                    }
                }
                StateLayout stateLayout = ((AbstractC0879d1) eVar.getBinding()).f11179u;
                stateLayout.getClass();
                StateLayout.j(stateLayout, null, true, false, 5);
                return a3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3460k(DramaPlayActivity dramaPlayActivity, int i7, N9.d dVar) {
        super(3, dVar);
        this.f31880d = dramaPlayActivity;
        this.f31879c = i7;
    }
}
