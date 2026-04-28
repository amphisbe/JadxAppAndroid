package com.bytedance.sdk.openadsdk.core.QgL.JXf;

import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static void ZAy(hjQ hjq) {
        if (Ztl.ed(hjq)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void ZAy(hjQ hjq, long j, long j9) {
        if (hjq != null) {
            if (Ztl.JXf(hjq) || Ztl.ed(hjq)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j9);
                } catch (JSONException e2) {
                    VN.ZAy("PlayableEvent", "onSuccess json error", e2);
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void ZAy(hjQ hjq, int i7, String str) {
        if (hjq != null) {
            if (Ztl.JXf(hjq) || Ztl.ed(hjq)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e2) {
                    VN.ZAy("PlayableEvent", "onFail json error", e2);
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
