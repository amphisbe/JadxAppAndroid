package com.kwai.network.a;

import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.MonitorConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sq implements v7<MonitorConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        MonitorConfig monitorConfig = (MonitorConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        BlockConfig blockConfig = new BlockConfig();
        monitorConfig.f24019a = blockConfig;
        blockConfig.parseJson(jSONObject.optJSONObject("blockConfig"));
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        MonitorConfig monitorConfig = (MonitorConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "blockConfig", (u7) monitorConfig.f24019a);
        return jSONObject;
    }
}
