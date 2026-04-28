package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.JXf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy<T extends JXf> {
    private JSONObject JXf;
    private hjQ ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private T f18669pc;
    private boolean ys = false;

    public ZAy(hjQ hjq, String str, JSONObject jSONObject, T t10) {
        this.ZAy = hjq;
        this.ed = str;
        this.JXf = jSONObject;
        this.f18669pc = t10;
    }

    public JSONObject JXf() {
        if (this.JXf == null) {
            this.JXf = new JSONObject();
        }
        return this.JXf;
    }

    public hjQ ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public T pc() {
        return this.f18669pc;
    }

    public boolean ys() {
        return this.ys;
    }

    public void ZAy(boolean z3) {
        this.ys = z3;
    }
}
