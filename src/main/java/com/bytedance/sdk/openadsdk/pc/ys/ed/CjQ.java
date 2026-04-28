package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CjQ implements JXf {
    private int JXf;
    private long ZAy;
    private long ed;

    public void ZAy(long j) {
        this.ZAy = j;
    }

    public void ed(long j) {
        this.ed = j;
    }

    public void ZAy(int i7) {
        this.JXf = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.ZAy);
            jSONObject.put("video_cache_size", this.ed);
            jSONObject.put("is_auto_play", this.JXf);
        } catch (Throwable th) {
            VN.JXf("FeedPlayModel", th.getMessage());
        }
    }
}
