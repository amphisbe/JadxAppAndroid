package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cMH implements JXf {
    private String HFI;
    private long JXf;
    private String ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18671pc;
    private String ys;

    public void JXf(String str) {
        this.HFI = str;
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

    public void ed(String str) {
        this.ys = str;
    }

    public void ZAy(int i7) {
        this.f18671pc = i7;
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
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.f18671pc);
            jSONObject.put("error_message", this.ys);
            jSONObject.put("error_message_server", this.HFI);
        } catch (Throwable th) {
            VN.JXf("LoadVideoErrorModel", th.getMessage());
        }
    }
}
