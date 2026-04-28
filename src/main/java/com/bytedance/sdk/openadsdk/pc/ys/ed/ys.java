package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ys implements JXf {
    private long ZAy;
    private long ed;

    public void ZAy(long j) {
        this.ZAy = j;
    }

    public void ed(long j) {
        this.ed = j;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ZAy);
            jSONObject.put("total_duration", this.ed);
        } catch (Throwable th) {
            VN.JXf("FeedContinueModel", th.getMessage());
        }
    }
}
