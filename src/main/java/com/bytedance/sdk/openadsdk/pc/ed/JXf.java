package com.bytedance.sdk.openadsdk.pc.ed;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JXf implements ed {
    ed ZAy;

    @Override // com.bytedance.sdk.openadsdk.pc.ed.ed
    public void ZAy(JSONObject jSONObject, long j) throws JSONException {
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ZAy(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
