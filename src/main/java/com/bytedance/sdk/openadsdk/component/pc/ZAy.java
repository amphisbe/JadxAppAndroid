package com.bytedance.sdk.openadsdk.component.pc;

import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.GEA.JXf;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.GEA.ed;
import com.bytedance.sdk.openadsdk.core.model.RMZ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.OB;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static void ZAy(final int i7, final int i9) {
        JXf.ZAy("openad_load_ad_timeout", false, new ed() { // from class: com.bytedance.sdk.openadsdk.component.pc.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i7);
                jSONObject.put("user_timeout_time", i9);
                return pc.ed().ZAy("openad_load_ad_timeout").ed(jSONObject.toString());
            }
        });
    }

    public static void ed(hjQ hjq) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e2) {
            VN.ZAy("TTAppOpenAdReport", "reportCacheLoss json error", e2);
        }
        com.bytedance.sdk.openadsdk.pc.JXf.pc(hjq, "cache_loss", jSONObject);
    }

    public static void ZAy(hjQ hjq, int i7, int i9, float f5) {
        JSONObject jSONObject = new JSONObject();
        try {
            ZAy(jSONObject, hjq);
            jSONObject.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f5);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(jSONObject, i9, i7);
        } catch (JSONException e2) {
            VN.ZAy("TTAppOpenAdReport", "reportSkip json error", e2);
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "skip", i7, jSONObject);
    }

    public static void ed(hjQ hjq, long j, boolean z3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", hjq.JA().ys());
            jSONObject.put("video_duration", hjq.JA().HFI());
            jSONObject.put("order", z3 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "download_video_duration", j, jSONObject);
    }

    public static void ZAy(hjQ hjq, long j, float f5, boolean z3) {
        JSONObject jSONObject = new JSONObject();
        try {
            ZAy(jSONObject, hjq);
            jSONObject.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
            if (z3) {
                double d9 = f5;
                jSONObject.put("video_duration", d9);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d9));
            } else {
                jSONObject.put("image_duration", f5);
            }
        } catch (JSONException e2) {
            VN.ZAy("TTAppOpenAdReport", "reportDestroy json error", e2);
        }
        com.bytedance.sdk.openadsdk.pc.JXf.pc(hjq, "destroy", jSONObject);
    }

    public static void ZAy(hjQ hjq) {
        com.bytedance.sdk.openadsdk.pc.JXf.pc(hjq, "cache_expire", (JSONObject) null);
    }

    public static void ZAy(hjQ hjq, long j, boolean z3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z3 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "download_image_duration", j, jSONObject);
    }

    public static void ZAy(hjQ hjq, int i7, RMZ rmz) {
        JSONObject jSONObject = new JSONObject();
        long jHFI = 0;
        try {
            jSONObject.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i7);
            if (rmz != null) {
                rmz.ed(OB.ed());
                ZAy(jSONObject, hjq);
                jSONObject.put("client_start_time", rmz.ed());
                jSONObject.put("sever_time", rmz.pc());
                jSONObject.put("network_time", rmz.JXf());
                jSONObject.put("client_end_time", rmz.ys());
                jSONObject.put("download_resource_duration", rmz.qQ());
                jSONObject.put("resource_source", rmz.CjQ());
                jSONObject.put("is_bidding", rmz.ZAy ? 1 : 0);
                if (rmz.ZAy) {
                    jSONObject.put("load_wait_time", rmz.ed);
                }
                jHFI = rmz.HFI();
            }
        } catch (JSONException e2) {
            VN.ZAy("TTAppOpenAdReport", "reportLoadNetDuration json error", e2);
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "load_net_duration", jHFI, jSONObject);
    }

    public static void ZAy(hjQ hjq, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            ZAy(jSONObject, hjq);
            jSONObject.put("openad_creative_type", hjQ.ys(hjq) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            VN.JXf("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "load_cache_duration", j, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ZAy(org.json.JSONObject r1, com.bytedance.sdk.openadsdk.core.model.hjQ r2) {
        /*
            java.lang.String r0 = "is_icon_only"
            if (r2 == 0) goto Le
            boolean r2 = r2.zJF()     // Catch: org.json.JSONException -> Lc
            if (r2 == 0) goto Le
            r2 = 1
            goto Lf
        Lc:
            r1 = move-exception
            goto L13
        Le:
            r2 = 0
        Lf:
            r1.put(r0, r2)     // Catch: org.json.JSONException -> Lc
            return
        L13:
            java.lang.String r2 = "TTAppOpenAdReport"
            java.lang.String r1 = r1.getMessage()
            com.bytedance.sdk.component.utils.VN.JXf(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(org.json.JSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ):void");
    }
}
