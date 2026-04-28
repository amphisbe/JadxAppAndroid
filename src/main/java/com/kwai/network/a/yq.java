package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class yq implements v7<ObiwanConfig.Task> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig.Task task = (ObiwanConfig.Task) u7Var;
        if (jSONObject == null) {
            return;
        }
        task.f24160a = jSONObject.optString("taskId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(task.f24160a)) {
            task.f24160a = "";
        }
        task.f24161b = jSONObject.optString("extraInfo");
        if (obj.toString().equals(task.f24161b)) {
            task.f24161b = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig.Task task = (ObiwanConfig.Task) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = task.f24160a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "taskId", task.f24160a);
        }
        String str2 = task.f24161b;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "extraInfo", task.f24161b);
        }
        return jSONObject;
    }
}
