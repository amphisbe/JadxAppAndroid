package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class OB {
    public long ZAy;
    private long ed;

    private OB(boolean z3) {
        if (z3) {
            ys();
        }
    }

    public static OB JXf() {
        return new OB(false);
    }

    public static OB ed() {
        return new OB(true);
    }

    public boolean HFI() {
        return this.ed > 0;
    }

    public long ZAy() {
        return this.ed;
    }

    public long pc() {
        return SystemClock.elapsedRealtime() - this.ed;
    }

    public String toString() {
        return String.valueOf(this.ZAy);
    }

    public void ys() {
        this.ZAy = System.currentTimeMillis();
        this.ed = SystemClock.elapsedRealtime();
    }

    public long ZAy(OB ob2) {
        return Math.abs(ob2.ed - this.ed);
    }
}
