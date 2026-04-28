package com.example.shortsky.data;

import K9.w;
import Z1.a;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.applovin.sdk.AppLovinMediationProvider;
import com.example.shortsky.model.VideoRewardConfig;
import com.facebook.appevents.i;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0004*+,-B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J=\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u001eHÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006."}, d2 = {"Lcom/example/shortsky/data/DramaWatchRewardData;", "", "rewardRange", "Lcom/example/shortsky/data/DramaWatchRewardData$RewardRange;", "currStepReward", "Lcom/example/shortsky/data/DramaWatchRewardData$CurrStepReward;", "taskReward", "", "Lcom/example/shortsky/data/DramaWatchRewardData$TaskReward;", "watchDramaRewardSetting", "Lcom/example/shortsky/data/DramaWatchRewardData$RewardSetting;", "<init>", "(Lcom/example/shortsky/data/DramaWatchRewardData$RewardRange;Lcom/example/shortsky/data/DramaWatchRewardData$CurrStepReward;Ljava/util/List;Ljava/util/List;)V", "getRewardRange", "()Lcom/example/shortsky/data/DramaWatchRewardData$RewardRange;", "setRewardRange", "(Lcom/example/shortsky/data/DramaWatchRewardData$RewardRange;)V", "getCurrStepReward", "()Lcom/example/shortsky/data/DramaWatchRewardData$CurrStepReward;", "setCurrStepReward", "(Lcom/example/shortsky/data/DramaWatchRewardData$CurrStepReward;)V", "getTaskReward", "()Ljava/util/List;", "setTaskReward", "(Ljava/util/List;)V", "getWatchDramaRewardSetting", "setWatchDramaRewardSetting", "isReward", "", "getTotalReward", "", "isReceive", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "RewardRange", "CurrStepReward", "TaskReward", "RewardSetting", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDramaWatchRewardData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DramaWatchRewardData.kt\ncom/example/shortsky/data/DramaWatchRewardData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n774#2:90\n865#2,2:91\n*S KotlinDebug\n*F\n+ 1 DramaWatchRewardData.kt\ncom/example/shortsky/data/DramaWatchRewardData\n*L\n29#1:90\n29#1:91,2\n*E\n"})
public final /* data */ class DramaWatchRewardData {

    @InterfaceC0981b("curr_step_reward")
    private CurrStepReward currStepReward;

    @InterfaceC0981b("reward_range")
    private RewardRange rewardRange;

    @InterfaceC0981b("task_reward")
    private List<TaskReward> taskReward;

    @InterfaceC0981b("watch_drama_reward_setting")
    private List<RewardSetting> watchDramaRewardSetting;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/DramaWatchRewardData$CurrStepReward;", "", "step", "", "coin", "schedule", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getStep", "()Ljava/lang/String;", "setStep", "(Ljava/lang/String;)V", "getCoin", "setCoin", "getSchedule", "setSchedule", "getStatus", "()I", "setStatus", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CurrStepReward {

        @InterfaceC0981b("coin")
        private String coin;

        @InterfaceC0981b("schedule")
        private String schedule;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        @InterfaceC0981b("step")
        private String step;

        public CurrStepReward() {
            this(null, null, null, 0, 15, null);
        }

        public static /* synthetic */ CurrStepReward copy$default(CurrStepReward currStepReward, String str, String str2, String str3, int i7, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = currStepReward.step;
            }
            if ((i9 & 2) != 0) {
                str2 = currStepReward.coin;
            }
            if ((i9 & 4) != 0) {
                str3 = currStepReward.schedule;
            }
            if ((i9 & 8) != 0) {
                i7 = currStepReward.status;
            }
            return currStepReward.copy(str, str2, str3, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSchedule() {
            return this.schedule;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final CurrStepReward copy(String step, String coin, String schedule, int status) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            return new CurrStepReward(step, coin, schedule, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrStepReward)) {
                return false;
            }
            CurrStepReward currStepReward = (CurrStepReward) other;
            return Intrinsics.areEqual(this.step, currStepReward.step) && Intrinsics.areEqual(this.coin, currStepReward.coin) && Intrinsics.areEqual(this.schedule, currStepReward.schedule) && this.status == currStepReward.status;
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getSchedule() {
            return this.schedule;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getStep() {
            return this.step;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + AbstractC3879d.f(AbstractC3879d.f(this.step.hashCode() * 31, 31, this.coin), 31, this.schedule);
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setSchedule(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.schedule = str;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final void setStep(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.step = str;
        }

        public String toString() {
            String str = this.step;
            String str2 = this.coin;
            String str3 = this.schedule;
            int i7 = this.status;
            StringBuilder sbQ = a.q("CurrStepReward(step=", str, ", coin=", str2, ", schedule=");
            sbQ.append(str3);
            sbQ.append(", status=");
            sbQ.append(i7);
            sbQ.append(")");
            return sbQ.toString();
        }

        public CurrStepReward(String step, String coin, String schedule, int i7) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            this.step = step;
            this.coin = coin;
            this.schedule = schedule;
            this.status = i7;
        }

        public /* synthetic */ CurrStepReward(String str, String str2, String str3, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "0" : str, (i9 & 2) != 0 ? "0" : str2, (i9 & 4) != 0 ? "0" : str3, (i9 & 8) != 0 ? 0 : i7);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/DramaWatchRewardData$RewardRange;", "", "min", "", AppLovinMediationProvider.MAX, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMin", "()Ljava/lang/String;", "setMin", "(Ljava/lang/String;)V", "getMax", "setMax", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RewardRange {

        @InterfaceC0981b(AppLovinMediationProvider.MAX)
        private String max;

        @InterfaceC0981b("min")
        private String min;

        public RewardRange() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ RewardRange copy$default(RewardRange rewardRange, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = rewardRange.min;
            }
            if ((i7 & 2) != 0) {
                str2 = rewardRange.max;
            }
            return rewardRange.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMax() {
            return this.max;
        }

        public final RewardRange copy(String min, String max) {
            Intrinsics.checkNotNullParameter(min, "min");
            Intrinsics.checkNotNullParameter(max, "max");
            return new RewardRange(min, max);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardRange)) {
                return false;
            }
            RewardRange rewardRange = (RewardRange) other;
            return Intrinsics.areEqual(this.min, rewardRange.min) && Intrinsics.areEqual(this.max, rewardRange.max);
        }

        public final String getMax() {
            return this.max;
        }

        public final String getMin() {
            return this.min;
        }

        public int hashCode() {
            return this.max.hashCode() + (this.min.hashCode() * 31);
        }

        public final void setMax(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.max = str;
        }

        public final void setMin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.min = str;
        }

        public String toString() {
            return AbstractC4549a.i("RewardRange(min=", this.min, ", max=", this.max, ")");
        }

        public RewardRange(String min, String max) {
            Intrinsics.checkNotNullParameter(min, "min");
            Intrinsics.checkNotNullParameter(max, "max");
            this.min = min;
            this.max = max;
        }

        public /* synthetic */ RewardRange(String str, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "0" : str, (i7 & 2) != 0 ? "0" : str2);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/DramaWatchRewardData$RewardSetting;", "", "seconds", "", "coinMin", "coinMax", "turnAroundSecond", "<init>", "(IIII)V", "getSeconds", "()I", "setSeconds", "(I)V", "getCoinMin", "setCoinMin", "getCoinMax", "setCoinMax", "getTurnAroundSecond", "setTurnAroundSecond", "toRewardConfig", "Lcom/example/shortsky/model/VideoRewardConfig$RewardConfig;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RewardSetting {

        @InterfaceC0981b("coin_max")
        private int coinMax;

        @InterfaceC0981b("coin_min")
        private int coinMin;

        @InterfaceC0981b("seconds")
        private int seconds;

        @InterfaceC0981b("turn_around_second")
        private int turnAroundSecond;

        public RewardSetting() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ RewardSetting copy$default(RewardSetting rewardSetting, int i7, int i9, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i7 = rewardSetting.seconds;
            }
            if ((i12 & 2) != 0) {
                i9 = rewardSetting.coinMin;
            }
            if ((i12 & 4) != 0) {
                i10 = rewardSetting.coinMax;
            }
            if ((i12 & 8) != 0) {
                i11 = rewardSetting.turnAroundSecond;
            }
            return rewardSetting.copy(i7, i9, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSeconds() {
            return this.seconds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCoinMin() {
            return this.coinMin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCoinMax() {
            return this.coinMax;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTurnAroundSecond() {
            return this.turnAroundSecond;
        }

        public final RewardSetting copy(int seconds, int coinMin, int coinMax, int turnAroundSecond) {
            return new RewardSetting(seconds, coinMin, coinMax, turnAroundSecond);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardSetting)) {
                return false;
            }
            RewardSetting rewardSetting = (RewardSetting) other;
            return this.seconds == rewardSetting.seconds && this.coinMin == rewardSetting.coinMin && this.coinMax == rewardSetting.coinMax && this.turnAroundSecond == rewardSetting.turnAroundSecond;
        }

        public final int getCoinMax() {
            return this.coinMax;
        }

        public final int getCoinMin() {
            return this.coinMin;
        }

        public final int getSeconds() {
            return this.seconds;
        }

        public final int getTurnAroundSecond() {
            return this.turnAroundSecond;
        }

        public int hashCode() {
            return Integer.hashCode(this.turnAroundSecond) + e.a(this.coinMax, e.a(this.coinMin, Integer.hashCode(this.seconds) * 31, 31), 31);
        }

        public final void setCoinMax(int i7) {
            this.coinMax = i7;
        }

        public final void setCoinMin(int i7) {
            this.coinMin = i7;
        }

        public final void setSeconds(int i7) {
            this.seconds = i7;
        }

        public final void setTurnAroundSecond(int i7) {
            this.turnAroundSecond = i7;
        }

        public final VideoRewardConfig.RewardConfig toRewardConfig() {
            return new VideoRewardConfig.RewardConfig(this.seconds, this.coinMin, this.coinMax, this.turnAroundSecond);
        }

        public String toString() {
            int i7 = this.seconds;
            int i9 = this.coinMin;
            int i10 = this.coinMax;
            int i11 = this.turnAroundSecond;
            StringBuilder sbS = AbstractC3879d.s("RewardSetting(seconds=", i7, ", coinMin=", i9, ", coinMax=");
            sbS.append(i10);
            sbS.append(", turnAroundSecond=");
            sbS.append(i11);
            sbS.append(")");
            return sbS.toString();
        }

        public RewardSetting(int i7, int i9, int i10, int i11) {
            this.seconds = i7;
            this.coinMin = i9;
            this.coinMax = i10;
            this.turnAroundSecond = i11;
        }

        public /* synthetic */ RewardSetting(int i7, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/DramaWatchRewardData$TaskReward;", "", "step", "", "coin", NotificationCompat.CATEGORY_STATUS, "", "schedule", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getStep", "()Ljava/lang/String;", "setStep", "(Ljava/lang/String;)V", "getCoin", "setCoin", "getStatus", "()I", "setStatus", "(I)V", "getSchedule", "setSchedule", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TaskReward {

        @InterfaceC0981b("coin")
        private String coin;

        @InterfaceC0981b("schedule")
        private String schedule;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        @InterfaceC0981b("step")
        private String step;

        public TaskReward() {
            this(null, null, 0, null, 15, null);
        }

        public static /* synthetic */ TaskReward copy$default(TaskReward taskReward, String str, String str2, int i7, String str3, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = taskReward.step;
            }
            if ((i9 & 2) != 0) {
                str2 = taskReward.coin;
            }
            if ((i9 & 4) != 0) {
                i7 = taskReward.status;
            }
            if ((i9 & 8) != 0) {
                str3 = taskReward.schedule;
            }
            return taskReward.copy(str, str2, i7, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSchedule() {
            return this.schedule;
        }

        public final TaskReward copy(String step, String coin, int status, String schedule) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            return new TaskReward(step, coin, status, schedule);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskReward)) {
                return false;
            }
            TaskReward taskReward = (TaskReward) other;
            return Intrinsics.areEqual(this.step, taskReward.step) && Intrinsics.areEqual(this.coin, taskReward.coin) && this.status == taskReward.status && Intrinsics.areEqual(this.schedule, taskReward.schedule);
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getSchedule() {
            return this.schedule;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getStep() {
            return this.step;
        }

        public int hashCode() {
            return this.schedule.hashCode() + e.a(this.status, AbstractC3879d.f(this.step.hashCode() * 31, 31, this.coin), 31);
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setSchedule(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.schedule = str;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final void setStep(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.step = str;
        }

        public String toString() {
            String str = this.step;
            String str2 = this.coin;
            int i7 = this.status;
            String str3 = this.schedule;
            StringBuilder sbQ = a.q("TaskReward(step=", str, ", coin=", str2, ", status=");
            sbQ.append(i7);
            sbQ.append(", schedule=");
            sbQ.append(str3);
            sbQ.append(")");
            return sbQ.toString();
        }

        public TaskReward(String step, String coin, int i7, String schedule) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            this.step = step;
            this.coin = coin;
            this.status = i7;
            this.schedule = schedule;
        }

        public /* synthetic */ TaskReward(String str, String str2, int i7, String str3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "0" : str, (i9 & 2) != 0 ? "0" : str2, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? "0" : str3);
        }
    }

    public DramaWatchRewardData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DramaWatchRewardData copy$default(DramaWatchRewardData dramaWatchRewardData, RewardRange rewardRange, CurrStepReward currStepReward, List list, List list2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            rewardRange = dramaWatchRewardData.rewardRange;
        }
        if ((i7 & 2) != 0) {
            currStepReward = dramaWatchRewardData.currStepReward;
        }
        if ((i7 & 4) != 0) {
            list = dramaWatchRewardData.taskReward;
        }
        if ((i7 & 8) != 0) {
            list2 = dramaWatchRewardData.watchDramaRewardSetting;
        }
        return dramaWatchRewardData.copy(rewardRange, currStepReward, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RewardRange getRewardRange() {
        return this.rewardRange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CurrStepReward getCurrStepReward() {
        return this.currStepReward;
    }

    public final List<TaskReward> component3() {
        return this.taskReward;
    }

    public final List<RewardSetting> component4() {
        return this.watchDramaRewardSetting;
    }

    public final DramaWatchRewardData copy(RewardRange rewardRange, CurrStepReward currStepReward, List<TaskReward> taskReward, List<RewardSetting> watchDramaRewardSetting) {
        Intrinsics.checkNotNullParameter(rewardRange, "rewardRange");
        Intrinsics.checkNotNullParameter(currStepReward, "currStepReward");
        Intrinsics.checkNotNullParameter(taskReward, "taskReward");
        Intrinsics.checkNotNullParameter(watchDramaRewardSetting, "watchDramaRewardSetting");
        return new DramaWatchRewardData(rewardRange, currStepReward, taskReward, watchDramaRewardSetting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaWatchRewardData)) {
            return false;
        }
        DramaWatchRewardData dramaWatchRewardData = (DramaWatchRewardData) other;
        return Intrinsics.areEqual(this.rewardRange, dramaWatchRewardData.rewardRange) && Intrinsics.areEqual(this.currStepReward, dramaWatchRewardData.currStepReward) && Intrinsics.areEqual(this.taskReward, dramaWatchRewardData.taskReward) && Intrinsics.areEqual(this.watchDramaRewardSetting, dramaWatchRewardData.watchDramaRewardSetting);
    }

    public final CurrStepReward getCurrStepReward() {
        return this.currStepReward;
    }

    public final RewardRange getRewardRange() {
        return this.rewardRange;
    }

    public final List<TaskReward> getTaskReward() {
        return this.taskReward;
    }

    public final int getTotalReward() {
        List<TaskReward> list = this.taskReward;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((TaskReward) obj).getStatus() != 1) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iD = 0;
        while (it.hasNext()) {
            iD += i.D(((TaskReward) it.next()).getCoin());
        }
        return iD;
    }

    public final List<RewardSetting> getWatchDramaRewardSetting() {
        return this.watchDramaRewardSetting;
    }

    public int hashCode() {
        return this.watchDramaRewardSetting.hashCode() + AbstractC4549a.d(this.taskReward, (this.currStepReward.hashCode() + (this.rewardRange.hashCode() * 31)) * 31, 31);
    }

    public final boolean isReceive() {
        return this.currStepReward.getStatus() == 2;
    }

    public final boolean isReward() {
        return (i.D(this.rewardRange.getMin()) != 0 || i.D(this.rewardRange.getMax()) != 0) && !(getTotalReward() == 0);
    }

    public final void setCurrStepReward(CurrStepReward currStepReward) {
        Intrinsics.checkNotNullParameter(currStepReward, "<set-?>");
        this.currStepReward = currStepReward;
    }

    public final void setRewardRange(RewardRange rewardRange) {
        Intrinsics.checkNotNullParameter(rewardRange, "<set-?>");
        this.rewardRange = rewardRange;
    }

    public final void setTaskReward(List<TaskReward> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.taskReward = list;
    }

    public final void setWatchDramaRewardSetting(List<RewardSetting> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.watchDramaRewardSetting = list;
    }

    public String toString() {
        return "DramaWatchRewardData(rewardRange=" + this.rewardRange + ", currStepReward=" + this.currStepReward + ", taskReward=" + this.taskReward + ", watchDramaRewardSetting=" + this.watchDramaRewardSetting + ")";
    }

    public DramaWatchRewardData(RewardRange rewardRange, CurrStepReward currStepReward, List<TaskReward> taskReward, List<RewardSetting> watchDramaRewardSetting) {
        Intrinsics.checkNotNullParameter(rewardRange, "rewardRange");
        Intrinsics.checkNotNullParameter(currStepReward, "currStepReward");
        Intrinsics.checkNotNullParameter(taskReward, "taskReward");
        Intrinsics.checkNotNullParameter(watchDramaRewardSetting, "watchDramaRewardSetting");
        this.rewardRange = rewardRange;
        this.currStepReward = currStepReward;
        this.taskReward = taskReward;
        this.watchDramaRewardSetting = watchDramaRewardSetting;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DramaWatchRewardData(RewardRange rewardRange, CurrStepReward currStepReward, List list, List list2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        rewardRange = (i7 & 1) != 0 ? new RewardRange(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : rewardRange;
        currStepReward = (i7 & 2) != 0 ? new CurrStepReward(null, null, null, 0, 15, null) : currStepReward;
        int i9 = i7 & 4;
        w wVar = w.f4882a;
        this(rewardRange, currStepReward, i9 != 0 ? wVar : list, (i7 & 8) != 0 ? wVar : list2);
    }
}
