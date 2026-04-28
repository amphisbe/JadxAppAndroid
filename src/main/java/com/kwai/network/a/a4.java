package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k8.InterfaceC3785a;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a4 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KNAdInfo f21711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3785a f21713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W9.a f21714d;

    public a4(KNAdInfo kNAdInfo, String str, InterfaceC3785a interfaceC3785a, W9.a playTimeInvoke) {
        Intrinsics.checkNotNullParameter(playTimeInvoke, "playTimeInvoke");
        this.f21711a = kNAdInfo;
        this.f21712b = str;
        this.f21713c = interfaceC3785a;
        this.f21714d = playTimeInvoke;
    }

    @Override // com.kwai.network.a.dn
    public void a(t1 action) throws JSONException {
        InterfaceC3785a interfaceC3785a;
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> map = action.f23281a;
        int iG = C3139f.g(map != null ? map.get(AllianceConstants.Report.PARAM_KEY_ACTION_TYPE) : null);
        LinkedHashMap paramsMap = new LinkedHashMap();
        paramsMap.put(AllianceConstants.Report.PARAM_KEY_PLAY_TIME, String.valueOf(((Number) this.f21714d.invoke()).longValue()));
        Map<String, String> map2 = action.f23281a;
        if (map2 != null) {
            paramsMap.putAll(map2);
        }
        if (iG == 23 && (interfaceC3785a = this.f21713c) != null) {
            interfaceC3785a.onAdPlayComplete();
        }
        String str = this.f21712b;
        KNAdInfo kNAdInfo = this.f21711a;
        Long lValueOf = kNAdInfo != null ? Long.valueOf(kNAdInfo.creativeId) : null;
        KNAdInfo kNAdInfo2 = this.f21711a;
        List<AdTrackInfo> list = kNAdInfo2 != null ? kNAdInfo2.adTrackInfo : null;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        boolean z3 = false;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AdTrackInfo adTrackInfo = (AdTrackInfo) it.next();
                if (iG == adTrackInfo.actionType) {
                    List<AdTrackInfo.AdTrackUrl> list2 = adTrackInfo.adTrackUrl;
                    if (list2 != null) {
                        for (AdTrackInfo.AdTrackUrl adTrackUrl : list2) {
                            if (!TextUtils.isEmpty(adTrackUrl.url)) {
                                u8.a(new fp(adTrackUrl.url), paramsMap);
                                z3 = true;
                            }
                        }
                    }
                }
            }
        }
        if (z3) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, lValueOf);
        jSONObject.put("msg", String.valueOf(iG));
        ((d9) c9.f21863c).b("alliance_ad_log_failed", jSONObject);
    }
}
