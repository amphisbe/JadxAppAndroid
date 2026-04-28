package com.bytedance.sdk.openadsdk.core.JEb;

import Z1.a;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.ys;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static boolean ZAy = false;

    public static String HFI() {
        if (uLe.pc().bE()) {
            return ed.ed().pc();
        }
        return null;
    }

    public static String JXf() {
        return uLe.pc().bE() ? ed.ed().ys() : "";
    }

    public static void ZAy() {
        if (!ZAy && uLe.pc().bE()) {
            ed.ed();
            ZAy = ed.ed().JXf();
        }
    }

    public static void ed(String str) {
        if (TextUtils.isEmpty(str) || !uLe.pc().bE()) {
            return;
        }
        ed.ed().ed(str);
    }

    public static long pc() {
        if (uLe.pc().bE()) {
            return ed.ed().HFI();
        }
        return 0L;
    }

    public static int ys() {
        if (uLe.pc().bE()) {
            return ed.ed().qQ();
        }
        return 6;
    }

    public static void ed() {
        if (uLe.pc().bE()) {
            ed.ed().ZAy();
        }
    }

    public static void ZAy(String str) {
        if (uLe.pc().bE()) {
            ed.ed().ZAy(str);
        }
    }

    public static void ZAy(hjQ hjq, String str) {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        Object obj;
        if (uLe.pc().bE()) {
            HashMap mapR = a.r("ad_sdk_version", BuildConfig.VERSION_NAME, "au_show", str);
            if (hjq != null) {
                String strUd = hjq.Ud();
                boolean zIsEmpty = TextUtils.isEmpty(strUd);
                String strOptString = PerfUtils.NATIVE_SECURITY_SESSION_ID;
                if (!zIsEmpty) {
                    mapR.put("request_id", strUd);
                } else {
                    mapR.put("request_id", PerfUtils.NATIVE_SECURITY_SESSION_ID);
                }
                try {
                    long j = -1;
                    if (hjq.Dte() != null) {
                        jOptLong = hjq.Dte().optLong("ad_id", -1L);
                        jOptLong2 = hjq.Dte().optLong("rit", -1L);
                        jOptLong3 = hjq.Dte().optLong("ad_slot_type", -1L);
                        strOptString = hjq.Dte().optString("ad_type", PerfUtils.NATIVE_SECURITY_SESSION_ID);
                    } else {
                        jOptLong = -1;
                        jOptLong2 = -1;
                        jOptLong3 = -1;
                    }
                    mapR.put("ad_id", Long.valueOf(jOptLong));
                    mapR.put("rit", Long.valueOf(jOptLong2));
                    mapR.put("ad_slot_type", Long.valueOf(jOptLong3));
                    mapR.put("ad_type", strOptString);
                    Map<String, Object> mapOS = hjq.oS();
                    if (mapOS != null && (obj = mapOS.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j = Long.parseLong(obj.toString());
                    }
                    mapR.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j));
                    ed.ed().ZAy(PglSSManager.REPORT_SCENE_ADSHOW, mapR);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> ZAy(String str, String str2) {
        if (uLe.pc().bE()) {
            return ed.ed().ZAy(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void ZAy(MotionEvent motionEvent) {
        if (uLe.pc().bE()) {
            ed.ed().ZAy(motionEvent);
        }
    }

    public static void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (uLe.pc().bE()) {
                ZAy();
                if (ys() == 0) {
                    jSONObject.put("sec_did", ed.ed().pc());
                    String strZAy = ys.ZAy(jSONObject.toString());
                    Map<String, String> mapZAy = ed.ed().ZAy("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", strZAy != null ? strZAy.getBytes() : new byte[0]);
                    if (mapZAy != null && mapZAy.size() > 0) {
                        for (String str : mapZAy.keySet()) {
                            jSONObject.put(str, mapZAy.get(str));
                        }
                        jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                        jSONObject.put("pangle_m", strZAy);
                    } else {
                        jSONObject.put("pglx", PerfUtils.ERRORCODE_ID);
                    }
                    jSONObject.put("ec", ed.ed().HFI());
                    return;
                }
                jSONObject.put("pglx", String.valueOf(ys()));
                return;
            }
            jSONObject.put("pglx", "6");
        } catch (Throwable th) {
            VN.JXf("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", "7");
            } catch (JSONException unused) {
            }
        }
    }
}
