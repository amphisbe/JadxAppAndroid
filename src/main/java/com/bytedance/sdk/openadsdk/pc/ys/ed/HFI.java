package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HFI implements JXf {
    private int JXf = 0;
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
            jSONObject.put("total_duration", this.ZAy);
            jSONObject.put("buffers_time", this.ed);
            jSONObject.put("video_backup", this.JXf);
        } catch (Throwable th) {
            VN.JXf("FeedOverModel", th.getMessage());
        }
    }
}
