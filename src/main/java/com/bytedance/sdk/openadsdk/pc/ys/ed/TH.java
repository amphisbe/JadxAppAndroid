package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TH implements JXf {
    public long JXf;
    public long ZAy;
    public int ed;

    public void ZAy(long j) {
        this.ZAy = j;
    }

    public void ed(long j) {
        this.JXf = j;
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ZAy);
            jSONObject.put("buffers_count", this.ed);
            jSONObject.put("total_duration", this.JXf);
        } catch (Throwable th) {
            VN.JXf("PlayBufferModel", th.getMessage());
        }
    }
}
