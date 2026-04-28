package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.StartExtra;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vq implements v7<StartExtra> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        StartExtra startExtra = (StartExtra) u7Var;
        if (jSONObject == null) {
            return;
        }
        startExtra.f24149a = jSONObject.optString("cmd");
        if (JSONObject.NULL.toString().equals(startExtra.f24149a)) {
            startExtra.f24149a = "";
        }
        startExtra.f24150b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pathList");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                startExtra.f24150b.add((String) jSONArrayOptJSONArray.opt(i7));
            }
        }
        startExtra.f24151c = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dateRangeList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                startExtra.f24151c.add((Long) jSONArrayOptJSONArray2.opt(i9));
            }
        }
        startExtra.f24152d = jSONObject.optInt("networkType");
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        StartExtra startExtra = (StartExtra) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = startExtra.f24149a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "cmd", startExtra.f24149a);
        }
        C3139f.a(jSONObject, "pathList", (List<?>) startExtra.f24150b);
        C3139f.a(jSONObject, "dateRangeList", (List<?>) startExtra.f24151c);
        int i7 = startExtra.f24152d;
        if (i7 != 0) {
            C3139f.a(jSONObject, "networkType", i7);
        }
        return jSONObject;
    }
}
