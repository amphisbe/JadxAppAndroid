package com.bytedance.sdk.openadsdk.GEA.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private String HFI;
    private String JXf;
    private String ZAy;
    private hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18300pc;
    private int qQ;
    private boolean ys;
    private int CjQ = 0;
    private int JEb = 0;

    public int CjQ() {
        return this.CjQ;
    }

    public String HFI() {
        return this.HFI;
    }

    public int JEb() {
        return this.JEb;
    }

    public String JXf() {
        hjQ hjq;
        if (TextUtils.isEmpty(this.JXf) && (hjq = this.ed) != null) {
            this.JXf = pOH.ZAy(hjq);
        }
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public hjQ ed() {
        return this.ed;
    }

    public int pc() {
        return this.f18300pc;
    }

    public int qQ() {
        return this.qQ;
    }

    public boolean ys() {
        return this.ys;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(String str) {
        this.JXf = str;
    }

    public void pc(int i7) {
        this.JEb = i7;
    }

    public void ZAy(hjQ hjq) {
        this.ed = hjq;
    }

    public void ed(int i7) {
        this.qQ = i7;
    }

    public void ZAy(int i7) {
        this.f18300pc = i7;
    }

    public void JXf(String str) {
        this.HFI = str;
    }

    public void ZAy(boolean z3) {
        this.ys = z3;
    }

    public void JXf(int i7) {
        this.CjQ = i7;
    }
}
