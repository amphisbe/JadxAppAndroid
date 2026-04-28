package com.bytedance.sdk.openadsdk.core.CjQ;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    public static void ZAy(String str, int i7, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.CjQ.ZAy(i7);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            hjQ.ZAy zAyTw = hjq.Tw();
            if (zAyTw != null) {
                jSONObject.put("tpl_id", zAyTw.pc());
                if ("Web".equals(str)) {
                    if (zAyTw.QgL()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (hjq.DE() != null) {
                jSONObject.put("tpl_id", hjq.DE().ZAy());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy(ZAy(str3)).JXf(str4).ys(hjq != null ? hjq.Ud() : "").ed(i7).ed(jSONObject.toString()).HFI(str2));
    }

    private static int ZAy(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
