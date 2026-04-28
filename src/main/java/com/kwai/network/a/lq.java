package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lq implements v7<KNData> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        KNData kNData = (KNData) u7Var;
        if (jSONObject == null) {
            return;
        }
        kNData.f23945a = jSONObject.optString("cliendReqId");
        if (JSONObject.NULL.toString().equals(kNData.f23945a)) {
            kNData.f23945a = "";
        }
        kNData.f23946b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("knAdInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                KNAdInfo kNAdInfo = new KNAdInfo();
                kNAdInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                kNData.f23946b.add(kNAdInfo);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        KNData kNData = (KNData) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = kNData.f23945a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "cliendReqId", kNData.f23945a);
        }
        C3139f.a(jSONObject, "knAdInfo", (List<?>) kNData.f23946b);
        return jSONObject;
    }
}
