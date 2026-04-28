package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GEA implements com.bytedance.sdk.openadsdk.oem.ZAy {
    private static boolean JXf;
    private static final GEA ZAy = new GEA();
    private static com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ed;

    public static void ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        com.bytedance.sdk.openadsdk.core.model.uH uHVarBGt = zAy.ed.bGt();
        if (uHVarBGt == null || !uHVarBGt.qQ()) {
            return;
        }
        ed = zAy;
        IPMiBroadcastReceiver iPMiBroadcastReceiverZAy = IPMiBroadcastReceiver.ZAy(zAy.bE);
        if (iPMiBroadcastReceiverZAy != null) {
            iPMiBroadcastReceiverZAy.ZAy(ZAy);
        }
    }

    public static void ed() {
        JXf = true;
    }

    public static void ZAy() {
        if (ed == null) {
            return;
        }
        ed = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverZAy = IPMiBroadcastReceiver.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        if (iPMiBroadcastReceiverZAy != null) {
            iPMiBroadcastReceiverZAy.ZAy();
        }
        JXf = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.ZAy
    public void ZAy(String str, final int i7) {
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = ed;
        if (zAy == null || (hfiVR = zAy.ed.VR()) == null) {
            return;
        }
        String strJXf = hfiVR.JXf();
        if (TextUtils.isEmpty(strJXf) || !strJXf.equals(str)) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.GEA.1
            @Override // java.lang.Runnable
            public void run() {
                int i9;
                if (GEA.ed == null || (i9 = i7) <= 0 || i9 > 5) {
                    return;
                }
                boolean z3 = true;
                boolean z7 = i9 == 1;
                if (GEA.JXf) {
                    GEA.ed.NK.HFI();
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(CampaignEx.JSON_NATIVE_VIDEO_CLICK, GEA.ed.ed, new QgL.ZAy().ZAy(), GEA.ed.ys, true, (Map<String, Object>) map, 1);
                } else {
                    z3 = z7;
                }
                if (z3) {
                    GEA.ZAy();
                }
            }
        });
    }
}
