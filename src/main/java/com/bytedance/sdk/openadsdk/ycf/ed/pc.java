package com.bytedance.sdk.openadsdk.ycf.ed;

import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pc {
    public static void ZAy(final hjQ hjq, final ZAy zAy, final ys.ZAy zAy2) {
        hjq.YK();
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("mrc_report") { // from class: com.bytedance.sdk.openadsdk.ycf.ed.pc.1
            @Override // java.lang.Runnable
            public void run() {
                if (hjq.IN()) {
                    if (hjq.RU()) {
                        com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(hjq.CyS(), new JXf.ed("show_urls", hjq));
                    } else {
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq);
                    }
                }
                String strZAy = pOH.ZAy(hjq);
                JSONObject jSONObject = new JSONObject();
                ZAy zAy3 = zAy;
                if (zAy3 != null) {
                    try {
                        jSONObject.put("root_view", ZAy.ZAy(zAy3));
                        ys.ZAy zAy4 = zAy2;
                        if (zAy4 != null) {
                            int i7 = zAy4.ZAy;
                            if (i7 != -1) {
                                jSONObject.put("dynamic_show_type", i7);
                            }
                            int i9 = zAy2.ed;
                            if (i9 != -1) {
                                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(i9 + 1, jSONObject);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, strZAy, "mrc_show", jSONObject);
            }
        });
    }
}
