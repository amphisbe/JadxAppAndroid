package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QgL implements JXf {
    private long JXf;
    private String ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18668pc;

    public void JXf(long j) {
        this.f18668pc = j;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(long j) {
        this.JXf = j;
    }

    public void ZAy(long j) {
        this.ed = j;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ys.ed.JXf
    public void ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.ZAy);
            jSONObject.put("preload_size", this.ed);
            jSONObject.put("load_time", this.JXf);
            jSONObject.put("local_cache", this.f18668pc);
        } catch (Throwable th) {
            VN.JXf("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
