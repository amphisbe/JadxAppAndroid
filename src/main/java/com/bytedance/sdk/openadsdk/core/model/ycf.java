package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ycf {
    private int HFI;
    private String JEb;
    private int JXf;
    private JSONObject QgL;
    private int TH;
    private gp YF;
    private int ZAy;
    private int bzE;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18561pc;
    private JSONObject qQ;
    private int ys;
    private int ed = 10;
    private int CjQ = 1;
    private ZAy cMH = new ZAy();
    private int GEA = 1;
    private String NJ = "Next Ad";
    private String uLe = "Next ad in %1$ds";

    public static ycf ZAy(String str) {
        ycf ycfVar = new ycf();
        if (str == null) {
            return ycfVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ycfVar.ZAy = jSONObject.optInt("auto_switch");
            ycfVar.ed = jSONObject.optInt("playable_preload_count");
            ycfVar.JXf = jSONObject.optInt("disable_on_interaction");
            ycfVar.f18561pc = jSONObject.optInt("ceiling_type");
            ycfVar.ys = jSONObject.optInt("can_loop");
            ycfVar.HFI = jSONObject.optInt("multi_skip_time", -1);
            ycfVar.CjQ = jSONObject.optInt("load_more_strategy");
            ycfVar.GEA = jSONObject.optInt("report_show_by_percent", 1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gesture_tpl_info");
            ycfVar.qQ = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                gp gpVarZAy = gp.ZAy(jSONObjectOptJSONObject);
                ycfVar.YF = gpVarZAy;
                if (gpVarZAy != null && !TextUtils.isEmpty(gpVarZAy.JXf())) {
                    com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(new com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy().ZAy(ycfVar.YF.ZAy()).ed(ycfVar.YF.ed()).JXf(ycfVar.YF.JXf()).pc(ycfVar.YF.pc()), "guide");
                }
                int iOptInt = ycfVar.qQ.optInt("delay_show_time", 5);
                ycfVar.TH = iOptInt;
                if (iOptInt < 0) {
                    ycfVar.TH = 5;
                }
                int iOptInt2 = ycfVar.qQ.optInt("dismiss_after_idle_time", 3);
                ycfVar.bzE = iOptInt2;
                if (iOptInt2 <= 0) {
                    ycfVar.bzE = 3;
                }
            }
            ycfVar.JEb = jSONObject.optString("agg_endcard_url");
            ycfVar.par = jSONObject.optBoolean("has_more");
            ycfVar.QgL = jSONObject.optJSONObject("session_params");
            ycfVar.cMH = ZAy.ZAy(jSONObject.optJSONObject("layout_config"));
        } catch (JSONException unused) {
        }
        return ycfVar;
    }

    public int CjQ() {
        return this.CjQ;
    }

    public boolean GEA() {
        return this.ZAy == 1;
    }

    public ZAy HFI() {
        return this.cMH;
    }

    public int JEb() {
        return this.HFI;
    }

    public JSONObject JXf() {
        gp gpVar = this.YF;
        if (gpVar == null) {
            return null;
        }
        return gpVar.ys();
    }

    public int NJ() {
        return this.ed;
    }

    public JSONObject QgL() {
        return this.QgL;
    }

    public boolean TH() {
        return this.par;
    }

    public boolean bzE() {
        return this.JXf == 1;
    }

    public boolean cMH() {
        return this.ys == 1;
    }

    public JSONObject ed() {
        gp gpVar = this.YF;
        if (gpVar == null) {
            return null;
        }
        try {
            String strPc = gpVar.pc();
            if (!TextUtils.isEmpty(strPc)) {
                return new JSONObject(strPc);
            }
            String strZAy = com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy("guide", this.YF.ZAy(), this.YF.ed());
            if (TextUtils.isEmpty(strZAy)) {
                return null;
            }
            return new JSONObject(strZAy);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean par() {
        return this.f18561pc == 1;
    }

    public int pc() {
        return this.TH;
    }

    public String qQ() {
        return this.JEb;
    }

    public JSONObject uLe() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auto_switch", this.ZAy);
            jSONObject.put("playable_preload_count", this.ed);
            jSONObject.put("disable_on_interaction", this.JXf);
            jSONObject.put("ceiling_type", this.f18561pc);
            jSONObject.put("can_loop", this.ys);
            jSONObject.put("multi_skip_time", this.HFI);
            jSONObject.put("load_more_strategy", this.CjQ);
            jSONObject.put("report_show_by_percent", this.GEA);
            jSONObject.put("gesture_tpl_info", this.qQ);
            jSONObject.put("agg_endcard_url", this.JEb);
            jSONObject.put("layoutConfig", this.cMH.HFI());
            jSONObject.put("has_more", this.par);
            jSONObject.put("session_params", this.QgL);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public int ys() {
        return this.bzE;
    }

    public static class ZAy {
        private int JXf;
        private int ZAy;
        private int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private int f18562pc;
        private int ys;

        public static ZAy ZAy(JSONObject jSONObject) {
            ZAy zAy = new ZAy();
            if (jSONObject == null) {
                return zAy;
            }
            zAy.ZAy = Math.max(0, jSONObject.optInt("padding_left", 0));
            zAy.ed = Math.max(0, jSONObject.optInt("padding_right", 0));
            zAy.JXf = Math.max(0, jSONObject.optInt("padding_top", 0));
            zAy.f18562pc = Math.max(0, jSONObject.optInt("padding_bottom", 0));
            zAy.ys = Math.max(0, jSONObject.optInt("card_spacing", 0));
            return zAy;
        }

        public JSONObject HFI() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("padding_left", this.ZAy);
                jSONObject.put("padding_right", this.ed);
                jSONObject.put("padding_top", this.JXf);
                jSONObject.put("padding_bottom", this.f18562pc);
                jSONObject.put("card_spacing", this.ys);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int JXf() {
            return this.ZAy;
        }

        public int ed() {
            return this.JXf;
        }

        public int pc() {
            return this.ed;
        }

        public int ys() {
            return this.ys;
        }

        public int ZAy() {
            return this.f18562pc;
        }
    }

    public boolean ZAy() {
        return this.GEA == 1;
    }
}
