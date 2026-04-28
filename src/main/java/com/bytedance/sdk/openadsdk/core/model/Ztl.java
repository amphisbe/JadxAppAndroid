package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Ztl {
    private int CjQ;
    private String GEA;
    private String HFI;
    private int JEb;
    private boolean JXf;
    private String NJ;
    private int QgL;
    private int TH;
    private int ZAy;
    private int bzE;
    private boolean cMH;
    private int ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18548pc;
    private int qQ;
    private String uLe;
    private String ys;

    public Ztl(JSONObject jSONObject) {
        this.par = 5;
        this.QgL = 5;
        this.TH = 10;
        this.bzE = 20;
        this.GEA = "Next Ad";
        this.NJ = "Next ad in %1$ds";
        this.uLe = "Play Now";
        if (jSONObject == null) {
            return;
        }
        this.JXf = jSONObject.optBoolean("is_playable");
        this.f18548pc = jSONObject.optInt("playable_type", 0);
        this.ys = jSONObject.optString("playable_style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
        if (jSONObjectOptJSONObject != null) {
            this.HFI = jSONObjectOptJSONObject.optString("playable_url", "");
            this.qQ = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
            this.ed = jSONObjectOptJSONObject.optInt("new_style", 0);
            this.ZAy = jSONObjectOptJSONObject.optInt("close_2_app", 0);
            int iEd = ed(this.f18548pc);
            this.CjQ = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iEd);
            this.JEb = jSONObjectOptJSONObject.optInt("playable_js_timeout", iEd);
            this.cMH = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
            this.par = jSONObjectOptJSONObject.optInt("wait_tips_time", 5);
            this.QgL = jSONObjectOptJSONObject.optInt("auto_to_next_time", 5);
            this.TH = jSONObjectOptJSONObject.optInt("next_ad_tips_show_time", 10);
            this.bzE = jSONObjectOptJSONObject.optInt("max_show_time", 20);
            this.NJ = jSONObjectOptJSONObject.optString("next_ad_in_xs");
            this.GEA = jSONObjectOptJSONObject.optString("next_ad_text");
            this.uLe = jSONObjectOptJSONObject.optString("play_now_text");
        }
    }

    public static boolean CjQ(hjQ hjq) {
        Ztl ztlAl = hjq.Al();
        return ztlAl != null && !hjq.PYM() && ztlAl.JXf && ztlAl.ed == 1;
    }

    public static boolean GEA(hjQ hjq) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
        return edVarJA != null && edVarJA.VN() == 1;
    }

    public static boolean JEb(hjQ hjq) {
        Ztl ztlAl = hjq.Al();
        return ztlAl != null && ztlAl.JXf && ztlAl.ed == 1;
    }

    public static int NJ(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.qQ;
    }

    public static String QgL(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return null;
        }
        return ztlRMZ.HFI;
    }

    private static Ztl RMZ(hjQ hjq) {
        if (hjq == null) {
            return null;
        }
        return hjq.Al();
    }

    public static String TH(hjQ hjq) {
        if (hjq == null) {
            return null;
        }
        Ztl ztlAl = hjq.Al();
        if (ztlAl != null && ztlAl.JXf) {
            String str = ztlAl.HFI;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (hjq.iXK() == 20) {
            return hjq.qOE();
        }
        if (hjq.JA() != null) {
            return hjq.JA().QgL();
        }
        return null;
    }

    public static long VN(hjQ hjq) {
        if (RMZ(hjq) == null) {
            return 5L;
        }
        return r2.CjQ();
    }

    public static String Vgq(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return null;
        }
        return ztlRMZ.HFI();
    }

    public static boolean YF(hjQ hjq) {
        return qQ(hjq) && gp(hjq) == 0;
    }

    public static int ZAy(int i7) {
        return i7 + 10;
    }

    public static int Ztl(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.JXf();
    }

    public static long blP(hjQ hjq) {
        return Math.max(VN(hjq), nZD(hjq));
    }

    public static boolean bzE(hjQ hjq) {
        return true;
    }

    public static boolean cMH(hjQ hjq) {
        Ztl ztlAl = hjq.Al();
        return ztlAl != null && hjq.PYM() && ztlAl.JXf && ztlAl.ed == 1;
    }

    private static int ed(int i7) {
        return i7 == 1 ? 10 : 5;
    }

    private static int gp(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.f18548pc;
    }

    public static int hjQ(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.ZAy();
    }

    public static int lU(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.pc();
    }

    public static boolean lw(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        return ztlRMZ != null && ztlRMZ.cMH();
    }

    public static long nZD(hjQ hjq) {
        if (RMZ(hjq) == null) {
            return 5L;
        }
        return r2.JEb();
    }

    public static String par(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return null;
        }
        return ztlRMZ.ys;
    }

    public static int uH(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return 0;
        }
        return ztlRMZ.ed();
    }

    public static boolean uLe(hjQ hjq) {
        return qQ(hjq) && gp(hjq) == 1;
    }

    public static String ycf(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return null;
        }
        return ztlRMZ.ys();
    }

    public static String zJF(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        if (ztlRMZ == null) {
            return null;
        }
        return ztlRMZ.qQ();
    }

    public String HFI() {
        return this.NJ;
    }

    public int JXf() {
        return this.TH;
    }

    public int pc() {
        return this.bzE;
    }

    public String qQ() {
        return this.uLe;
    }

    public String ys() {
        return this.GEA;
    }

    public static boolean HFI(hjQ hjq) {
        return ys(hjq) && gp(hjq) == 1;
    }

    public static boolean JXf(hjQ hjq) {
        return ed(hjq) && gp(hjq) == 1;
    }

    public static boolean pc(hjQ hjq) {
        return JXf(hjq) && !JEb(hjq);
    }

    public static boolean qQ(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        return (ztlRMZ == null || hjq.PYM() || !ztlRMZ.JXf || TextUtils.isEmpty(TH(hjq))) ? false : true;
    }

    public static boolean ys(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        return ztlRMZ != null && hjq.PYM() && ztlRMZ.JXf && !TextUtils.isEmpty(TH(hjq));
    }

    public int ZAy() {
        return this.par;
    }

    public int ed() {
        return this.QgL;
    }

    public static int ZAy(hjQ hjq) {
        int i7;
        Ztl ztlAl = hjq.Al();
        if (ztlAl != null && (i7 = ztlAl.ZAy) >= 0 && i7 <= 100) {
            return i7;
        }
        return 0;
    }

    public static boolean ed(hjQ hjq) {
        Ztl ztlRMZ = RMZ(hjq);
        return (ztlRMZ == null || !ztlRMZ.JXf || TextUtils.isEmpty(TH(hjq))) ? false : true;
    }

    public int JEb() {
        return this.JEb;
    }

    public int CjQ() {
        return this.CjQ;
    }

    public boolean cMH() {
        return this.cMH;
    }

    public void ZAy(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.JXf);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("PlayableModel", e2.getMessage());
        }
        if (!TextUtils.isEmpty(this.HFI)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.HFI);
                jSONObject2.put("playable_orientation", this.qQ);
                jSONObject2.put("new_style", this.ed);
                jSONObject2.put("close_2_app", this.ZAy);
                jSONObject2.put("playable_webview_timeout", this.CjQ);
                jSONObject2.put("playable_js_timeout", this.JEb);
                jSONObject2.put("playable_backup_enable", this.cMH ? 1 : 0);
                jSONObject2.put("wait_tips_time", this.par);
                jSONObject2.put("auto_to_next_time", this.QgL);
                jSONObject2.put("next_ad_tips_show_time", this.TH);
                jSONObject2.put("max_show_time", this.bzE);
                jSONObject2.put("next_ad_in_xs", this.NJ);
                jSONObject2.put("play_now_text", this.uLe);
                jSONObject2.put("next_ad_text", this.GEA);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.VN.JXf("PlayableModel", e10.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.f18548pc);
        } catch (JSONException e11) {
            com.bytedance.sdk.component.utils.VN.JXf("PlayableModel", e11.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.ys);
        } catch (JSONException e12) {
            com.bytedance.sdk.component.utils.VN.JXf("PlayableModel", e12.getMessage());
        }
    }
}
