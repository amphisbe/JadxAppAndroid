package com.bytedance.sdk.openadsdk.core.cMH;

import Z1.a;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static String ZAy = "";

    private static JSONArray JXf(hjQ hjq) {
        try {
            hjQ.ZAy zAyTw = hjq.Tw();
            if (zAyTw == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(zAyTw.JEb());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
            jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
            jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", 0.0d)));
            jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
            jSONObject2.putOpt("description", jSONObject.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject2.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
            jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
            jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
            jSONObject2.put("button_text", hjq.sl());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject2);
                for (int i7 = 0; i7 < jSONArrayOptJSONArray2.length(); i7++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i7);
                        jSONObject3.put("button_text", hjq.sl());
                        jSONArray.put(jSONObject3);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean ZAy(int i7) {
        return i7 == 10 || i7 == 9;
    }

    public static boolean ed(hjQ hjq) {
        return hjq != null && hjq.ju() == 10;
    }

    public static JSONObject ZAy(hjQ hjq, String str) {
        JSONObject jSONObjectHfu = hjq.Hfu();
        try {
            jSONObjectHfu.put("show_dislike", hjq.PSH());
            jSONObjectHfu.put(MediaFormat.KEY_LANGUAGE, QgL.ed());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strCjQ = JEb.ed().CjQ();
                int iJEb = JEb.ed().JEb();
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, strCjQ);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iJEb)));
                jSONObjectHfu.put("open_app_info", jSONObject);
            }
            jSONObjectHfu.put("os", "Android");
            JSONArray jSONArrayJXf = JXf(hjq);
            if (jSONArrayJXf != null) {
                jSONObjectHfu.put("dpa_data", jSONArrayJXf);
            }
        } catch (Throwable th) {
            VN.JXf("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return jSONObjectHfu;
    }

    public static boolean ZAy(hjQ hjq) {
        return hjq != null && hjq.ju() == 7;
    }

    public static String ZAy() {
        return ZAy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static JSONObject ZAy(hjQ hjq, com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf jXf) {
        jXf.ZAy("ad");
        String strGEA = "";
        ZAy = "";
        ?? r42 = 0;
        try {
            hjQ.ZAy zAyTw = hjq.Tw();
            if (zAyTw != null) {
                strGEA = zAyTw.GEA();
                if (TextUtils.isEmpty(strGEA) && !TextUtils.isEmpty(zAyTw.bzE()) && !TextUtils.isEmpty(zAyTw.pc())) {
                    strGEA = com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy("ad", zAyTw.pc(), zAyTw.bzE());
                }
            }
            try {
                if (!TextUtils.isEmpty(strGEA)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strGEA);
                        try {
                            ZAy = "getTemplate success";
                            jXf.ed("local");
                            return jSONObject;
                        } catch (JSONException unused) {
                            String strConcat = "parse json exception data is ".concat(String.valueOf(strGEA));
                            ZAy = strConcat;
                            jXf.ZAy(2, strConcat, "local");
                            return null;
                        }
                    } catch (JSONException unused2) {
                    }
                } else {
                    String str = "local data is null id is " + zAyTw.pc() + " md5 is " + zAyTw.bzE();
                    ZAy = str;
                    jXf.ZAy(3, str, "net");
                    return null;
                }
            } catch (Throwable th) {
                r42 = zAyTw;
                th = th;
                String strN = a.n(new StringBuilder("get template error "), th);
                ZAy = strN;
                jXf.ZAy(2, strN, "local");
                return r42;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
