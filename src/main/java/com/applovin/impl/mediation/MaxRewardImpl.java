package com.applovin.impl.mediation;

import com.applovin.mediation.MaxReward;

/* JADX INFO: loaded from: classes.dex */
public class MaxRewardImpl implements MaxReward {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14750b;

    private MaxRewardImpl(int i7, String str) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
        }
        this.f14749a = str;
        this.f14750b = i7;
    }

    public static MaxReward create(int i7, String str) {
        return new MaxRewardImpl(i7, str);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.f14750b;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.f14749a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MaxReward{amount=");
        sb2.append(this.f14750b);
        sb2.append(", label=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f14749a, "}");
    }
}
