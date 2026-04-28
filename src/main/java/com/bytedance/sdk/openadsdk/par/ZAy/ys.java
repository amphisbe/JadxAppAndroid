package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private JSONObject ZAy;

    public ys(JSONObject jSONObject) {
        this.ZAy = jSONObject;
    }

    public static void ZAy(uLe ule, JSONObject jSONObject) {
        ule.ZAy("getData", new ys(jSONObject));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        return com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(this.ZAy, jSONObject);
    }
}
