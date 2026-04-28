package com.bytedance.sdk.openadsdk.blP.ZAy.ZAy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.TH;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttm.player.C;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends pc {
    public ZAy(Context context, String str) {
        super(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc, com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public boolean ZAy(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR;
        HashMap map;
        if (hjq == null || (hfiVR = hjq.VR()) == null) {
            return false;
        }
        if (hjq.vi() == 0) {
            map = new HashMap();
            map.put("dpl_probability_jump", Boolean.valueOf(this.f18380pc >= 11));
        } else {
            map = null;
        }
        return ZAy(hjq, hfiVR.JXf(), ZAy(), this.ZAy, map);
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc
    public boolean ed(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, 1, null);
        if (hjq.UK() != null) {
            HashMap map = new HashMap();
            if (hjq.vi() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(this.f18380pc >= 11));
            }
            if (ZAy(hjq.UK().ZAy(), ZAy(), this.ZAy, hjq, map)) {
                return true;
            }
            if (!this.ed || this.JXf.get()) {
                this.ed = true;
                ZAy(hjq, map);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ZAy, "open_fallback_url", map);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, -1, null);
        }
        return false;
    }

    public static boolean ZAy(hjQ hjq, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentZAy;
        if (hjq != null && hjq.Qy() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentZAy = pOH.ZAy(context, str)) == null) {
                return false;
            }
            intentZAy.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentZAy.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            context.startActivity(intentZAy);
            if (map == null) {
                map = new HashMap<>();
            }
            ZAy(hjq, map);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void ZAy(hjQ hjq, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (hjq != null && hjq.vi() == 0) {
            map.put("auto_click", Boolean.valueOf(!hjq.bzE()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean ZAy(String str, Context context, String str2, hjQ hjq, Map<String, Object> map) {
        Intent intent = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(uri);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(C.ENCODING_PCM_MU_LAW);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                ZAy(hjq, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, "open_url_app", map);
                context.startActivity(intent2);
                TH.ZAy().ZAy(map).ZAy(hjq, str2);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy("dp_start_act_success", hjq, str2, map);
                return true;
            } catch (Throwable th2) {
                th = th2;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("exception", th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, str2, -2, null);
        return false;
    }
}
