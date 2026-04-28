package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.multipro.ed.ZAy;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttm.player.C;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SEt {
    private static boolean ZAy = false;

    public static void ZAy(boolean z3) {
        ZAy = z3;
    }

    private static com.bytedance.sdk.openadsdk.GEA.ZAy.ed ZAy(int i7, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar = new com.bytedance.sdk.openadsdk.GEA.ZAy.ed();
        edVar.ZAy(ed.ZAy.ZAy);
        edVar.ZAy(hjq);
        edVar.ed(pOH.ZAy(hjq));
        edVar.ZAy(i7);
        edVar.ZAy(false);
        edVar.ed(hjq.Ds());
        return edVar;
    }

    public static boolean ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy, String str, com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi, boolean z3, int i9) {
        String strZAy;
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(-1, hjq));
        if (context != null && hjq != null && i7 != -1) {
            com.bytedance.sdk.openadsdk.core.model.TH thUK = hjq.UK();
            HashMap map = new HashMap();
            if (hjq.vi() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i9 >= 11));
            }
            if (i9 != 0 && hjq.EuA()) {
                map.put("dsp_click_type", Integer.valueOf(i9));
            }
            if (thUK != null && !TextUtils.isEmpty(thUK.ZAy())) {
                if (ZAy(context, hjq, i7, str, z3, map)) {
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(2, hjq));
                    com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                    return true;
                }
                if (thUK.JXf() != 2 || hjq.GZ() == 5 || hjq.GZ() == 15) {
                    if (thUK.JXf() == 1 && !TextUtils.isEmpty(thUK.ed())) {
                        strZAy = thUK.ed();
                    } else {
                        strZAy = ZAy(hjq);
                    }
                } else if (hfi != null) {
                    if (!hfi.ZAy(hjq)) {
                        if (hfi.pc(hjq)) {
                            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(3, hjq));
                            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                            return true;
                        }
                        strZAy = ZAy(thUK, hjq);
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(3, hjq));
                    } else {
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(3, hjq));
                        com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                        return true;
                    }
                } else {
                    strZAy = ZAy(thUK, hjq);
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_fallback_url", map);
            } else {
                strZAy = ZAy(hjq);
            }
            String str2 = strZAy;
            if (hjq.vi() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(4, hjq));
                boolean zZAy = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc.ZAy(context, str2, strSubstring, str, hjq);
                if (zZAy) {
                    com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                }
                return zZAy;
            }
            boolean zZAy2 = ZAy(context, hjq, i7, pAGNativeAd, zAy, str, z3, str2);
            if (zZAy2) {
                com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
            }
            return zZAy2;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(1, hjq));
        return false;
    }

    private static String ZAy(com.bytedance.sdk.openadsdk.core.model.TH th, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (!TextUtils.isEmpty(th.ed())) {
            return th.ed();
        }
        return ZAy(hjq);
    }

    private static String ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq.EuA() && hjq.RaE() != null) {
            return hjq.RaE().JEb();
        }
        return hjq.qOE();
    }

    public static boolean ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, String str, boolean z3, Map<String, Object> map) {
        if (hjq == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.TH thUK = hjq.UK();
        if (thUK != null && !TextUtils.isEmpty(thUK.ZAy())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String strZAy = thUK.ZAy();
            if (com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy()) {
                return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy(context, strZAy, hjq, i7, map2, z3);
            }
            Uri uri = Uri.parse(strZAy);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (pOH.pc(context)) {
                pOH.ed edVarZAy = pOH.ZAy(context, intent);
                if (edVarZAy.ed > 0) {
                    if (uLe.pc().CjQ()) {
                        pOH.ZAy(hjq, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(C.ENCODING_PCM_MU_LAW);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(edVarZAy.ed));
                    map2.put("url", strZAy);
                    ComponentName componentName = edVarZAy.ZAy;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_url_app", map2);
                    try {
                        context.startActivity(intent);
                        com.bytedance.sdk.openadsdk.pc.TH.ZAy().ZAy(map2).ZAy(hjq, str);
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy("dp_start_act_success", hjq, str, map2);
                        return true;
                    } catch (Exception e2) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", e2.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        pc.ZAy(hjq, str, -4, jSONObject);
                        if (!uLe.pc().CjQ()) {
                            ZAy(context, hjq.qOE(), hjq, i7, str, z3);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                pc.ZAy(hjq, str, -3, jSONObject2);
            } else {
                try {
                    if (uLe.pc().CjQ()) {
                        pOH.ZAy(hjq, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(C.ENCODING_PCM_MU_LAW);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str, "open_url_app", map2);
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.pc.TH.ZAy().ZAy(map2).ZAy(hjq, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        pc.ZAy(hjq, str, thUK == null ? -1 : -2, thUK != null ? thUK.pc() : null);
        return false;
    }

    public static boolean ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy, String str, boolean z3, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.Ztl.ed(hjq)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(5, hjq));
            return false;
        }
        int iDs = hjq.Ds();
        if (iDs != 2 && iDs != 8) {
            com.bytedance.sdk.component.utils.ed.ZAy(context, ZAy(context, str2, hjq, i7, pAGNativeAd, zAy, str, z3), null);
            ZAy = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.lw.ZAy(context, str2, hjq, ed.ZAy.ZAy);
    }

    public static void ZAy(Context context, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, String str2, boolean z3) {
        com.bytedance.sdk.component.utils.ed.ZAy(context, ZAy(context, str, hjq, i7, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.JXf.ZAy) null, str2, z3), null);
    }

    public static void ZAy(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, final String str2, boolean z3, blP blp) {
        com.bytedance.sdk.component.utils.ed.ZAy(context, ZAy(context, str, hjq, i7, null, null, str2, z3, true, blp), new ed.InterfaceC0090ed() { // from class: com.bytedance.sdk.openadsdk.core.SEt.1
            @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
            public void ZAy() {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, 3, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
            public void ZAy(Throwable th) {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, -2, (JSONObject) null);
            }
        });
    }

    private static Intent ZAy(Context context, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy, String str2, boolean z3) {
        return ZAy(context, str, hjq, i7, pAGNativeAd, zAy, str2, z3, false, null);
    }

    public static boolean ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, int i7, int i9) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i9);
            com.bytedance.sdk.openadsdk.pc.JXf.CjQ(hjq, str, jSONObject);
            Intent intentZAy = ZAy(context, hjq, str, i7);
            if (intentZAy == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.ed.ZAy(context, intentZAy, null, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, int i7) {
        if (context == null || hjq == null || !com.bytedance.sdk.openadsdk.core.model.Ztl.ed(hjq)) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String strQgL = com.bytedance.sdk.openadsdk.core.model.Ztl.QgL(hjq);
        if (!TextUtils.isEmpty(strQgL)) {
            if (strQgL.contains("?")) {
                strQgL = strQgL.concat("&orientation=portrait");
            } else {
                strQgL = strQgL.concat("?orientation=portrait");
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            intent.putExtra("url", strQgL);
            intent.putExtra("event_tag", str);
            intent.putExtra("source", i7);
            intent.putExtra("gecko_id", hjq.HhT());
            intent.putExtra("web_title", hjq.BVN());
            intent.putExtra("adid", hjq.dsM());
            intent.putExtra("log_extra", hjq.ae());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, hjq.Hfu().toString());
        } else {
            hjq.ys(strQgL);
            hjq.HFI(str);
            hjq.ed(i7);
            intent.putExtra("meta_index", uH.ZAy().ZAy(hjq));
        }
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent ZAy(Context context, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy, String str2, boolean z3, boolean z7, blP blp) {
        Intent intent;
        if (!z7 && com.bytedance.sdk.openadsdk.core.model.Ztl.ed(hjq) && (pAGNativeAd != 0 || zAy != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            boolean zZAy = ZAy(hjq, z3);
            intent.putExtra("ad_pending_download", zZAy);
            String strQgL = com.bytedance.sdk.openadsdk.core.model.Ztl.QgL(hjq);
            if (!TextUtils.isEmpty(strQgL)) {
                if (strQgL.contains("?")) {
                    str = strQgL.concat("&orientation=portrait");
                } else {
                    str = strQgL.concat("?orientation=portrait");
                }
            }
            hjq.ed(zZAy);
        } else if (!z7 && hjq.Ds() == 3 && ((hjq.iXK() == 2 || (hjq.iXK() == 1 && ZAy)) && !hjq.Ua())) {
            intent = new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTLandingPageActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(C.ENCODING_PCM_MU_LAW);
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            intent.putExtra("url", str);
            intent.putExtra("event_tag", str2);
            intent.putExtra("source", i7);
            intent.putExtra("gecko_id", hjq.HhT());
            if (!z7 || blp == null) {
                intent.putExtra("web_title", hjq.BVN());
            } else {
                intent.putExtra("web_title", blp.ed());
                intent.putExtra("only_loading", blp.ZAy());
            }
            intent.putExtra("adid", hjq.dsM());
            intent.putExtra("log_extra", hjq.ae());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, hjq.Hfu().toString());
        } else {
            if (z7 && blp != null) {
                hjq.VN(blp.ed());
                hjq.ZAy(blp.ZAy());
            }
            hjq.ys(str);
            hjq.HFI(str2);
            hjq.ed(i7);
            intent.putExtra("meta_index", uH.ZAy().ZAy(hjq));
        }
        if (hjq.GZ() == 5 || hjq.GZ() == 15 || hjq.GZ() == 50) {
            com.bytedance.sdk.openadsdk.multipro.ed.ZAy zAyJXf = null;
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof ZAy.InterfaceC0143ZAy) {
                    zAyJXf = ((ZAy.InterfaceC0143ZAy) pAGNativeAd).HFI();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.ed) {
                    zAyJXf = ((com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.ed) pAGNativeAd).ed();
                }
                if (zAyJXf != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, zAyJXf.ZAy().toString());
                }
            }
            if (zAy != null && zAy.ed() && (zAyJXf = zAy.JXf()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, zAyJXf.ZAy().toString());
            }
            if (zAyJXf != null) {
                intent.putExtra("video_is_auto_play", zAyJXf.f18619pc);
                if (com.bytedance.sdk.component.utils.GEA.pc()) {
                    zAyJXf.ZAy().toString();
                }
            }
        }
        return intent;
    }

    private static boolean ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, boolean z3) {
        if (z3 && hjq != null && hjq.Ds() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.Ztl.ed(hjq);
        }
        return false;
    }
}
