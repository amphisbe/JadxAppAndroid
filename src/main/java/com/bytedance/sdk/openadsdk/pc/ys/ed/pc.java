package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pc implements JXf {
    public int JXf;
    public long ZAy;
    public long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public int f18673pc = 0;

    public void ZAy(long j) {
        this.ZAy = j;
    }

    public void ed(long j) {
        this.ed = j;
    }

    public void ZAy(int i7) {
        this.JXf = i7;
    }

    public void ed(int i7) {
        this.f18673pc = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.ZAy);
            jSONObject.put("buffers_time", this.ed);
            jSONObject.put("break_reason", this.JXf);
            jSONObject.put("video_backup", this.f18673pc);
        } catch (Throwable th) {
            VN.JXf("FeedBreakModel", th.getMessage());
        }
    }
}
