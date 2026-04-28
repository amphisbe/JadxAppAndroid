package com.bytedance.sdk.openadsdk.core.qQ;

import com.bytedance.sdk.component.qQ.ed.pc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public static void ZAy(String str, long j) {
        JSONObject jSONObjectEd = ed(str, j);
        pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
        pcVarEd.ed(pOH.pc("/api/ad/union/sdk/stats/"));
        pcVarEd.pc(jSONObjectEd.toString());
        pcVarEd.ZAy(6);
        pcVarEd.ZAy("uploadFrequentEvent");
        pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.qQ.JXf.1
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                iOException.getMessage();
                if (jXf != null) {
                    nZD.ZAy(jXf.pc());
                }
            }
        });
    }

    private static JSONObject ed(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(CampaignEx.JSON_KEY_TIMESTAMP, j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
