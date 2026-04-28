package com.bytedance.sdk.openadsdk.cMH;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI;
import com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements JXf {
    private final Map<String, HFI> JXf = new HashMap();
    private final hjQ ZAy;
    private final ed ed;

    private ZAy(ed edVar, hjQ hjq) {
        this.ed = edVar;
        this.ZAy = hjq;
    }

    public static ZAy ZAy(ed edVar, hjQ hjq) {
        return new ZAy(edVar, hjq);
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.JXf
    public void ZAy() {
        this.JXf.clear();
    }

    private hjQ ZAy(JSONObject jSONObject, String str) {
        String strZAy;
        if (jSONObject == null) {
            return null;
        }
        hjQ hjq = new hjQ();
        hjq.ys(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            hjq.Vgq(str);
        }
        if (this.ZAy == null) {
            return hjq;
        }
        String strZAy2 = hjq.VR() != null ? hjq.VR().ZAy() : null;
        if (TextUtils.isEmpty(strZAy2)) {
            return this.ZAy;
        }
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR = this.ZAy.VR();
        if (hfiVR != null && strZAy2.equals(hfiVR.ZAy())) {
            return this.ZAy;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (hfiVR != null) {
            try {
                strZAy = hfiVR.ZAy();
            } catch (JSONException unused) {
            }
        } else {
            strZAy = "null";
        }
        jSONObject2.put("lu", strZAy);
        jSONObject2.put("ju", strZAy2);
        hjQ hjq2 = this.ZAy;
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq2, pOH.ZAy(hjq2), -5, jSONObject2);
        if (hfiVR != null && strZAy2.contains("play.google.com/store") && !strZAy2.contains(Constants.REFERRER)) {
            hjq.VR().ZAy(hfiVR.ZAy());
        }
        return hjq;
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.JXf
    public void ZAy(Context context, JSONObject jSONObject, String str, int i7, boolean z3) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        ZAy(context, ZAy(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i7, z3);
    }

    private void ZAy(Context context, hjQ hjq, JSONObject jSONObject, int i7, boolean z3) {
        if (context == null || hjq == null || hjq.VR() == null || jSONObject == null || this.ed == null || this.JXf.get(hjq.VR().ZAy()) != null) {
            return;
        }
        String strEd = pOH.ed(i7);
        if (TextUtils.isEmpty(strEd)) {
            return;
        }
        this.JXf.put(hjq.VR().ZAy(), ZAy(context, strEd));
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.JXf
    public void ZAy(Context context, JSONObject jSONObject, String str) {
        if (context == null || this.ZAy == null) {
            return;
        }
        qQ.ZAy(context, str).JXf(this.ZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.JXf
    public void ZAy(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        ZAy(ZAy(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void ZAy(hjQ hjq, JSONObject jSONObject) {
        if (this.ed == null || hjq == null || hjq.VR() == null) {
            return;
        }
        String strZAy = hjq.VR().ZAy();
        if (this.JXf.containsKey(strZAy)) {
            this.JXf.remove(strZAy);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "success");
                jSONObject2.put(NotificationCompat.CATEGORY_STATUS, "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.ed.ZAy("app_ad_event", jSONObject2);
            } catch (JSONException e2) {
                VN.JXf("JsAppAdDownloadManager", e2.getMessage());
            }
        }
    }

    private HFI ZAy(Context context, String str) {
        HFI hfiZAy = qQ.ZAy(context, str);
        hfiZAy.ZAy(true);
        return hfiZAy;
    }
}
