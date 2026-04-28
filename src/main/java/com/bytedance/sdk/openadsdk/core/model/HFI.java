package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private int qQ;
    private String ZAy = "";
    private String ed = "";
    private String JXf = "";

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18534pc = "";
    private double ys = -1.0d;
    private int HFI = -1;

    public JSONObject CjQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, ed());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, HFI());
            jSONObject.put("comment_num", ys());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, ZAy());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, JXf());
            jSONObject.put("score", pc());
            jSONObject.put("app_category", qQ());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf(e2.toString(), new Object[0]);
        }
        return jSONObject;
    }

    public int HFI() {
        return this.qQ;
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

    public double pc() {
        return this.ys;
    }

    public String qQ() {
        return this.f18534pc;
    }

    public int ys() {
        return this.HFI;
    }

    public void JXf(String str) {
        this.JXf = str;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(String str) {
        this.ed = str;
    }

    public void pc(String str) {
        this.f18534pc = str;
    }

    public void ZAy(double d9) {
        if (d9 >= 1.0d && d9 <= 5.0d) {
            this.ys = d9;
        } else {
            this.ys = -1.0d;
        }
    }

    public void ed(int i7) {
        this.qQ = i7;
    }

    public void ZAy(int i7) {
        if (i7 <= 0) {
            this.HFI = -1;
        } else {
            this.HFI = i7;
        }
    }
}
