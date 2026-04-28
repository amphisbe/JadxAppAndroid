package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private final ms ZAy;

    public pc(ms msVar) {
        this.ZAy = msVar;
    }

    public static void ZAy(uLe ule, ms msVar) {
        ule.ZAy("expressAdViewStartZoom", new pc(msVar));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        this.ZAy.pc(jSONObject);
        return null;
    }
}
