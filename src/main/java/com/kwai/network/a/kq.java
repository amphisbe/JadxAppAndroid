package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class kq implements v7<KNAdInfo> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        KNAdInfo kNAdInfo = (KNAdInfo) u7Var;
        if (jSONObject == null) {
            return;
        }
        kNAdInfo.campaignId = jSONObject.optLong("campaignId");
        kNAdInfo.unitId = jSONObject.optLong("unitId");
        kNAdInfo.creativeId = jSONObject.optLong("creativeId");
        kNAdInfo.knAdType = jSONObject.optInt("knAdType");
        kNAdInfo.sourceType = jSONObject.optInt("sourceType");
        kNAdInfo.price = jSONObject.optString("price");
        if (JSONObject.NULL.toString().equals(kNAdInfo.price)) {
            kNAdInfo.price = "";
        }
        KNPackInfo kNPackInfo = new KNPackInfo();
        kNAdInfo.knPackInfo = kNPackInfo;
        kNPackInfo.parseJson(jSONObject.optJSONObject("knPackInfo"));
        kNAdInfo.adTrackInfo = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTrackInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                AdTrackInfo adTrackInfo = new AdTrackInfo();
                adTrackInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                kNAdInfo.adTrackInfo.add(adTrackInfo);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        KNAdInfo kNAdInfo = (KNAdInfo) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = kNAdInfo.campaignId;
        if (j != 0) {
            C3139f.a(jSONObject, "campaignId", j);
        }
        long j9 = kNAdInfo.unitId;
        if (j9 != 0) {
            C3139f.a(jSONObject, "unitId", j9);
        }
        long j10 = kNAdInfo.creativeId;
        if (j10 != 0) {
            C3139f.a(jSONObject, "creativeId", j10);
        }
        int i7 = kNAdInfo.knAdType;
        if (i7 != 0) {
            C3139f.a(jSONObject, "knAdType", i7);
        }
        int i9 = kNAdInfo.sourceType;
        if (i9 != 0) {
            C3139f.a(jSONObject, "sourceType", i9);
        }
        String str = kNAdInfo.price;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "price", kNAdInfo.price);
        }
        C3139f.a(jSONObject, "knPackInfo", (u7) kNAdInfo.knPackInfo);
        C3139f.a(jSONObject, "adTrackInfo", (List<?>) kNAdInfo.adTrackInfo);
        return jSONObject;
    }
}
