package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.pc;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.sdk.component.ZAy.pc<JSONObject, JSONObject> {
    private final WeakReference<ms> ZAy;

    public ed(ms msVar) {
        this.ZAy = new WeakReference<>(msVar);
    }

    public static void ZAy(uLe ule, final ms msVar) {
        ule.ZAy("interstitial_webview_close", new pc.ed() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.ed.1
            @Override // com.bytedance.sdk.component.ZAy.pc.ed
            public com.bytedance.sdk.component.ZAy.pc ZAy() {
                return new ed(msVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.ZAy.pc
    public void ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        com.bytedance.sdk.openadsdk.core.JEb.ed().uLe();
        ms msVar = this.ZAy.get();
        if (msVar == null) {
            JXf();
        } else {
            msVar.CjQ();
        }
    }
}
