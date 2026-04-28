package com.bytedance.vcloud.networkpredictor;

import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedPredictorResultItem {
    private float mbandwidth;
    private String mhost;
    private String mloadType;
    private int mtrackType;

    public SpeedPredictorResultItem(String str, String str2, float f5, int i7) {
        this.mloadType = str;
        this.mhost = str2;
        this.mbandwidth = f5;
        this.mtrackType = i7;
    }

    public float getBandwidth() {
        return this.mbandwidth;
    }

    public String getHost() {
        return this.mhost;
    }

    public String getLoadType() {
        return this.mloadType;
    }

    public int getTrackType() {
        return this.mtrackType;
    }

    public void setBandwidth(float f5) {
        this.mbandwidth = f5;
    }

    public void setHost(String str) {
        this.mhost = str;
    }

    public void setLoadType(String str) {
        this.mloadType = str;
    }

    public void setTrackType(int i7) {
        this.mtrackType = i7;
    }

    public JSONObject toJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.mloadType;
            if (str != null) {
                jSONObject.put("loadType", str);
            }
            String str2 = this.mhost;
            if (str2 != null) {
                jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, str2);
            }
            jSONObject.put("bandwidth", this.mbandwidth);
            jSONObject.put("trackType", this.mtrackType);
            return jSONObject;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
