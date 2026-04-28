package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JEb implements JXf {
    private final String ZAy;
    private final long ed;

    public JEb(String str, long j) {
        this.ZAy = str;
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
        } catch (Throwable th) {
            VN.JXf("LoadVideoCancelModel", th.getMessage());
        }
    }
}
