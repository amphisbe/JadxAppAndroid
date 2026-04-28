package com.kwai.network.a;

import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.c0;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import com.kwai.network.framework.adRequest.info.Impression;
import com.kwai.network.sdk.event.AllianceConstants;
import h8.EnumC3630a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00152\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001d\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010!\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b!\u0010\"J7\u0010$\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006+"}, d2 = {"Lcom/kwai/network/framework/adRequest/impl/InterstitialRewardAdNetFetcher;", "", "<init>", "()V", "", "trackId", "Ln8/b;", "adRequest", "", "isReward", "Lkotlin/Function1;", "Lh8/a;", "LJ9/A;", "failedCallback", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", "buildAdFetchRequest", "(Ljava/lang/String;Ln8/b;ZLW9/l;)Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", "", "Lcom/kwai/network/framework/adRequest/info/Impression;", "impressionList", "id", "", "buildRequestBodyMap", "(Ljava/util/List;ZLjava/lang/String;Ln8/b;)Ljava/util/Map;", "getTrackId", "(Ln8/b;)Ljava/lang/String;", "Lcom/kwai/network/library/base/functions/Consumer;", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "requestCallback", "requestAd", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Lcom/kwai/network/library/base/functions/Consumer;LW9/l;)V", "Lj8/c;", "successCallback", "requestInterstitialAd", "(Lj8/c;Lcom/kwai/network/library/base/functions/Consumer;LW9/l;)V", "Ll8/c;", "requestRewardAd", "(Ll8/c;Lcom/kwai/network/library/base/functions/Consumer;LW9/l;)V", "saveTrackId", "(Ljava/lang/String;Ln8/b;)V", "PARAM_KEY_AD_TYPE", "Ljava/lang/String;", "TAG", "adRequest_release"}, k = 1, mv = {1, 4, 1})
public final class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q5 f23061a = new q5();

    public static final class a extends c0.a<KNData> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z6 f23062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ W9.l f23063c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z6 z6Var, W9.l lVar, Class cls) {
            super(cls);
            this.f23062b = z6Var;
            this.f23063c = lVar;
        }

        @Override // com.kwai.network.a.c0.b
        public void a(c0.c cVar, Exception exc, c0.b.a httpResponse) {
            Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
            gc.a("InterstitialRewardAdNet", "onFailure httpResponse:" + httpResponse.f21849a + ' ' + httpResponse.f21850b);
            this.f23063c.invoke(m5.a(httpResponse.f21849a, httpResponse.f21850b));
        }

        @Override // com.kwai.network.a.c0.b
        public /* bridge */ /* synthetic */ void a(c0.c cVar, Object obj, c0.b.a aVar) {
            a((KNData) obj, aVar);
        }

        public void a(KNData kNData, c0.b.a httpResponse) {
            ArrayList arrayList;
            KNAdInfo kNAdInfo;
            Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
            if (kNData == null || (arrayList = kNData.f23946b) == null || (kNAdInfo = (KNAdInfo) K9.t.E0(arrayList)) == null) {
                return;
            }
            p5 p5Var = new p5(kNAdInfo);
            Intrinsics.checkNotNullParameter("knAdInfo", "dataType");
            w wVar = (w) ServiceManager.get(w.class);
            if (wVar != null) {
                wVar.a(kNAdInfo, "knAdInfo", p5Var);
            }
            this.f23062b.a(kNAdInfo);
        }
    }

    public final String a(n8.b adRequest) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = (String) adRequest.f35037b.get(String.valueOf(adRequest.hashCode()));
        return str != null ? str : "";
    }

    public final void a(c0.c cVar, z6<KNAdInfo> z6Var, W9.l lVar) {
        c0 c0Var;
        if (cVar == null || (c0Var = (c0) ServiceManager.get(c0.class)) == null) {
            return;
        }
        c0Var.a(cVar, new a(z6Var, lVar, KNData.class));
    }

    public final c0.c a(String str, n8.b bVar, boolean z3, W9.l lVar) {
        Object objE;
        Impression impression = new Impression();
        impression.f23994a = bVar.f35036a;
        HashMap map = bVar.f35037b;
        String str2 = (String) map.get(AllianceConstants.Request.BID_FLOOR_CURRENCY);
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                impression.f23996c = str2;
            }
        }
        String str3 = (String) map.get(AllianceConstants.Request.BID_FLOOR_PRICE);
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                try {
                    impression.f23995b = Double.parseDouble(str3);
                    objE = J9.A.f4453a;
                } catch (Throwable th) {
                    objE = I4.d.e(th);
                }
                if (J9.l.a(objE) != null) {
                    impression.f23995b = 0.0d;
                    lVar.invoke(EnumC3630a.BID_FLOOR_ERROR);
                    return null;
                }
            }
        }
        List listX = Yb.l.X(impression);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapA = r5.a(listX, str, bVar);
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.buildCommon…ssionList, id, adRequest)");
        linkedHashMap.putAll(mapA);
        linkedHashMap.put("adType", z3 ? "KN_REWARD_VIDEO" : "KN_INTERSTITIAL");
        t5 t5Var = new t5();
        t5Var.f23368d = w5.f23566a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                t5Var.f23367c.put((String) entry.getKey(), entry.getValue());
            }
        }
        return t5Var;
    }
}
