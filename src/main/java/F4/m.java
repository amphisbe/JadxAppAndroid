package F4;

import J9.A;
import K9.F;
import W9.p;
import com.adjust.sdk.AdjustAttribution;
import com.applovin.impl.N;
import com.example.shortsky.data.MtgData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import h1.C3578c;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustAttribution f2954b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AdjustAttribution adjustAttribution, N9.d dVar) {
        super(2, dVar);
        this.f2954b = adjustAttribution;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new m(this.f2954b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2953a;
        AdjustAttribution adjustAttribution = this.f2954b;
        if (i7 == 0) {
            I4.d.u(obj);
            String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
            String strF = com.facebook.appevents.i.f(strValueOf);
            Intrinsics.checkNotNullExpressionValue(strF, "encrtpyMD5(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = strF.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strF2 = com.facebook.appevents.i.f("ffabc470a1afed86a2ce8318f36833ae" + lowerCase);
            Intrinsics.checkNotNullExpressionValue(strF2, "encrtpyMD5(...)");
            String lowerCase2 = strF2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            Map mapC = F.C(new J9.j("access-key", "071d5f73deb6562479ac195596e7a2c9"), new J9.j(BidResponsed.KEY_TOKEN, lowerCase2), new J9.j(CampaignEx.JSON_KEY_TIMESTAMP, strValueOf));
            Map mapC2 = F.C(new J9.j(CampaignEx.JSON_KEY_PACKAGE_NAME, "com.formal.shortsky"), new J9.j("campaign_id", adjustAttribution.campaign));
            A4.e eVar = new A4.e(18);
            nc.a aVarB = V3.b.b();
            Object[] formatArgs = new Object[0];
            String strM = "https://ss-api.mintegral.com/api/open/v1/campaign";
            Intrinsics.checkNotNullParameter("https://ss-api.mintegral.com/api/open/v1/campaign", "url");
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            Object[] objArrCopyOf = Arrays.copyOf(formatArgs, 0);
            if (objArrCopyOf.length != 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
                strM = N.m("https://ss-api.mintegral.com/api/open/v1/campaign", "format(...)", objArrCopyOf2.length, objArrCopyOf2);
            }
            tc.d param = new tc.d(strM, tc.c.f37702a);
            Intrinsics.checkNotNullExpressionValue(param, "get(...)");
            Intrinsics.checkNotNullParameter(param, "param");
            tc.f fVar = new tc.f(param);
            fVar.N(false);
            fVar.P(aVarB);
            fVar.R(mapC2);
            fVar.M(mapC);
            fVar.O();
            uc.a aVarD0 = uc.b.D0(S3.b.x(Reflection.typeOf(MtgData.class)));
            Intrinsics.checkNotNullExpressionValue(aVarD0, "wrap(...)");
            C3578c c3578cZ = M4.l.z(P4.f.J(fVar, aVarD0), 2L);
            W3.b bVar = new W3.b(0, eVar);
            this.f2953a = 1;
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
        MtgData mtgData = (MtgData) obj;
        if (mtgData != null && !mtgData.getData().getList().isEmpty()) {
            String msg = "MtgData " + mtgData.getData().getList().get(0).getCampaignName();
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            String campaignName = mtgData.getData().getList().get(0).getCampaignName();
            adjustAttribution.campaign = AbstractC3879d.n(campaignName, "|", adjustAttribution.campaign);
            J4.i.k(adjustAttribution, campaignName);
        }
        return A.f4453a;
    }
}
