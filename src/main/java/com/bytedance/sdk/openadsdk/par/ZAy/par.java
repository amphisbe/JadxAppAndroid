package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.pc;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par extends com.bytedance.sdk.component.ZAy.pc<JSONObject, JSONObject> {
    private long JXf;
    private WeakReference<ms> ZAy;
    private hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private HashSet<Integer> f18623pc = new HashSet<>();

    public par(ms msVar, hjQ hjq) {
        this.ZAy = new WeakReference<>(msVar);
        this.ed = hjq;
    }

    public static void ZAy(uLe ule, final ms msVar, final hjQ hjq) {
        ule.ZAy("requestDelayCallback", new pc.ed() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.par.1
            @Override // com.bytedance.sdk.component.ZAy.pc.ed
            public com.bytedance.sdk.component.ZAy.pc ZAy() {
                return new par(msVar, hjq);
            }
        });
    }

    @Override // com.bytedance.sdk.component.ZAy.pc
    public void ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        ms msVar = this.ZAy.get();
        if (msVar != null && jSONObject != null) {
            msVar.ZAy(new com.bytedance.sdk.openadsdk.QgL.ed() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.par.2
                @Override // com.bytedance.sdk.openadsdk.QgL.ed
                public void ZAy(int i7) {
                    par.this.f18623pc.add(Integer.valueOf(i7));
                    if (par.this.f18623pc.size() >= par.this.JXf) {
                        try {
                            par.this.ZAy(new JSONObject());
                            par.this.f18623pc.clear();
                        } catch (Exception e2) {
                            e2.getMessage();
                        }
                    }
                }
            });
            if (jSONObject.optInt("delay", -1) < 0) {
                return;
            }
            this.JXf = r2 / 1000;
            return;
        }
        JXf();
    }
}
