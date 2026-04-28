package com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private String CjQ;
    private String HFI;
    private String JEb;
    private long JXf;
    private int QgL;
    private int TH;
    private int ZAy;
    private String cMH;
    private int ed;
    private double par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private double f16640pc;
    private String qQ;
    private String ys;
    private float bzE = -1.0f;
    private int GEA = 0;
    private int NJ = 0;
    private int uLe = 0;
    private int YF = 0;
    private int blP = 307200;
    private int VN = 1;

    public float CjQ() {
        return this.bzE;
    }

    public int GEA() {
        if (this.blP < 0) {
            this.blP = 307200;
        }
        long j = this.blP;
        long j9 = this.JXf;
        if (j > j9) {
            this.blP = (int) j9;
        }
        return this.blP;
    }

    public double HFI() {
        return this.f16640pc;
    }

    public String JEb() {
        return this.ys;
    }

    public int JXf() {
        return this.ed;
    }

    public int NJ() {
        return this.uLe;
    }

    public String QgL() {
        return this.CjQ;
    }

    public String TH() {
        return this.JEb;
    }

    public int VN() {
        return this.NJ;
    }

    public JSONObject YF() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", ed());
            jSONObject.put("cover_url", cMH());
            jSONObject.put("cover_width", JXf());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, QgL());
            jSONObject.put(BarrageMaskInfo.KEY_MASK_FILE_HASH, bzE());
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, JEb());
            jSONObject.put("size", ys());
            jSONObject.put("video_duration", HFI());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, par());
            jSONObject.put("playable_download_url", TH());
            jSONObject.put("if_playable_loading_show", blP());
            jSONObject.put("remove_loading_page_type", VN());
            jSONObject.put("fallback_endcard_judge", ZAy());
            jSONObject.put("video_preload_size", GEA());
            jSONObject.put("reward_video_cached_type", NJ());
            jSONObject.put("execute_cached_type", uLe());
            jSONObject.put("endcard_render", pc());
            jSONObject.put("replay_time", lw());
            jSONObject.put("play_speed_ratio", CjQ());
            if (qQ() > 0.0d) {
                jSONObject.put("start", qQ());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int ZAy() {
        return this.QgL;
    }

    public int blP() {
        return this.GEA;
    }

    public String bzE() {
        if (TextUtils.isEmpty(this.cMH)) {
            this.cMH = com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed.ZAy(this.qQ);
        }
        return this.cMH;
    }

    public String cMH() {
        return this.HFI;
    }

    public int ed() {
        return this.ZAy;
    }

    public int lw() {
        return this.VN;
    }

    public boolean nZD() {
        return this.uLe == 0;
    }

    public String par() {
        return this.qQ;
    }

    public int pc() {
        return this.TH;
    }

    public double qQ() {
        return this.par;
    }

    public int uLe() {
        return this.YF;
    }

    public long ys() {
        return this.JXf;
    }

    public void CjQ(int i7) {
        this.GEA = i7;
    }

    public void HFI(String str) {
        this.cMH = str;
    }

    public void JEb(int i7) {
        this.NJ = i7;
    }

    public void JXf(int i7) {
        this.ed = i7;
    }

    public void ZAy(int i7) {
        this.QgL = i7;
    }

    public void cMH(int i7) {
        this.VN = Math.min(4, Math.max(1, i7));
    }

    public void ed(int i7) {
        this.ZAy = i7;
    }

    public void pc(int i7) {
        this.TH = i7;
    }

    public void qQ(int i7) {
        this.YF = i7;
    }

    public void ys(String str) {
        this.JEb = str;
    }

    public void HFI(int i7) {
        this.uLe = i7;
    }

    public void JXf(String str) {
        this.qQ = str;
    }

    public void ZAy(long j) {
        this.JXf = j;
    }

    public void ed(String str) {
        this.HFI = str;
    }

    public void pc(String str) {
        this.CjQ = str;
    }

    public void ys(int i7) {
        this.blP = i7;
    }

    public void ZAy(double d9) {
        this.f16640pc = d9;
    }

    public void ZAy(String str) {
        this.ys = str;
    }
}
