package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    public static void ZAy(Context context, boolean z3, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, int i7, WebView webView, com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        String strOptString3 = jSONObject.optString(CampaignEx.JSON_KEY_TITLE, "");
        boolean z7 = false;
        boolean z10 = jSONObject.optInt("only_loading", 0) == 1;
        try {
            jSONObject.put("is_activity", z3);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, 1, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt == 0) {
            if (webView != null) {
                webView.loadUrl(strOptString);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, -1, (JSONObject) null);
            }
        } else if (iOptInt == 1 || iOptInt == 8) {
            com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar = new com.bytedance.sdk.openadsdk.GEA.ZAy.ed();
            edVar.ZAy(ed.ZAy.ed);
            edVar.ZAy(hjq);
            edVar.ed(str);
            edVar.ZAy(-1);
            edVar.ZAy(false);
            edVar.ed(hjq.Ds());
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVar);
            com.bytedance.sdk.openadsdk.utils.lw.ZAy(context, strOptString, hjq, ed.ZAy.ed);
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    blP blp = new blP(hjq);
                    blp.ZAy(strOptString3);
                    blp.ZAy(z10);
                    SEt.ZAy(context, strOptString, hjq, i7, str, false, blp);
                }
                if (ysVar == null && z7) {
                    ysVar.ZAy();
                    return;
                }
            }
            if (!com.bytedance.sdk.openadsdk.utils.lw.ed(context, strOptString, hjq, str)) {
                com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar2 = new com.bytedance.sdk.openadsdk.GEA.ZAy.ed();
                edVar2.ZAy(ed.ZAy.ed);
                edVar2.ZAy(hjq);
                edVar2.ed(str);
                edVar2.ZAy(-1);
                edVar2.ZAy(false);
                edVar2.ed(hjq.Ds());
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVar2);
                HashMap map = new HashMap();
                map.put("deeplink_url", strOptString);
                map.put("fallback_url", strOptString2);
                map.put("jsb_deeplink", 1);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_fallback_url", map);
                com.bytedance.sdk.openadsdk.utils.lw.ZAy(context, strOptString2, hjq, ed.ZAy.ed);
            }
        }
        z7 = true;
        if (ysVar == null) {
        }
    }
}
