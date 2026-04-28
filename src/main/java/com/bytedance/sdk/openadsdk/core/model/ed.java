package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private String JXf;
    private String ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18550pc;
    private boolean ys;

    public JSONObject HFI() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PRIVACY_URL, this.JXf);
            jSONObject.put("privacy_title", this.f18550pc);
            jSONObject.put(MimeTypes.BASE_TYPE_TEXT, this.ed);
            jSONObject.put(RewardPlus.ICON, this.ZAy);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String JXf() {
        return this.JXf;
    }

    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.ZAy = jSONObject.optString(RewardPlus.ICON);
        this.ed = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        this.JXf = jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL);
        this.f18550pc = jSONObject.optString("privacy_title");
    }

    public String ed() {
        return this.ed;
    }

    public String pc() {
        return this.f18550pc;
    }

    public boolean ys() {
        return this.ys;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public void ZAy(boolean z3) {
        this.ys = z3;
    }
}
