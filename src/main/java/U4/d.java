package u4;

import J9.A;
import K9.F;
import K9.q;
import K9.w;
import K9.x;
import W9.p;
import b4.AbstractC0879d1;
import com.applovin.impl.N;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.InviteOverlayData;
import com.example.shortsky.model.InviteExtraRewardsModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StateLayout f37790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f37791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(StateLayout stateLayout, e eVar, N9.d dVar) {
        super(2, dVar);
        this.f37790b = stateLayout;
        this.f37791c = eVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new d(this.f37790b, this.f37791c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        e eVar;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37789a;
        if (i7 == 0) {
            I4.d.u(obj);
            F.x();
            x xVar = x.f4883a;
            w wVar = w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarK = AbstractC4549a.k("/mobile.promo/invite_overlay", new Object[0], true, aVarB, xVar);
            Type typeP = N.p(fVarK, "", wVar, InviteOverlayData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarK, aVar2), 2L);
            W3.b bVar = new W3.b(1, cVar);
            this.f37789a = 1;
            obj = M4.l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        InviteOverlayData inviteOverlayData = (InviteOverlayData) obj;
        StateLayout stateLayout = this.f37790b;
        if (inviteOverlayData != null) {
            List<InviteOverlayData.Reward> rewardList = inviteOverlayData.getRewardList();
            ArrayList arrayList = new ArrayList(q.k0(rewardList, 10));
            Iterator<T> it = rewardList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                eVar = this.f37791c;
                if (!zHasNext) {
                    break;
                }
                InviteOverlayData.Reward reward = (InviteOverlayData.Reward) it.next();
                int i9 = e.f37792F;
                eVar.getClass();
                arrayList.add(new InviteExtraRewardsModel(reward.getStep(), reward.getReward().getCoin(), reward.getReward().getVipDays(), reward.getDesc(), reward.getStatus()));
            }
            eVar.setList(arrayList);
            eVar.setNum(inviteOverlayData.getSchedule().getCurr());
            eVar.setMaxNum(inviteOverlayData.getSchedule().getCondition());
            eVar.setTips(com.example.shortsky.common.language.e.b("event_per_invite_person", inviteOverlayData.getTotalInviteCount()));
            ((AbstractC0879d1) eVar.getBinding()).B(eVar);
            List<InviteExtraRewardsModel> list = eVar.getList();
            if ((list instanceof Collection) && list.isEmpty()) {
                t4.h hVar = t4.h.f37449a;
                t4.h.e();
                StateLayout.g(stateLayout);
            } else {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((InviteExtraRewardsModel) it2.next()).getState() != 2) {
                        break;
                    }
                }
                t4.h hVar2 = t4.h.f37449a;
                t4.h.e();
                StateLayout.g(stateLayout);
            }
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
