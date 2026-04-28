package E4;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.example.shortsky.Config;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.vungle.ads.internal.signals.SignalManager;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: E4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0418p extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2307c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0418p(long j, int i7, N9.d dVar) {
        super(2, dVar);
        this.f2306b = j;
        this.f2307c = i7;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0418p(this.f2306b, this.f2307c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0418p) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2305a;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapC = K9.F.C(new J9.j("id", new Long(this.f2306b)), new J9.j("episode", new Integer(this.f2307c)));
            A4.e eVar = new A4.e(19);
            K9.w wVar = K9.w.f4882a;
            tc.f fVarL = AbstractC4549a.l("/v1.drama/playTask", new Object[0], true, V3.b.b(), mapC);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, Object.class, "type");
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
            this.f2305a = 1;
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
        Config config = Config.INSTANCE;
        if (config.getPlayTaskCount() < 2147483647L) {
            config.setPlayTaskCount(config.getPlayTaskCount() + 1);
            if (!config.getChannelInfo().getReportEffective()) {
                Intrinsics.checkNotNullParameter("watchDrama24: Config.channelInfo.reportEffective == false", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            } else if (System.currentTimeMillis() - config.getInstallTime() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                Intrinsics.checkNotNullParameter("watchDrama24: Config.installTime", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            } else if (config.getPlayTaskCount() == config.getChannelInfo().getDramaPlayCount()) {
                Adjust.trackEvent(new AdjustEvent("1axazd"));
            } else {
                String msg = "watchDrama24: " + config.getPlayTaskCount() + " - " + config.getChannelInfo().getDramaPlayCount();
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            }
        }
        return Boolean.valueOf(obj != null);
    }
}
