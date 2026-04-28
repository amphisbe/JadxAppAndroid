package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class yp implements v7<AdTrackInfo.AdTrackUrl> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        AdTrackInfo.AdTrackUrl adTrackUrl = (AdTrackInfo.AdTrackUrl) u7Var;
        if (jSONObject == null) {
            return;
        }
        adTrackUrl.url = jSONObject.optString("url");
        if (JSONObject.NULL.toString().equals(adTrackUrl.url)) {
            adTrackUrl.url = "";
        }
        adTrackUrl.urlOpenType = jSONObject.optInt("urlOpenType");
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        AdTrackInfo.AdTrackUrl adTrackUrl = (AdTrackInfo.AdTrackUrl) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = adTrackUrl.url;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "url", adTrackUrl.url);
        }
        int i7 = adTrackUrl.urlOpenType;
        if (i7 != 0) {
            C3139f.a(jSONObject, "urlOpenType", i7);
        }
        return jSONObject;
    }
}
