package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.JEb.HFI> ZAy;

    public cMH(com.bytedance.sdk.component.JEb.HFI hfi) {
        this.ZAy = new WeakReference<>(hfi);
    }

    public static void ZAy(uLe ule, com.bytedance.sdk.component.JEb.HFI hfi) {
        ule.ZAy("preventTouchEvent", new cMH(hfi));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.JEb.HFI hfi2 = this.ZAy.get();
            if (hfi2 != null) {
                hfi2.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
