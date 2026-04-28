package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.pc;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.component.ZAy.pc<JSONObject, JSONObject> {
    private final WeakReference<ms> ZAy;

    public ZAy(ms msVar) {
        this.ZAy = new WeakReference<>(msVar);
    }

    public static void ZAy(uLe ule, final ms msVar) {
        ule.ZAy("getNetworkData", new pc.ed() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.ZAy.1
            @Override // com.bytedance.sdk.component.ZAy.pc.ed
            public com.bytedance.sdk.component.ZAy.pc ZAy() {
                return new ZAy(msVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.ZAy.pc
    public void ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        ms msVar = this.ZAy.get();
        if (msVar == null) {
            JXf();
        } else {
            msVar.ZAy(jSONObject, new com.bytedance.sdk.openadsdk.QgL.pc() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.QgL.pc
                public void ZAy(boolean z3, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z3) {
                            ZAy.this.ZAy(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", ms.ZAy(zAy));
                            ZAy.this.ZAy(jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
