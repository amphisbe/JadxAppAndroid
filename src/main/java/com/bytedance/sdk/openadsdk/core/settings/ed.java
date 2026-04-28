package com.bytedance.sdk.openadsdk.core.settings;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public int CjQ;
    public int GEA;
    public int HFI;
    public int JEb;
    public int JXf;
    public int NJ;
    public int QgL;
    public boolean RMZ;
    public int TH;
    public int VN;
    public int Vgq;
    public int YF;
    public String ZAy;
    public int Ztl;
    public int blP;
    public int bzE;
    public int cMH;
    public int ed;
    public boolean gp;
    public List<String> hjQ;
    public boolean lU;
    public int lw;
    public int ms;
    public boolean nZD;
    public int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public int f18591pc;
    public int qQ;
    public JSONObject uBq;
    public int uH;
    public int uLe;
    public int ycf;
    public int ys;
    public int zJF;

    public ed(JSONObject jSONObject) {
        this.ed = 1;
        this.JXf = 1;
        this.f18591pc = 2;
        this.ys = 1;
        this.HFI = 100;
        this.qQ = 0;
        this.CjQ = 2;
        this.JEb = 1;
        this.cMH = 3;
        this.par = 30;
        this.QgL = 30;
        this.TH = 1;
        this.bzE = 1;
        this.GEA = 2;
        this.NJ = 1500;
        this.uLe = 2;
        this.YF = 3500;
        this.blP = 0;
        this.VN = 5;
        this.nZD = false;
        this.lw = 0;
        this.ycf = 2;
        this.zJF = -1;
        this.Vgq = 0;
        this.uH = 0;
        this.Ztl = 5;
        this.lU = true;
        this.RMZ = false;
        this.gp = false;
        this.ms = -1;
        new JSONObject();
        this.uBq = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.ZAy = jSONObject.optString("code_id");
        this.ed = jSONObject.optInt("auto_play", 1);
        this.ms = jSONObject.optInt("endcard_close_time", -1);
        this.JXf = jSONObject.optInt("voice_control", 1);
        this.f18591pc = jSONObject.optInt("rv_preload", 2);
        this.ys = jSONObject.optInt("nv_preload", 1);
        this.HFI = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.qQ = jSONObject.optInt("skip_time_displayed", 0);
        this.CjQ = jSONObject.optInt("video_skip_result", 2);
        this.JEb = jSONObject.optInt("reg_creative_control", 1);
        this.cMH = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt = jSONObject.optInt("rv_skip_time", 30);
        this.par = iOptInt;
        if (iOptInt < 0) {
            this.par = 30;
        }
        this.TH = jSONObject.optInt("voice_control", 2);
        this.bzE = jSONObject.optInt("if_show_win", 1);
        this.GEA = jSONObject.optInt("sp_preload", 2);
        this.NJ = jSONObject.optInt("stop_time", 1500);
        this.uLe = jSONObject.optInt("native_playable_delay", 2);
        this.YF = jSONObject.optInt("time_out_control", -1);
        this.zJF = jSONObject.optInt("playable_close_time", -1);
        this.blP = jSONObject.optInt("playable_reward_type", 0);
        this.lw = jSONObject.optInt("reward_is_callback", 0);
        int iOptInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.VN = iOptInt2;
        if (iOptInt2 < 0) {
            this.VN = 5;
        }
        ZAy(jSONObject.optJSONArray("parent_tpl_ids"));
        this.ycf = jSONObject.optInt("slot_type", 2);
        this.nZD = jSONObject.optBoolean("close_on_click", false);
        this.Vgq = jSONObject.optInt("allow_system_back", 0);
        this.uH = jSONObject.optInt("splash_skip_time", 0);
        this.Ztl = jSONObject.optInt("splash_image_count_down_time", 5);
        this.RMZ = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.gp = jSONObject.optBoolean("splash_close_on_click", false);
        this.lU = jSONObject.optBoolean("allow_mediaview_click", true);
        if (!ZAy(this.JXf)) {
            this.JXf = 1;
        }
        if (!ZAy(this.TH)) {
            this.TH = 1;
        }
        this.QgL = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    private static boolean ZAy(int i7) {
        return i7 == 1 || i7 == 2;
    }

    public void ZAy(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.hjQ = new ArrayList();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            try {
                this.hjQ.add(jSONArray.get(i7).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }

    public ed(String str, int i7) {
        this.ed = 1;
        this.JXf = 1;
        this.f18591pc = 2;
        this.ys = 1;
        this.HFI = 100;
        this.qQ = 0;
        this.CjQ = 2;
        this.JEb = 1;
        this.cMH = 3;
        this.par = 30;
        this.QgL = 30;
        this.TH = 1;
        this.bzE = 1;
        this.GEA = 2;
        this.NJ = 1500;
        this.uLe = 2;
        this.YF = 3500;
        this.blP = 0;
        this.VN = 5;
        this.nZD = false;
        this.lw = 0;
        this.ycf = 2;
        this.zJF = -1;
        this.Vgq = 0;
        this.uH = 0;
        this.Ztl = 5;
        this.lU = true;
        this.RMZ = false;
        this.gp = false;
        this.ms = -1;
        this.uBq = new JSONObject();
        this.ZAy = str;
        this.JXf = i7;
    }
}
