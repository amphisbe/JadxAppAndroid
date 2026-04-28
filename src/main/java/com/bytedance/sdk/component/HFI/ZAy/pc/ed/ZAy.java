package com.bytedance.sdk.component.HFI.ZAy.pc.ed;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private int ZAy;
    private int ed;

    public ZAy(int i7, int i9, long j) {
        if (i9 < i7) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.ZAy = i7;
        this.ed = i9;
    }

    public static ZAy JXf() {
        return new ZAy(1, 100, 172800000L);
    }

    public static ZAy pc() {
        return new ZAy(1, 100, -1L);
    }

    public static ZAy ys() {
        return new ZAy(3, 100, 172800000L);
    }

    public int ZAy() {
        return this.ZAy;
    }

    public int ed() {
        return this.ed;
    }
}
