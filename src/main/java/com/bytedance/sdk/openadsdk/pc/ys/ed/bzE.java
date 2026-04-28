package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bzE implements JXf {
    private final int JXf;
    private long ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f18670pc;
    private final String ys;

    public bzE(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy) {
        this.JXf = zAy.ZAy();
        this.f18670pc = zAy.ed();
        this.ys = zAy.JXf();
    }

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
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.JXf);
            jSONObject.put("extra_error_code", this.f18670pc);
            jSONObject.put("error_message", this.ys);
        } catch (Throwable th) {
            VN.JXf("PlayErrorModel", th.getMessage());
        }
    }
}
