package com.bytedance.sdk.component.CjQ.ed;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public int JXf;
    public int ZAy;
    public int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public int f18117pc;

    public ZAy(int i7, int i9, int i10, int i11) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = i10;
        this.f18117pc = i11;
    }

    public JSONObject ZAy() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.ZAy);
            jSONObject.put("sdk_max_thread_num", this.ed);
            jSONObject.put("app_thread_num", this.JXf);
            jSONObject.put("app_max_thread_num", this.f18117pc);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
