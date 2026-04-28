package com.example.shortsky.model;

import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/model/WatchRewardModel;", "", "coinsMin", "", "coinsMax", "totalTime", "showReceiveBtn", "", "isReward", "totalMax", "<init>", "(IIIZZI)V", "getCoinsMin", "()I", "getCoinsMax", "getTotalTime", "getShowReceiveBtn", "()Z", "getTotalMax", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchRewardModel {
    private final int coinsMax;
    private final int coinsMin;
    private final boolean isReward;
    private final boolean showReceiveBtn;
    private final int totalMax;
    private final int totalTime;

    public WatchRewardModel(int i7, int i9, int i10, boolean z3, boolean z7, int i11) {
        this.coinsMin = i7;
        this.coinsMax = i9;
        this.totalTime = i10;
        this.showReceiveBtn = z3;
        this.isReward = z7;
        this.totalMax = i11;
    }

    public static /* synthetic */ WatchRewardModel copy$default(WatchRewardModel watchRewardModel, int i7, int i9, int i10, boolean z3, boolean z7, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i7 = watchRewardModel.coinsMin;
        }
        if ((i12 & 2) != 0) {
            i9 = watchRewardModel.coinsMax;
        }
        int i13 = i9;
        if ((i12 & 4) != 0) {
            i10 = watchRewardModel.totalTime;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            z3 = watchRewardModel.showReceiveBtn;
        }
        boolean z10 = z3;
        if ((i12 & 16) != 0) {
            z7 = watchRewardModel.isReward;
        }
        boolean z11 = z7;
        if ((i12 & 32) != 0) {
            i11 = watchRewardModel.totalMax;
        }
        return watchRewardModel.copy(i7, i13, i14, z10, z11, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoinsMin() {
        return this.coinsMin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoinsMax() {
        return this.coinsMax;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalTime() {
        return this.totalTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowReceiveBtn() {
        return this.showReceiveBtn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsReward() {
        return this.isReward;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalMax() {
        return this.totalMax;
    }

    public final WatchRewardModel copy(int coinsMin, int coinsMax, int totalTime, boolean showReceiveBtn, boolean isReward, int totalMax) {
        return new WatchRewardModel(coinsMin, coinsMax, totalTime, showReceiveBtn, isReward, totalMax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchRewardModel)) {
            return false;
        }
        WatchRewardModel watchRewardModel = (WatchRewardModel) other;
        return this.coinsMin == watchRewardModel.coinsMin && this.coinsMax == watchRewardModel.coinsMax && this.totalTime == watchRewardModel.totalTime && this.showReceiveBtn == watchRewardModel.showReceiveBtn && this.isReward == watchRewardModel.isReward && this.totalMax == watchRewardModel.totalMax;
    }

    public final int getCoinsMax() {
        return this.coinsMax;
    }

    public final int getCoinsMin() {
        return this.coinsMin;
    }

    public final boolean getShowReceiveBtn() {
        return this.showReceiveBtn;
    }

    public final int getTotalMax() {
        return this.totalMax;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalMax) + e.b(e.b(e.a(this.totalTime, e.a(this.coinsMax, Integer.hashCode(this.coinsMin) * 31, 31), 31), 31, this.showReceiveBtn), 31, this.isReward);
    }

    public final boolean isReward() {
        return this.isReward;
    }

    public String toString() {
        int i7 = this.coinsMin;
        int i9 = this.coinsMax;
        int i10 = this.totalTime;
        boolean z3 = this.showReceiveBtn;
        boolean z7 = this.isReward;
        int i11 = this.totalMax;
        StringBuilder sbS = AbstractC3879d.s("WatchRewardModel(coinsMin=", i7, ", coinsMax=", i9, ", totalTime=");
        sbS.append(i10);
        sbS.append(", showReceiveBtn=");
        sbS.append(z3);
        sbS.append(", isReward=");
        sbS.append(z7);
        sbS.append(", totalMax=");
        sbS.append(i11);
        sbS.append(")");
        return sbS.toString();
    }
}
