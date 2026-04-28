package com.kwai.network.a;

import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class zp implements v7<AllianceSwitchModel> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) u7Var;
        if (jSONObject == null) {
            return;
        }
        allianceSwitchModel.f24162a = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("switches");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                AllianceSwitchModel.SwitchItemWrap switchItemWrap = new AllianceSwitchModel.SwitchItemWrap();
                switchItemWrap.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                allianceSwitchModel.f24162a.add(switchItemWrap);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "switches", (List<?>) allianceSwitchModel.f24162a);
        return jSONObject;
    }
}
