package com.kwai.network.a;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wq implements v7<AllianceSwitchModel.SwitchItemModel> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        AllianceSwitchModel.SwitchItemModel switchItemModel = (AllianceSwitchModel.SwitchItemModel) u7Var;
        if (jSONObject == null) {
            return;
        }
        switchItemModel.f24163a = jSONObject.optString("key");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(switchItemModel.f24163a)) {
            switchItemModel.f24163a = "";
        }
        switchItemModel.f24164b = jSONObject.optInt("policy");
        switchItemModel.f24165c = jSONObject.optString("ver");
        if (obj.toString().equals(switchItemModel.f24165c)) {
            switchItemModel.f24165c = "";
        }
        switchItemModel.f24166d = jSONObject.opt(AppMeasurementSdk.ConditionalUserProperty.VALUE);
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        AllianceSwitchModel.SwitchItemModel switchItemModel = (AllianceSwitchModel.SwitchItemModel) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = switchItemModel.f24163a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "key", switchItemModel.f24163a);
        }
        int i7 = switchItemModel.f24164b;
        if (i7 != 0) {
            C3139f.a(jSONObject, "policy", i7);
        }
        String str2 = switchItemModel.f24165c;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "ver", switchItemModel.f24165c);
        }
        Object obj = switchItemModel.f24166d;
        if (obj != null) {
            C3139f.a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.VALUE, obj);
        }
        return jSONObject;
    }
}
