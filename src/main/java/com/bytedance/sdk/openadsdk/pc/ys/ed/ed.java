package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ed implements JXf {
    private int JXf;
    private long ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18672pc;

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
        this.f18672pc = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.ZAy);
            jSONObject.put("total_duration", this.ed);
            jSONObject.put("vbtt_skip_type", this.JXf);
            jSONObject.put("skip_reason", this.f18672pc);
        } catch (Throwable th) {
            VN.JXf("EndcardSkipModel", th.getMessage());
        }
    }
}
