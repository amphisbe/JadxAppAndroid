package com.bytedance.sdk.openadsdk.core.CjQ;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class lw implements com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf {
    private String HFI;
    private long ZAy = 0;
    private long ed = 0;
    private int JXf = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18472pc = null;
    private String ys = null;
    private final AtomicBoolean qQ = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
    public void ZAy(String str) {
        this.HFI = str;
        this.ZAy = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
    public void ed(String str) {
        this.ys = str;
        this.ed = SystemClock.elapsedRealtime();
        this.qQ.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
    public void ZAy(int i7, String str, String str2) {
        this.JXf = i7;
        this.f18472pc = str;
        this.ys = str2;
        this.ed = SystemClock.elapsedRealtime();
        this.qQ.set(false);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str) {
        if (this.qQ.get()) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, false, str, "success", this.ed - this.ZAy, this.ys, this.HFI, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, false, str, "fail", this.ed - this.ZAy, this.ys, this.HFI, this.JXf, this.f18472pc);
        }
    }
}
