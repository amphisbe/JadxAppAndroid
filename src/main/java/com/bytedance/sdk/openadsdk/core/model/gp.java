package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class gp {
    private ZAy HFI;
    private String JXf;
    private String ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18551pc;
    private JSONObject ys;

    public static class ZAy {
        private JSONArray JXf;
        private JSONArray ZAy;
        private JSONArray ed;

        public JSONArray JXf() {
            return this.JXf;
        }

        public JSONArray ZAy() {
            return this.ZAy;
        }

        public JSONArray ed() {
            return this.ed;
        }

        public JSONObject pc() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("image", this.ZAy);
                jSONObject.put("fetch", this.ed);
                jSONObject.put("script", this.JXf);
            } catch (JSONException e2) {
                e2.getMessage();
            }
            return jSONObject;
        }

        public void JXf(JSONArray jSONArray) {
            this.JXf = jSONArray;
        }

        public void ZAy(JSONArray jSONArray) {
            this.ZAy = jSONArray;
        }

        public void ed(JSONArray jSONArray) {
            this.ed = jSONArray;
        }

        public static ZAy ZAy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
            ZAy zAy = new ZAy();
            zAy.ZAy(jSONArrayOptJSONArray);
            zAy.ed(jSONObject.optJSONArray("fetch"));
            zAy.JXf(jSONObject.optJSONArray("script"));
            return zAy;
        }
    }

    public ZAy HFI() {
        return this.HFI;
    }

    public String JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public String pc() {
        return this.f18551pc;
    }

    public JSONObject qQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.ZAy);
            jSONObject.put("md5", this.ed);
            jSONObject.put("url", this.JXf);
            jSONObject.put("data", this.f18551pc);
            jSONObject.put("custom_components", this.ys);
            ZAy zAy = this.HFI;
            if (zAy != null) {
                jSONObject.put("preload", zAy.pc());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject ys() {
        return this.ys;
    }

    public static gp ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        gp gpVar = new gp();
        gpVar.ZAy = jSONObject.optString("id");
        gpVar.f18551pc = jSONObject.optString("data");
        gpVar.JXf = jSONObject.optString("url");
        gpVar.ed = jSONObject.optString("md5");
        gpVar.ys = jSONObject.optJSONObject("custom_components");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preload");
        if (jSONObjectOptJSONObject != null) {
            gpVar.HFI = ZAy.ZAy(jSONObjectOptJSONObject);
        }
        return gpVar;
    }
}
