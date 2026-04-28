package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m8.InterfaceC3925a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class u4 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KNAdInfo f23361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3925a f23363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W9.a f23364d;

    public u4(KNAdInfo kNAdInfo, String str, InterfaceC3925a interfaceC3925a, W9.a playTimeInvoke) {
        Intrinsics.checkNotNullParameter(playTimeInvoke, "playTimeInvoke");
        this.f23361a = kNAdInfo;
        this.f23362b = str;
        this.f23363c = interfaceC3925a;
        this.f23364d = playTimeInvoke;
    }

    @Override // com.kwai.network.a.dn
    public void a(t1 action) throws JSONException {
        InterfaceC3925a interfaceC3925a;
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> map = action.f23281a;
        int iG = C3139f.g(map != null ? map.get(AllianceConstants.Report.PARAM_KEY_ACTION_TYPE) : null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_PLAY_TIME, String.valueOf(((Number) this.f23364d.invoke()).longValue()));
        Map<String, String> map2 = action.f23281a;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        if (iG == 400) {
            InterfaceC3925a interfaceC3925a2 = this.f23363c;
            if (interfaceC3925a2 != null) {
                interfaceC3925a2.onRewardEarned();
            }
            String str = this.f23362b;
            KNAdInfo kNAdInfo = this.f23361a;
            Long lValueOf = kNAdInfo != null ? Long.valueOf(kNAdInfo.creativeId) : null;
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("track_id", str);
            }
            if (lValueOf != null) {
                jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, lValueOf.longValue());
            }
            ((d9) c9.f21862b).a("alliance_ad_earned", jSONObject);
        }
        if (iG == 23 && (interfaceC3925a = this.f23363c) != null) {
            interfaceC3925a.onAdPlayComplete();
        }
        c5 c5Var = c5.f21857a;
        String str2 = this.f23362b;
        KNAdInfo kNAdInfo2 = this.f23361a;
        Long lValueOf2 = kNAdInfo2 != null ? Long.valueOf(kNAdInfo2.creativeId) : null;
        KNAdInfo kNAdInfo3 = this.f23361a;
        c5Var.a(str2, lValueOf2, iG, kNAdInfo3 != null ? kNAdInfo3.adTrackInfo : null, linkedHashMap);
    }
}
