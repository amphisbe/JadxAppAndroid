package com.bytedance.sdk.openadsdk.VN.ed;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private List<C0099ZAy> JXf;
    private String ZAy;
    private List<C0099ZAy> ed;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VN.ed.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0099ZAy {
        private int JXf;
        private String ZAy;
        private String ed;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0099ZAy)) {
                return super.equals(obj);
            }
            String str2 = this.ZAy;
            if (str2 != null) {
                C0099ZAy c0099ZAy = (C0099ZAy) obj;
                if (str2.equals(c0099ZAy.ZAy) && (str = this.ed) != null && str.equals(c0099ZAy.ed)) {
                    return true;
                }
            }
            return false;
        }

        public static C0099ZAy ZAy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0099ZAy c0099ZAy = new C0099ZAy();
            c0099ZAy.ZAy = jSONObject.optString("url");
            c0099ZAy.ed = jSONObject.optString("md5");
            c0099ZAy.JXf = jSONObject.optInt("type");
            return c0099ZAy;
        }

        public String ZAy() {
            return this.ZAy;
        }
    }

    public List<C0099ZAy> JXf() {
        return this.JXf;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(List<C0099ZAy> list) {
        this.JXf = list;
    }

    public void ZAy(List<C0099ZAy> list) {
        this.ed = list;
    }

    public List<C0099ZAy> ed() {
        return this.ed;
    }

    public static ZAy ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ZAy zAy = new ZAy();
            zAy.ZAy(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    C0099ZAy c0099ZAyZAy = C0099ZAy.ZAy(jSONArrayOptJSONArray.optJSONObject(i7));
                    if (c0099ZAyZAy != null) {
                        if (c0099ZAyZAy.JXf != 1) {
                            if (c0099ZAyZAy.JXf == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0099ZAyZAy);
                            }
                        } else {
                            arrayList.add(c0099ZAyZAy);
                        }
                    }
                }
            }
            zAy.ZAy(arrayList);
            zAy.ed(arrayList2);
            return zAy;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String ZAy() {
        return this.ZAy;
    }
}
