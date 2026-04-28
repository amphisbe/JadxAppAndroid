package com.bytedance.sdk.component.adexpress.dynamic.ys;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.ys.ys;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private static HashMap<String, String> qQ;
    private com.bytedance.sdk.component.adexpress.dynamic.pc.pc HFI;
    private com.bytedance.sdk.component.adexpress.dynamic.pc.JXf JXf;
    private JSONObject ZAy;
    private JSONObject ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18220pc;
    private JXf ys;

    public static class ZAy {
        boolean JXf;
        float ZAy;
        float ed;

        public static ZAy ZAy(JSONObject jSONObject) {
            ZAy zAy = new ZAy();
            if (jSONObject != null) {
                zAy.ZAy = (float) jSONObject.optDouble("width");
                zAy.ed = (float) jSONObject.optDouble("height");
                zAy.JXf = jSONObject.optBoolean("isLandscape");
            }
            return zAy;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        qQ = map;
        map.put(MediaFormat.KEY_SUBTITLE, "description");
        qQ.put("source", "source|app.app_name");
        qQ.put("screenshot", "dynamic_creative.screenshot");
    }

    public HFI(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.ZAy = jSONObject;
        this.ed = jSONObject2;
        this.JXf = new com.bytedance.sdk.component.adexpress.dynamic.pc.JXf(jSONObject2);
        this.f18220pc = ZAy.ZAy(jSONObject3);
        this.HFI = com.bytedance.sdk.component.adexpress.dynamic.pc.pc.ZAy(jSONObject4);
    }

    private void ed(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        com.bytedance.sdk.component.adexpress.dynamic.pc.JXf jXf;
        Object objZAy;
        Object objZAy2;
        Object objZAy3;
        Object objZAy4;
        if (cjQ == null || (jXf = this.JXf) == null || (objZAy = jXf.ZAy("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objZAy);
        if (TextUtils.isEmpty(strValueOf) || (objZAy2 = this.JXf.ZAy(CampaignEx.JSON_KEY_TITLE)) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objZAy2);
        if (TextUtils.isEmpty(strValueOf2) || (objZAy3 = this.JXf.ZAy("description")) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objZAy3);
        if (TextUtils.isEmpty(strValueOf3) || (objZAy4 = this.JXf.ZAy(RewardPlus.ICON)) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objZAy4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objZAy5 = this.JXf.ZAy("app.app_name");
        Object objZAy6 = this.JXf.ZAy("source");
        if (objZAy5 == null && objZAy6 == null) {
            return;
        }
        if (objZAy5 == null) {
            objZAy5 = objZAy6;
        }
        String strValueOf5 = String.valueOf(objZAy5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        cjQ.ZAy("imageUrl", strValueOf);
        cjQ.ZAy(CampaignEx.JSON_KEY_TITLE, strValueOf2);
        cjQ.ZAy("description", strValueOf3);
        cjQ.ZAy(RewardPlus.ICON, strValueOf4);
        cjQ.ZAy(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, strValueOf5);
        cjQ.ZAy(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ ZAy(double d9, int i7, double d10, String str, TH th) {
        JSONObject jSONObject;
        this.JXf.ZAy();
        try {
            jSONObject = new JSONObject(this.HFI.ed);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQZAy = ZAy(pc.ZAy(this.ZAy, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ) null);
        ZAy(cjQZAy);
        ys ysVar = new ys(d9, i7, d10, str, th);
        ys.ZAy zAy = new ys.ZAy();
        ZAy zAy2 = this.f18220pc;
        zAy.ZAy = zAy2.ZAy;
        zAy.ed = zAy2.ed;
        zAy.JXf = 0.0f;
        ysVar.ZAy(zAy);
        ysVar.ZAy(cjQZAy, 0.0f, 0.0f);
        ysVar.ZAy();
        com.bytedance.sdk.component.adexpress.dynamic.pc.ed edVar = ysVar.ZAy;
        if (edVar.f18216pc == 65536.0f) {
            return null;
        }
        return edVar.HFI;
    }

    private void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        int iZAy;
        if (cjQ == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() != null) {
            iZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().GEA();
        } else {
            iZAy = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy());
        }
        int iEd = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), iZAy);
        ZAy zAy = this.f18220pc;
        float fMin = zAy.JXf ? zAy.ZAy : Math.min(zAy.ZAy, iEd);
        if (this.f18220pc.ed == 0.0f) {
            cjQ.ys(fMin);
            cjQ.cMH().ys().cMH("auto");
            cjQ.HFI(0.0f);
        } else {
            cjQ.ys(fMin);
            int iEd2 = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy()));
            ZAy zAy2 = this.f18220pc;
            cjQ.HFI(zAy2.JXf ? zAy2.ed : Math.min(zAy2.ed, iEd2));
            cjQ.cMH().ys().cMH("fixed");
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ ZAy(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.HFI != null) {
                JXf jXf = new JXf();
                this.ys = jXf;
                JSONObject jSONObjectZAy = jXf.ZAy(this.HFI.ZAy, iOptInt, jSONObject);
                if (jSONObjectZAy != null) {
                    jSONObject = jSONObjectZAy;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQZAy = ZAy(jSONObject);
        cjQZAy.ZAy(cjQ);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            cjQZAy.ZAy((List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ>) null);
            return cjQZAy;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i7);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = cjQZAy.cMH().ys().th();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i9 = 0; i9 < length; i9++) {
                    com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQZAy2 = ZAy(jSONArrayOptJSONArray2.optJSONObject(i9), cjQZAy);
                    if (com.bytedance.sdk.component.adexpress.pc.ed() && "skip-with-time".equals(cjQZAy.cMH().ed()) && !"transparent".equals(cjQZAy.hjQ()) && !TextUtils.isEmpty(cjQZAy.hjQ())) {
                        cjQZAy2.JXf(cjQZAy.hjQ());
                    }
                    arrayList.add(cjQZAy2);
                    arrayList3.add(cjQZAy2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            cjQZAy.ZAy(arrayList);
        }
        if (arrayList2.size() > 0) {
            cjQZAy.ed(arrayList2);
        }
        return cjQZAy;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ ZAy(JSONObject jSONObject) {
        String strZAy;
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        JEb.ZAy(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectZAy = JEb.ZAy(strOptString, JEb.ZAy(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = new com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ();
        if (TextUtils.isEmpty(strOptString2)) {
            cjQ.ed(String.valueOf(cjQ.hashCode()));
        } else {
            cjQ.ed(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            ed(cjQ);
            cjQ.JXf((float) jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X));
            cjQ.pc((float) jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y));
            cjQ.ys((float) jSONObjectOptJSONObject.optDouble("width"));
            cjQ.HFI((float) jSONObjectOptJSONObject.optDouble("height"));
            cjQ.qQ(jSONObjectOptJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.pc.ys ysVar = new com.bytedance.sdk.component.adexpress.dynamic.pc.ys();
            ysVar.ZAy(strOptString);
            ysVar.ed(jSONObjectOptJSONObject.optString("data"));
            ysVar.JXf(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiZAy = com.bytedance.sdk.component.adexpress.dynamic.pc.HFI.ZAy(jSONObjectOptJSONObject);
            ysVar.ZAy(hfiZAy);
            com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiZAy2 = com.bytedance.sdk.component.adexpress.dynamic.pc.HFI.ZAy(jSONObjectZAy);
            if (hfiZAy2 == null) {
                ysVar.ed(hfiZAy);
            } else {
                ysVar.ed(hfiZAy2);
            }
            ZAy(hfiZAy);
            ZAy(hfiZAy2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.ed) != null) {
                ZAy(ysVar, jSONObject2.optInt("image_mode"));
            }
            String strEd = ysVar.ed();
            com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiYs = ysVar.ys();
            if (qQ.containsKey(strEd) && !hfiYs.iXK()) {
                hfiYs.VN(qQ.get(strEd));
            }
            if (hfiYs.iXK()) {
                strZAy = ysVar.JXf();
            } else {
                strZAy = ZAy(ysVar.JXf());
            }
            if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                if (TextUtils.equals(strEd, "star") || TextUtils.equals(strEd, "text_star")) {
                    strZAy = ZAy("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(strEd, "score-count") || TextUtils.equals(strEd, "score-count-type-1") || TextUtils.equals(strEd, "score-count-type-2")) {
                    strZAy = ZAy("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(strEd) && hfiZAy.Ey()) {
                    strZAy = ZAy("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(ZAy()) && (TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                StringBuilder sbC = AbstractC4428f.c(strZAy, "adx:");
                sbC.append(ZAy());
                ysVar.ed(sbC.toString());
            } else {
                ysVar.ed(strZAy);
            }
            cjQ.ZAy(ysVar);
        }
        return cjQ;
    }

    private void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.ys ysVar, int i7) {
        int iLastIndexOf;
        if (i7 != 5 && i7 != 15 && i7 != 50 && i7 != 154) {
            ysVar.ZAy("image");
            String strZAy = JEb.ZAy("image");
            com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiYs = ysVar.ys();
            hfiYs.VN(strZAy);
            ysVar.qQ().VN(strZAy);
            String strZAy2 = JEb.ZAy("image", "clickArea");
            if (!TextUtils.isEmpty(strZAy2)) {
                hfiYs.GEA(strZAy2);
                ysVar.qQ().GEA(strZAy2);
            }
            JSONObject jSONObjectQOE = hfiYs.qOE();
            if (jSONObjectQOE != null) {
                hfiYs.hjQ(jSONObjectQOE.optString("imageLottieTosPath"));
                hfiYs.QgL(jSONObjectQOE.optBoolean("animationsLoop"));
                hfiYs.Vgq(jSONObjectQOE.optInt("lottieAppNameMaxLength"));
                hfiYs.Ztl(jSONObjectQOE.optInt("lottieAdDescMaxLength"));
                hfiYs.uH(jSONObjectQOE.optInt("lottieAdTitleMaxLength"));
            }
            ysVar.ed(strZAy);
            if (strZAy != null && (iLastIndexOf = strZAy.lastIndexOf(".")) > 0) {
                String strSubstring = strZAy.substring(0, iLastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", ZAy(strSubstring + ".width"));
                    jSONObject.put("height", ZAy(strSubstring + ".height"));
                } catch (JSONException unused) {
                }
                ysVar.JXf(jSONObject.toString());
            }
            hfiYs.CyS();
            return;
        }
        ysVar.ZAy("video");
        String strZAy3 = JEb.ZAy("video");
        ysVar.ys().VN(strZAy3);
        String strZAy4 = JEb.ZAy("video", "clickArea");
        if (!TextUtils.isEmpty(strZAy4)) {
            ysVar.ys().GEA(strZAy4);
            ysVar.qQ().GEA(strZAy4);
        }
        ysVar.qQ().VN(strZAy3);
        ysVar.ed(strZAy3);
        ysVar.ys().as();
    }

    private String ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.JXf.ed(str2)) {
                String strValueOf = String.valueOf(this.JXf.ZAy(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private String ZAy() {
        Object objZAy;
        com.bytedance.sdk.component.adexpress.dynamic.pc.JXf jXf = this.JXf;
        return (jXf == null || (objZAy = jXf.ZAy("adx_name")) == null) ? "" : String.valueOf(objZAy);
    }

    private void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfi) {
        if (hfi == null) {
            return;
        }
        String strLU = hfi.lU();
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            String strJXf = com.bytedance.sdk.component.adexpress.pc.qQ.JXf(com.bytedance.sdk.component.adexpress.pc.ZAy());
            if ("zh".equals(strJXf)) {
                strJXf = "cn";
            }
            if (!TextUtils.isEmpty(strJXf) && hfi.HFI() != null) {
                String strOptString = hfi.HFI().optString(strJXf);
                if (!TextUtils.isEmpty(strOptString)) {
                    strLU = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strLU)) {
            return;
        }
        int iIndexOf = strLU.indexOf("{{");
        int iIndexOf2 = strLU.indexOf("}}");
        if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 >= iIndexOf) {
            String strZAy = ZAy(strLU.substring(iIndexOf + 2, iIndexOf2));
            StringBuilder sb2 = new StringBuilder(strLU.substring(0, iIndexOf));
            if (!TextUtils.isEmpty(strZAy)) {
                sb2.append(strZAy);
            }
            sb2.append(strLU.substring(iIndexOf2 + 2));
            hfi.QgL(sb2.toString());
            return;
        }
        hfi.QgL(strLU);
    }
}
