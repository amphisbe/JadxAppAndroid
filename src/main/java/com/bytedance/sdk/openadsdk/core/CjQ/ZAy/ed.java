package com.bytedance.sdk.openadsdk.core.CjQ.ZAy;

import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.blP;
import com.bytedance.sdk.openadsdk.core.model.gp;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static String ZAy = "https://pag_open_icon_id/appicon.png";
    private static String ed = "";

    public static boolean JXf() {
        return true;
    }

    public static String ZAy() {
        return ed;
    }

    public static JSONObject ed() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(MediaFormat.KEY_LANGUAGE, QgL.ed());
            jSONObject.put("xSetting", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            ms.ed(jSONObject3);
            jSONObject3.put("platform", "android");
            jSONObject.put("xAppInfo", jSONObject3);
        } catch (Exception e2) {
            VN.JXf("TemplateUtils", e2.getMessage());
        }
        return jSONObject;
    }

    private static JSONObject JXf(hjQ hjq) {
        JSONObject jSONObject = new JSONObject();
        try {
            ms.ZAy(jSONObject, hjq);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject ZAy(float f5, float f10, boolean z3, hjQ hjq) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f5);
            jSONObject2.put("height", f10);
            if (z3) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put("creative", ZAy(false, hjq));
            jSONObject.put("template_Plugin", ed(hjq.Tw()));
            jSONObject.put("diff_template_Plugin", ZAy(hjq.Tw()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String ed(hjQ.ZAy zAy) {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVarJXf;
        if (zAy != null) {
            String strQQ = zAy.qQ();
            return (!TextUtils.isEmpty(strQQ) || (edVarJXf = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.JXf(zAy.pc())) == null) ? strQQ : edVarJXf.ys();
        }
        return "";
    }

    public static JSONObject ZAy(hjQ hjq) {
        JSONObject jSONObjectZAy = null;
        if (hjq == null) {
            return null;
        }
        try {
            jSONObjectZAy = ZAy(hjq, false);
            if (jSONObjectZAy == null) {
                jSONObjectZAy = new JSONObject();
            }
            JSONObject jSONObject = new JSONObject();
            ms.ed(jSONObject);
            jSONObject.put("platform", "android");
            jSONObjectZAy.put("xAppInfo", jSONObject);
            JSONObject jSONObjectEd = ms.ed(hjq);
            jSONObjectEd.put(MediaFormat.KEY_LANGUAGE, QgL.ed());
            jSONObjectZAy.put("xSetting", jSONObjectEd);
        } catch (Throwable th) {
            th.getMessage();
        }
        return jSONObjectZAy;
    }

    public static Map<String, String> ed(hjQ hjq) {
        HashMap map = null;
        if (hjq == null) {
            return null;
        }
        List<YF> listSSc = hjq.sSc();
        if (listSSc != null && listSSc.size() > 0) {
            map = new HashMap();
            for (YF yf : listSSc) {
                if (yf != null) {
                    map.put(yf.ZAy(), yf.qQ());
                }
            }
            YF yfDX = hjq.DX();
            if (yfDX != null) {
                map.put(yfDX.ZAy(), yfDX.qQ());
            }
        }
        return map;
    }

    private static JSONObject ZAy(hjQ hjq, boolean z3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = null;
        if (hjq == null) {
            return null;
        }
        try {
            String strMN = hjq.mN();
            if (strMN != null) {
                JSONObject jSONObject2 = new JSONObject(strMN);
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("creatives");
                if (z3) {
                    JSONObject jSONObject3 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= hjq.ed() || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(hjq.ed())) == null) ? null : new JSONObject(jSONObjectOptJSONObject.toString());
                    if (jSONObject3 == null) {
                        return null;
                    }
                    jSONObject = jSONObject3;
                } else {
                    jSONObject = new JSONObject();
                }
                int iIXK = hjq.iXK();
                if (iIXK != 43 && iIXK != 44 && iIXK != 41) {
                    if (z3 && jSONArrayOptJSONArray.length() > 0) {
                        jSONArrayOptJSONArray.remove(0);
                    }
                    jSONObject.put("xRestCreatives", jSONArrayOptJSONArray);
                }
                jSONObject2.remove("creatives");
                jSONObject.put("xRestResponse", jSONObject2);
            }
        } catch (Throwable th) {
            VN.ZAy("TemplateUtils", "filterTemplateInfo", th);
        }
        return jSONObject;
    }

    public static JSONObject ZAy(float f5, float f10, boolean z3, hjQ hjq, String str, JXf jXf) {
        ed = "";
        JSONObject jSONObject = null;
        if (hjq == null) {
            return null;
        }
        try {
            JSONObject jSONObjectZAy = ZAy(hjq, true);
            if (jSONObjectZAy == null) {
                return null;
            }
            try {
                ZAy(jSONObjectZAy, hjq, str);
                JSONObject jSONObjectEd = ms.ed(hjq);
                jSONObjectEd.put(MediaFormat.KEY_LANGUAGE, QgL.ed());
                jSONObjectZAy.put("xSetting", jSONObjectEd);
                jSONObjectZAy.put("xAdInfo", ZAy(str, JXf(hjq), hjq));
                JSONObject jSONObject2 = new JSONObject();
                ms.ed(jSONObject2);
                jSONObject2.put("platform", "android");
                jSONObjectZAy.put("xAppInfo", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", f5);
                jSONObject3.put("height", f10);
                if (z3) {
                    jSONObject3.put("isLandscape", true);
                }
                jSONObjectZAy.put("xSize", jSONObject3);
                if (jXf != null) {
                    jXf.ZAy("adv3");
                }
                gp gpVarDE = hjq.DE();
                if (gpVarDE == null) {
                    return jSONObjectZAy;
                }
                String strPc = gpVarDE.pc();
                if (!TextUtils.isEmpty(strPc)) {
                    jSONObjectZAy.put("xTemplate", new JSONObject(strPc));
                    ed = "getTemplate success by local data";
                    if (jXf == null) {
                        return jSONObjectZAy;
                    }
                    jXf.ed("local");
                    return jSONObjectZAy;
                }
                String strZAy = com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy("adv3", gpVarDE.ZAy(), gpVarDE.ed());
                if (!TextUtils.isEmpty(strZAy)) {
                    jSONObjectZAy.put("xTemplate", new JSONObject(strZAy));
                    ed = "getTemplate success by db data";
                    if (jXf == null) {
                        return jSONObjectZAy;
                    }
                    jXf.ed("local");
                    return jSONObjectZAy;
                }
                String str2 = "local db data is null id is " + gpVarDE.ZAy() + " md5 is " + gpVarDE.ed();
                ed = str2;
                if (jXf == null) {
                    return jSONObjectZAy;
                }
                jXf.ZAy(3, str2, "net");
                return jSONObjectZAy;
            } catch (Exception e2) {
                e = e2;
                jSONObject = jSONObjectZAy;
                String strL = N.l(e, new StringBuilder("load template exception "));
                ed = strL;
                if (jXf != null) {
                    jXf.ZAy(3, strL, "net");
                }
                return jSONObject;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    private static void ZAy(JSONObject jSONObject, hjQ hjq, String str) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA;
        if (hjq == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (edVarJA = hjq.JA()) == null) {
                return;
            }
            JSONObject jSONObjectYF = edVarJA.YF();
            if (jSONObjectYF != null) {
                if ("open_ad".equals(str)) {
                    jSONObjectYF.put("video_duration", uLe.pc().lw(String.valueOf(hjq.mwh())));
                } else {
                    jSONObjectYF.put("video_duration", edVarJA.HFI() * ((double) edVarJA.lw()));
                }
            }
            jSONObject.put("video", jSONObjectYF);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private static JSONObject ZAy(String str, JSONObject jSONObject, hjQ hjq) {
        if (hjq == null) {
            return jSONObject;
        }
        try {
            if ("open_ad".equals(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, JEb.ed().CjQ());
                int iJEb = JEb.ed().JEb();
                if (iJEb != 0) {
                    int iJu = hjq.ju();
                    if (9 == iJu) {
                        jSONObject2.put("app_icon", ZAy);
                    } else if (10 == iJu) {
                        jSONObject2.put("app_icon", "@".concat(String.valueOf(iJEb)));
                    }
                }
                jSONObject.put("open_app_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i7);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("dynamic_configs", jSONObject.opt("dynamic_configs"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                jSONObject3.put("xRestCreatives", jSONObject.opt("xRestCreatives"));
                jSONObject3.put("xRestResponse", jSONObject.opt("xRestResponse"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String ZAy(hjQ.ZAy zAy) {
        if (zAy != null) {
            return zAy.CjQ();
        }
        return "";
    }

    public static JSONObject ZAy(boolean z3, hjQ hjq) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", hjq.sl());
            if (hjq.DX() != null) {
                if (hjq.DX() != null && !TextUtils.isEmpty(hjq.DX().ZAy())) {
                    jSONObject.put(RewardPlus.ICON, hjq.DX().ZAy());
                } else {
                    jSONObject.put(RewardPlus.ICON, "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (hjq.sSc() != null) {
                for (int i7 = 0; i7 < hjq.sSc().size(); i7++) {
                    YF yf = hjq.sSc().get(i7);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", yf.JXf());
                    jSONObject2.put("width", yf.ed());
                    jSONObject2.put("url", yf.ZAy());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", hjq.GZ());
            jSONObject.put("interaction_type", hjq.Ds());
            jSONObject.put("interaction_method", hjq.qld());
            jSONObject.put("is_compliance_template", JXf());
            jSONObject.put(CampaignEx.JSON_KEY_TITLE, hjq.BVN());
            jSONObject.put("description", hjq.Uw());
            jSONObject.put("source", hjq.gK());
            JSONObject jSONObject3 = new JSONObject();
            blP blpNZD = hjq.nZD();
            if (blpNZD == null) {
                blpNZD = new blP();
            }
            jSONObject3.put("ceiling_time", blpNZD.pc());
            jSONObject3.put("ceiling_ratio", blpNZD.ys());
            jSONObject3.put("expand_ratio", blpNZD.HFI());
            jSONObject.put("interaction_params", jSONObject3);
            if (hjq.VR() != null) {
                jSONObject.put("comment_num", hjq.VR().ys());
                jSONObject.put("score", hjq.VR().pc());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, hjq.VR().HFI());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, hjq.VR().CjQ());
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
            if (edVarJA != null) {
                JSONObject jSONObjectYF = edVarJA.YF();
                jSONObjectYF.put("video_duration", edVarJA.HFI() * ((double) edVarJA.lw()));
                jSONObject.put("video", jSONObjectYF);
            }
            if (hjq.Tw() != null) {
                jSONObject.put("dynamic_creative", hjq.Tw().JEb());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String ZAy(hjQ hjq, String str) {
        List<YF> listSSc;
        if (hjq != null && (listSSc = hjq.sSc()) != null && listSSc.size() > 0) {
            for (YF yf : listSSc) {
                if (yf != null && TextUtils.equals(str, yf.ZAy())) {
                    return yf.qQ();
                }
            }
        }
        return null;
    }
}
