package com.bytedance.sdk.openadsdk.par.ZAy;

import android.view.ViewGroup;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uBq;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private ms JXf;
    private com.bytedance.sdk.component.JEb.HFI ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private hjQ f18622pc;

    public GEA(com.bytedance.sdk.component.JEb.HFI hfi, String str, ms msVar, hjQ hjq) {
        this.ZAy = hfi;
        this.ed = str;
        this.JXf = msVar;
        this.f18622pc = hjq;
    }

    public static void ZAy(uLe ule, com.bytedance.sdk.component.JEb.HFI hfi, ms msVar, hjQ hjq) {
        ule.ZAy("closeWebview", new GEA(hfi, "closeWebview", msVar, hjq));
        ule.ZAy("makeVisible", new GEA(hfi, "makeVisible", msVar, hjq));
        ule.ZAy("getCurrentVisibleState", new GEA(hfi, "getCurrentVisibleState", msVar, hjq));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        JSONObject jSONObject2;
        jSONObject2 = new JSONObject();
        String str = this.ed;
        str.getClass();
        switch (str) {
            case "getCurrentVisibleState":
                hjQ hjq = this.f18622pc;
                if (hjq != null) {
                    jSONObject2.put("visibleState", !uBq.ZAy(this.ZAy, 20, hjq.uyq(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.GEA.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (GEA.this.ZAy != null) {
                            GEA.this.ZAy.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) GEA.this.ZAy.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(GEA.this.ZAy);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.ZAy != null) {
                    jSONObject2.put("success", true);
                    Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.par.ZAy.GEA.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GEA.this.ZAy != null) {
                                GEA.this.ZAy.setVisibility(0);
                            }
                        }
                    });
                } else {
                    jSONObject2.put("success", false);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
