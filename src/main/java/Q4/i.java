package q4;

import E4.b0;
import J9.A;
import K9.F;
import android.text.style.UnderlineSpan;
import b4.AbstractC0894g1;
import com.applovin.impl.N;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.Step;
import com.example.shortsky.data.YaoQingIndexData;
import com.example.shortsky.model.InviteRuleModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f36286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StateLayout f36287c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, StateLayout stateLayout, N9.d dVar) {
        super(2, dVar);
        this.f36286b = mVar;
        this.f36287c = stateLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new i(this.f36286b, this.f36287c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36285a;
        if (i7 == 0) {
            I4.d.u(obj);
            F.x();
            K9.x xVar = K9.x.f4883a;
            K9.w wVar = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarK = AbstractC4549a.k("/mobile.user/yaoqing", new Object[0], true, aVarB, xVar);
            Type typeP = N.p(fVarK, "", wVar, YaoQingIndexData.class, "type");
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
            this.f36285a = 1;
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
        YaoQingIndexData data = (YaoQingIndexData) obj;
        StateLayout stateLayout = this.f36287c;
        if (data != null) {
            m mVar = this.f36286b;
            y yVar = (y) mVar.f36295G.getValue();
            yVar.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            yVar.f36337c = data.getMaxCoin();
            com.example.shortsky.common.language.e.b("invite_button_des", data.getMaxCoin());
            yVar.f36338d = String.valueOf(data.getInviteData().getCount());
            yVar.f36339e = String.valueOf(data.getInviteData().getRewardCoin());
            yVar.f36340f = data.getInviteLevelSetting();
            Math.max(data.getUserInfo().getInviteQuality() - 1, 0);
            List listC1 = K9.t.c1(data.getInviteStepRewardSetting().values());
            ArrayList<Step> arrayList = new ArrayList();
            for (Object obj2 : listC1) {
                if (((Step) obj2).getStatus()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
            for (Step step : arrayList) {
                arrayList2.add(new InviteRuleModel(step.getCoin(), "0", step.getText()));
            }
            yVar.f36341g = arrayList2;
            data.getInviteRuleDesc();
            yVar.f36342h.setValue(com.example.shortsky.common.language.e.b("invite_kol_desc", String.valueOf(data.getKolUpgradeRule().getRegCount())));
            yVar.f36343i.setValue(Boolean.valueOf(data.getKolUpgradeRule().getRegCount() > 0));
            String tutorialUrl = data.getTutorialUrl();
            yVar.k = tutorialUrl;
            yVar.j.setValue(Boolean.valueOf(tutorialUrl.length() > 0));
            yVar.f36344l.setValue(C8.a.x(com.example.shortsky.common.language.e.a("promotion_tips"), new UnderlineSpan()));
            ((AbstractC0894g1) mVar.m()).B((y) mVar.f36295G.getValue());
            b0 b0Var = b0.f2232a;
            if (b0.k()) {
                StateLayout.i(stateLayout);
            } else {
                StateLayout.g(stateLayout);
            }
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
