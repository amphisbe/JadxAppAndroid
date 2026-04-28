package com.mbridge.msdk.foundation.tools;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {
    public static String a(int i7, int i9, int i10, int i11, int i12) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put(Module.ResponseKey.Code, 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rotateAngle", i7);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TtmlNode.LEFT, i9);
                jSONObject3.put(TtmlNode.RIGHT, i10);
                jSONObject3.put("top", i11);
                jSONObject3.put("bottom", i12);
                jSONObject2.put("cutoutInfo", jSONObject3);
                jSONObject.put("data", jSONObject2);
            } catch (Exception e2) {
                p0.b("JSONUtils", e2.getMessage());
            }
        } catch (Throwable th) {
            p0.b("JSONUtils", th.getMessage());
            try {
                jSONObject.put(Module.ResponseKey.Code, 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Fail");
            } catch (JSONException e10) {
                p0.b("JSONUtils", e10.getMessage());
            }
        }
        return jSONObject.toString();
    }

    public static ArrayList<String> a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList<String> arrayList = new ArrayList<>(length);
        for (int i7 = 0; i7 < length; i7++) {
            arrayList.add(jSONArray.optString(i7));
        }
        return arrayList;
    }
}
