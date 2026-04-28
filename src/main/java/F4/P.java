package f4;

import com.example.shortsky.data.DramaWatchRewardData;
import com.example.shortsky.model.VideoRewardConfig;
import com.example.shortsky.model.VideoRewardModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31839a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new P(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        VideoRewardConfig videoRewardConfig;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31839a;
        if (i7 == 0) {
            I4.d.u(obj);
            J9.j jVar = new J9.j("drama_id", new Integer(1));
            J9.j jVar2 = new J9.j("episode", new Integer(1));
            int i9 = S.f31842b;
            Map mapC = K9.F.C(jVar, jVar2, new J9.j("already_coin", new Integer(S.f())));
            A4.e eVar = new A4.e(19);
            K9.w wVar = K9.w.f4882a;
            tc.f fVarL = AbstractC4549a.l("/mobile.renwu/drama_watch_reward", new Object[0], true, V3.b.b(), mapC);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, DramaWatchRewardData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar2), Long.MAX_VALUE);
            W3.b bVar = new W3.b(1, eVar);
            this.f31839a = 1;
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
        DramaWatchRewardData dramaWatchRewardData = (DramaWatchRewardData) obj;
        if (dramaWatchRewardData != null) {
            int i10 = S.f31842b;
            if (dramaWatchRewardData.getWatchDramaRewardSetting().isEmpty()) {
                S.f31850l = false;
                videoRewardConfig = null;
            } else {
                int totalReward = dramaWatchRewardData.getTotalReward();
                int iD = com.facebook.appevents.i.D(dramaWatchRewardData.getCurrStepReward().getCoin());
                List<DramaWatchRewardData.RewardSetting> watchDramaRewardSetting = dramaWatchRewardData.getWatchDramaRewardSetting();
                ArrayList arrayList = new ArrayList(K9.q.k0(watchDramaRewardSetting, 10));
                Iterator<T> it = watchDramaRewardSetting.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DramaWatchRewardData.RewardSetting) it.next()).toRewardConfig());
                }
                videoRewardConfig = new VideoRewardConfig(totalReward, iD, arrayList);
            }
            S.f31844d = videoRewardConfig;
            if (videoRewardConfig != null) {
                int i11 = S.f31842b;
                S.a();
                VideoRewardModel videoRewardModelE = S.e();
                videoRewardModelE.setCoins(S.f());
                videoRewardModelE.setShowReceiveBtn(dramaWatchRewardData.isReceive());
                float coins = S.e().getCoins();
                Intrinsics.checkNotNull(S.f31844d);
                if (coins >= r2.getCoinsMax()) {
                    videoRewardModelE.setProgress(0.0f);
                }
                videoRewardModelE.setShow(dramaWatchRewardData.isReward());
                videoRewardModelE.notifyChange();
            }
        }
        return J9.A.f4453a;
    }
}
