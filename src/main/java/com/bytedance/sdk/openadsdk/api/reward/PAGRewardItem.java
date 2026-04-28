package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes.dex */
public class PAGRewardItem {
    private final int ZAy;
    private final String ed;

    public PAGRewardItem(int i7, String str) {
        this.ZAy = i7;
        this.ed = str;
    }

    public int getRewardAmount() {
        return this.ZAy;
    }

    public String getRewardName() {
        return this.ed;
    }
}
