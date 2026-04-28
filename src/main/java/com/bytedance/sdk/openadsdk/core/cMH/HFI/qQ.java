package com.bytedance.sdk.openadsdk.core.cMH.HFI;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    public void ZAy(String str, hjQ hjq, String str2, Map<String, String> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                String str3 = map.get("label");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String strAe = hjq.ae();
                if (!"sendLogExtra".equals(str) || TextUtils.isEmpty(strAe)) {
                    jSONObject.put("log_extra", strAe);
                } else {
                    JSONObject jSONObject2 = new JSONObject(strAe);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!"label".equals(entry.getKey())) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("log_extra", jSONObject2.toString());
                }
                JSONObject jSONObject3 = new JSONObject();
                if ("sendAdExtra".equals(str)) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (!"label".equals(entry2.getKey())) {
                            jSONObject3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                jSONObject.put("ad_extra_data", jSONObject3.toString());
                jSONObject.putOpt("ua_policy", Integer.valueOf(hjq.ocr()));
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, "app_union", str2, str3, Long.parseLong(hjq.dsM()), 0L, jSONObject, VN.ys(hjq));
            } catch (Throwable unused) {
            }
        }
    }
}
