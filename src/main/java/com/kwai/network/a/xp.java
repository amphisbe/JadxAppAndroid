package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xp implements v7<AdTrackInfo> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        AdTrackInfo adTrackInfo = (AdTrackInfo) u7Var;
        if (jSONObject == null) {
            return;
        }
        adTrackInfo.actionType = jSONObject.optInt("actionType");
        adTrackInfo.adTrackUrl = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTrackUrl");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                AdTrackInfo.AdTrackUrl adTrackUrl = new AdTrackInfo.AdTrackUrl();
                adTrackUrl.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                adTrackInfo.adTrackUrl.add(adTrackUrl);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        AdTrackInfo adTrackInfo = (AdTrackInfo) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i7 = adTrackInfo.actionType;
        if (i7 != 0) {
            C3139f.a(jSONObject, "actionType", i7);
        }
        C3139f.a(jSONObject, "adTrackUrl", (List<?>) adTrackInfo.adTrackUrl);
        return jSONObject;
    }
}
