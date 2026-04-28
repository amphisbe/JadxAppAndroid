package com.kwai.network.a;

import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class q3 implements p8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h4 f23060a;

    public q3(h4 interstitialData) {
        Intrinsics.checkNotNullParameter(interstitialData, "interstitialData");
        this.f23060a = interstitialData;
    }

    public final void a(int i7, Map<String, String> paramsMap) throws JSONException {
        h4 h4Var = this.f23060a;
        String str = h4Var.f22242b;
        Long lValueOf = Long.valueOf(h4Var.f22244d.creativeId);
        List<AdTrackInfo> list = this.f23060a.f22244d.adTrackInfo;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        boolean z3 = false;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AdTrackInfo adTrackInfo = (AdTrackInfo) it.next();
                if (i7 == adTrackInfo.actionType) {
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
        jSONObject.put("msg", String.valueOf(i7));
        ((d9) c9.f21863c).b("alliance_ad_log_failed", jSONObject);
    }

    public void sendBidLose(String str, String str2) throws JSONException {
        g4.f22139a.b(this.f23060a.f22242b, "sendBidLose");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_LOSS, str);
        if (str2 == null || str2.length() == 0) {
            str2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_PRICE, str2);
        a(1302, linkedHashMap);
    }

    public void sendBidWin(String str) throws JSONException {
        g4.f22139a.b(this.f23060a.f22242b, "sendBidWin");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_MIN_TO_WIN, str);
        a(1301, linkedHashMap);
    }
}
