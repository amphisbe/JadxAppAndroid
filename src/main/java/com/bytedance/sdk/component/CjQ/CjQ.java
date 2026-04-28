package com.bytedance.sdk.component.CjQ;

/* JADX INFO: loaded from: classes.dex */
public abstract class CjQ implements Comparable<CjQ>, Runnable {
    private int ZAy;
    private String ed;

    public CjQ(String str, int i7) {
        this.ZAy = 0;
        this.ZAy = i7 == 0 ? 5 : i7;
        this.ed = str;
    }

    public String getName() {
        return this.ed;
    }

    public int getPriority() {
        return this.ZAy;
    }

    public void setPriority(int i7) {
        this.ZAy = i7;
    }

    @Override // java.lang.Comparable
    public int compareTo(CjQ cjQ) {
        if (getPriority() < cjQ.getPriority()) {
            return 1;
        }
        return getPriority() >= cjQ.getPriority() ? -1 : 0;
    }

    public CjQ(String str) {
        this.ZAy = 5;
        this.ed = str;
    }
}
