package com.bytedance.sdk.component.HFI.ZAy.ys;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class ys implements Comparable<ys>, Runnable {
    private String JXf;
    private int ZAy = 5;
    private String ed = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public ys(String str) {
        this.JXf = str;
    }

    public void ZAy(int i7) {
        this.ZAy = i7;
    }

    public int ZAy() {
        return this.ZAy;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(ys ysVar) {
        if (ZAy() < ysVar.ZAy()) {
            return 1;
        }
        return ZAy() >= ysVar.ZAy() ? -1 : 0;
    }
}
