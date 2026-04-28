package com.bytedance.sdk.component.adexpress.dynamic.pc;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public String JXf;
    public List<ZAy> ZAy;
    public String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public String f18217pc;

    public static class ZAy {
        public int ZAy;
        public JSONObject ed;
    }

    public static pc ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        pc pcVar = new pc();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    ZAy zAy = new ZAy();
                    zAy.ZAy = jSONObjectOptJSONObject.optInt("id");
                    zAy.ed = new JSONObject(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(zAy);
                }
            }
        } catch (JSONException unused) {
        }
        pcVar.ZAy = arrayList;
        pcVar.ed = jSONObject.optString("diff_data");
        pcVar.JXf = jSONObject.optString("style_diff");
        pcVar.f18217pc = jSONObject.optString("tag_diff");
        return pcVar;
    }
}
