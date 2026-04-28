package com.bytedance.adsdk.ed.HFI;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private float ZAy;
    private int ed;

    public void ZAy(float f5) {
        float f10 = this.ZAy + f5;
        this.ZAy = f10;
        int i7 = this.ed + 1;
        this.ed = i7;
        if (i7 == Integer.MAX_VALUE) {
            this.ZAy = f10 / 2.0f;
            this.ed = i7 / 2;
        }
    }
}
