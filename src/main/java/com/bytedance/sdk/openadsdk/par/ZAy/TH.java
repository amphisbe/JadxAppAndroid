package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TH extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private ms ZAy;

    public TH(ms msVar) {
        this.ZAy = msVar;
    }

    public static void ZAy(uLe ule, ms msVar) {
        ule.ZAy("sendLogV3", new TH(msVar));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        this.ZAy.par(jSONObject);
        return null;
    }
}
