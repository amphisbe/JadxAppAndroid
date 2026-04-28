package com.example.shortsky.model;

import J9.j;
import K9.F;
import K9.w;
import Y9.e;
import aa.C0710f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/example/shortsky/model/VideoRewardConfig;", "", "coinsMax", "", "currStepRewardCoin", "configList", "", "Lcom/example/shortsky/model/VideoRewardConfig$RewardConfig;", "<init>", "(IILjava/util/List;)V", "getCoinsMax", "()I", "getCurrStepRewardCoin", "getConfigList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RewardConfig", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoRewardConfig {
    private final int coinsMax;
    private final List<RewardConfig> configList;
    private final int currStepRewardCoin;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u00192\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J1\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006)"}, d2 = {"Lcom/example/shortsky/model/VideoRewardConfig$RewardConfig;", "", "time", "", "coinsMin", "coinsMax", "lapTime", "<init>", "(IIII)V", "getTime", "()I", "getCoinsMin", "getCoinsMax", "getLapTime", "coins", "getCoins", "setCoins", "(I)V", "coinsMilliseconds", "", "getCoinsMilliseconds", "()F", "setCoinsMilliseconds", "(F)V", "getLapTimeAndCoins", "", "", "minInput", "maxInput", "minOutput", "maxOutput", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RewardConfig {
        private int coins;
        private final int coinsMax;
        private float coinsMilliseconds;
        private final int coinsMin;
        private final int lapTime;
        private final int time;

        public RewardConfig() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ RewardConfig copy$default(RewardConfig rewardConfig, int i7, int i9, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i7 = rewardConfig.time;
            }
            if ((i12 & 2) != 0) {
                i9 = rewardConfig.coinsMin;
            }
            if ((i12 & 4) != 0) {
                i10 = rewardConfig.coinsMax;
            }
            if ((i12 & 8) != 0) {
                i11 = rewardConfig.lapTime;
            }
            return rewardConfig.copy(i7, i9, i10, i11);
        }

        public static /* synthetic */ Map getLapTimeAndCoins$default(RewardConfig rewardConfig, int i7, int i9, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 4;
            }
            if ((i12 & 8) != 0) {
                i11 = 8;
            }
            return rewardConfig.getLapTimeAndCoins(i7, i9, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCoinsMin() {
            return this.coinsMin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCoinsMax() {
            return this.coinsMax;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLapTime() {
            return this.lapTime;
        }

        public final RewardConfig copy(int time, int coinsMin, int coinsMax, int lapTime) {
            return new RewardConfig(time, coinsMin, coinsMax, lapTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardConfig)) {
                return false;
            }
            RewardConfig rewardConfig = (RewardConfig) other;
            return this.time == rewardConfig.time && this.coinsMin == rewardConfig.coinsMin && this.coinsMax == rewardConfig.coinsMax && this.lapTime == rewardConfig.lapTime;
        }

        public final int getCoins() {
            return this.coins;
        }

        public final int getCoinsMax() {
            return this.coinsMax;
        }

        public final float getCoinsMilliseconds() {
            return this.coinsMilliseconds;
        }

        public final int getCoinsMin() {
            return this.coinsMin;
        }

        public final int getLapTime() {
            return this.lapTime;
        }

        public final Map<String, Integer> getLapTimeAndCoins(int minInput, int maxInput, int minOutput, int maxOutput) {
            int iH = S3.b.H(e.f8659a, new C0710f(minInput, maxInput, 1));
            return F.C(new j("conis", Integer.valueOf(iH)), new j("lapTime", Integer.valueOf(maxOutput - (((maxOutput - minOutput) * (iH - minInput)) / (maxInput - minInput)))));
        }

        public final int getTime() {
            return this.time;
        }

        public int hashCode() {
            return Integer.hashCode(this.lapTime) + com.mbridge.msdk.video.bt.component.e.a(this.coinsMax, com.mbridge.msdk.video.bt.component.e.a(this.coinsMin, Integer.hashCode(this.time) * 31, 31), 31);
        }

        public final void setCoins(int i7) {
            this.coins = i7;
        }

        public final void setCoinsMilliseconds(float f5) {
            this.coinsMilliseconds = f5;
        }

        public String toString() {
            int i7 = this.time;
            int i9 = this.coinsMin;
            int i10 = this.coinsMax;
            int i11 = this.lapTime;
            StringBuilder sbS = AbstractC3879d.s("RewardConfig(time=", i7, ", coinsMin=", i9, ", coinsMax=");
            sbS.append(i10);
            sbS.append(", lapTime=");
            sbS.append(i11);
            sbS.append(")");
            return sbS.toString();
        }

        public RewardConfig(int i7, int i9, int i10, int i11) {
            this.time = i7;
            this.coinsMin = i9;
            this.coinsMax = i10;
            this.lapTime = i11;
            int iH = S3.b.H(e.f8659a, new C0710f(i9, i10, 1));
            this.coins = iH;
            this.coinsMilliseconds = iH / (i7 * 1000);
        }

        public /* synthetic */ RewardConfig(int i7, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 8 : i11);
        }
    }

    public VideoRewardConfig() {
        this(0, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoRewardConfig copy$default(VideoRewardConfig videoRewardConfig, int i7, int i9, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = videoRewardConfig.coinsMax;
        }
        if ((i10 & 2) != 0) {
            i9 = videoRewardConfig.currStepRewardCoin;
        }
        if ((i10 & 4) != 0) {
            list = videoRewardConfig.configList;
        }
        return videoRewardConfig.copy(i7, i9, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoinsMax() {
        return this.coinsMax;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurrStepRewardCoin() {
        return this.currStepRewardCoin;
    }

    public final List<RewardConfig> component3() {
        return this.configList;
    }

    public final VideoRewardConfig copy(int coinsMax, int currStepRewardCoin, List<RewardConfig> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        return new VideoRewardConfig(coinsMax, currStepRewardCoin, configList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoRewardConfig)) {
            return false;
        }
        VideoRewardConfig videoRewardConfig = (VideoRewardConfig) other;
        return this.coinsMax == videoRewardConfig.coinsMax && this.currStepRewardCoin == videoRewardConfig.currStepRewardCoin && Intrinsics.areEqual(this.configList, videoRewardConfig.configList);
    }

    public final int getCoinsMax() {
        return this.coinsMax;
    }

    public final List<RewardConfig> getConfigList() {
        return this.configList;
    }

    public final int getCurrStepRewardCoin() {
        return this.currStepRewardCoin;
    }

    public int hashCode() {
        return this.configList.hashCode() + com.mbridge.msdk.video.bt.component.e.a(this.currStepRewardCoin, Integer.hashCode(this.coinsMax) * 31, 31);
    }

    public String toString() {
        int i7 = this.coinsMax;
        int i9 = this.currStepRewardCoin;
        List<RewardConfig> list = this.configList;
        StringBuilder sbS = AbstractC3879d.s("VideoRewardConfig(coinsMax=", i7, ", currStepRewardCoin=", i9, ", configList=");
        sbS.append(list);
        sbS.append(")");
        return sbS.toString();
    }

    public VideoRewardConfig(int i7, int i9, List<RewardConfig> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        this.coinsMax = i7;
        this.currStepRewardCoin = i9;
        this.configList = configList;
    }

    public /* synthetic */ VideoRewardConfig(int i7, int i9, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? w.f4882a : list);
    }
}
