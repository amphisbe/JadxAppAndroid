package com.bytedance.sdk.openadsdk.component.ZAy;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ;
import com.bytedance.sdk.openadsdk.core.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.CjQ.JEb;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static ZAy ZAy(hjQ hjq, Activity activity, com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy) {
        ZAy zAy2 = new ZAy(activity.getApplicationContext(), hjq, "open_ad", 4, zAy);
        zAy2.ZAy(activity.findViewById(R.id.content));
        zAy2.ed(activity.findViewById(520093713));
        ZAy(activity.getApplicationContext(), hjq, zAy2);
        ZAy(zAy2, hjq);
        return zAy2;
    }

    public static CjQ ed(hjQ hjq, Activity activity, final com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy, com.bytedance.sdk.openadsdk.component.JEb.ed edVar) {
        CjQ cjQ = new CjQ(activity.getApplicationContext(), hjq, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.ZAy.ed.2
            @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(zAy.JXf()));
                ZAy(map);
                super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
            }
        };
        cjQ.ZAy((View) edVar);
        ZAy(activity.getApplicationContext(), hjq, cjQ);
        ZAy(cjQ, hjq);
        return cjQ;
    }

    public static JEb ZAy(hjQ hjq, Activity activity, final com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy, com.bytedance.sdk.openadsdk.component.JEb.ed edVar) {
        JEb jEb = new JEb(activity, hjq, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.ZAy.ed.1
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(zAy.JXf()));
                ZAy(map);
                super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
            }
        };
        jEb.ZAy(edVar);
        ZAy(activity.getApplicationContext(), hjq, jEb);
        ZAy(jEb, hjq);
        return jEb;
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.ed.ed edVar, hjQ hjq) {
        HashMap map = new HashMap();
        map.put("click_area", Integer.valueOf(hjq.RW()));
        map.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(Ztl.JXf(hjq) ? 3 : 1));
        edVar.ZAy(map);
    }

    private static void ZAy(Context context, hjQ hjq, com.bytedance.sdk.openadsdk.core.ed.ed edVar) {
        if (hjq == null || hjq.Ds() != 4) {
            return;
        }
        edVar.ZAy(qQ.ZAy(context, "open_ad"));
    }
}
