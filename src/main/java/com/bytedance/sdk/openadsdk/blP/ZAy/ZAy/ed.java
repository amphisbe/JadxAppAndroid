package com.bytedance.sdk.openadsdk.blP.ZAy.ZAy;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.TH;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttm.player.C;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static boolean ZAy(Context context, String str, hjQ hjq) {
        String strZAy = pOH.ZAy(hjq);
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, strZAy, 1, null);
        Intent intentZAy = ZAy(context, str);
        if (TextUtils.isEmpty(str) || intentZAy == null) {
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, strZAy, -2, hjq.UK().pc());
            return false;
        }
        boolean zPc = pOH.pc(context);
        HashMap mapQ = N.q("url", str);
        if (zPc) {
            pOH.ed edVarZAy = pOH.ZAy(context, intentZAy);
            if (edVarZAy.ed <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentZAy.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, strZAy, -3, jSONObject);
                return false;
            }
            try {
                ZAy(context, hjq, mapQ);
                mapQ.put("matched_count", Integer.valueOf(edVarZAy.ed));
                ComponentName componentName = edVarZAy.ZAy;
                if (componentName != null) {
                    intentZAy.setComponent(componentName);
                }
            } catch (Throwable th) {
                VN.JXf("DeepLinkUtils", th.getMessage());
            }
        }
        try {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, strZAy, "open_url_app", mapQ);
            context.startActivity(intentZAy);
            TH.ZAy().ZAy(mapQ).ZAy(hjq, strZAy);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy("dp_start_act_success", hjq, strZAy, mapQ);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put("intent", intentZAy.toString());
                jSONObject2.put("can_query_install", zPc ? 1 : 0);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, strZAy, -4, jSONObject2);
            return false;
        }
    }

    private static Intent ZAy(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (!(context instanceof Activity)) {
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            return intent;
        } catch (Throwable th) {
            VN.JXf("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void ZAy(Context context, hjQ hjq, Map<String, Object> map) {
        if (hjq != null && hjq.vi() == 0) {
            map.put("auto_click", Boolean.valueOf(!hjq.bzE()));
        }
        map.put("can_query_install", Integer.valueOf(pOH.pc(context) ? 1 : 0));
    }
}
