package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tq implements v7<ObiwanConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig obiwanConfig = (ObiwanConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        ObiwanConfig.LogConfig logConfig = new ObiwanConfig.LogConfig();
        obiwanConfig.f24153a = logConfig;
        logConfig.parseJson(jSONObject.optJSONObject("config"));
        obiwanConfig.f24154b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("taskList");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                ObiwanConfig.Task task = new ObiwanConfig.Task();
                task.parseJson(jSONArrayOptJSONArray.optJSONObject(i7));
                obiwanConfig.f24154b.add(task);
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        ObiwanConfig obiwanConfig = (ObiwanConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "config", (u7) obiwanConfig.f24153a);
        C3139f.a(jSONObject, "taskList", (List<?>) obiwanConfig.f24154b);
        return jSONObject;
    }
}
