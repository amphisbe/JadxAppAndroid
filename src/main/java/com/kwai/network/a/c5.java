package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c5 f21857a = new c5();

    public final void a(String str, Long l9, int i7, List<? extends AdTrackInfo> list, Map<String, String> paramsMap) throws JSONException {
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
        a5.f21715a.a(str, "reportEvent working failed actionType = " + i7);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", String.valueOf(i7));
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        if (l9 != null) {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, l9.longValue());
        }
        ((d9) c9.f21862b).b("alliance_ad_log_failed", jSONObject);
    }
}
