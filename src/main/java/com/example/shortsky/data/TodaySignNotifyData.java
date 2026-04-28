package com.example.shortsky.data;

import Z1.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/example/shortsky/data/TodaySignNotifyData;", "", "reward", "", "isSign", "", "<init>", "(Ljava/lang/String;Z)V", "getReward", "()Ljava/lang/String;", "()Z", "rewardStr", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TodaySignNotifyData {
    private final boolean isSign;
    private final String reward;

    public TodaySignNotifyData(String reward, boolean z3) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        this.reward = reward;
        this.isSign = z3;
    }

    public static /* synthetic */ TodaySignNotifyData copy$default(TodaySignNotifyData todaySignNotifyData, String str, boolean z3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = todaySignNotifyData.reward;
        }
        if ((i7 & 2) != 0) {
            z3 = todaySignNotifyData.isSign;
        }
        return todaySignNotifyData.copy(str, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSign() {
        return this.isSign;
    }

    public final TodaySignNotifyData copy(String reward, boolean isSign) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        return new TodaySignNotifyData(reward, isSign);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaySignNotifyData)) {
            return false;
        }
        TodaySignNotifyData todaySignNotifyData = (TodaySignNotifyData) other;
        return Intrinsics.areEqual(this.reward, todaySignNotifyData.reward) && this.isSign == todaySignNotifyData.isSign;
    }

    public final String getReward() {
        return this.reward;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSign) + (this.reward.hashCode() * 31);
    }

    public final boolean isSign() {
        return this.isSign;
    }

    public final String rewardStr() {
        return a.l("+", this.reward);
    }

    public String toString() {
        return "TodaySignNotifyData(reward=" + this.reward + ", isSign=" + this.isSign + ")";
    }
}
