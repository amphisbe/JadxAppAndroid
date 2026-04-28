package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    private String HFI;
    private int JXf;
    private String ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private double f18546pc;
    private boolean ys;

    public boolean HFI() {
        return this.ys;
    }

    public int JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public int ed() {
        return this.ed;
    }

    public double pc() {
        return this.f18546pc;
    }

    public String qQ() {
        return this.HFI;
    }

    public boolean ys() {
        return !TextUtils.isEmpty(this.ZAy) && this.ed > 0 && this.JXf > 0;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(int i7) {
        this.JXf = i7;
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ed(String str) {
        this.HFI = str;
    }

    public void ZAy(boolean z3) {
        this.ys = z3;
    }
}
