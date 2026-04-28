package com.kwai.network.a;

import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xq implements v7<AllianceSwitchModel.SwitchItemWrap> {
    @Override // com.kwai.network.a.v7
    public void a(AllianceSwitchModel.SwitchItemWrap switchItemWrap, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        switchItemWrap.f24168a = jSONObject.optString("biz");
        if (JSONObject.NULL.toString().equals(switchItemWrap.f24168a)) {
            switchItemWrap.f24168a = "";
        }
        switchItemWrap.f24169b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                AllianceSwitchModel.SwitchItemModel switchItemModel = new AllianceSwitchModel.SwitchItemModel();
                switchItemModel.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                switchItemWrap.f24169b.add(switchItemModel);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(AllianceSwitchModel.SwitchItemWrap switchItemWrap, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = switchItemWrap.f24168a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "biz", switchItemWrap.f24168a);
        }
        C3139f.a(jSONObject, "values", (List<?>) switchItemWrap.f24169b);
        return jSONObject;
    }
}
