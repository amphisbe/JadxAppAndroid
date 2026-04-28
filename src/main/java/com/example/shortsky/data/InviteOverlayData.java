package com.example.shortsky.data;

import K9.w;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J-\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/example/shortsky/data/InviteOverlayData;", "", "rewardList", "", "Lcom/example/shortsky/data/InviteOverlayData$Reward;", "schedule", "Lcom/example/shortsky/data/InviteOverlayData$Schedule;", "totalInviteCount", "", "<init>", "(Ljava/util/List;Lcom/example/shortsky/data/InviteOverlayData$Schedule;Ljava/lang/String;)V", "getRewardList", "()Ljava/util/List;", "setRewardList", "(Ljava/util/List;)V", "getSchedule", "()Lcom/example/shortsky/data/InviteOverlayData$Schedule;", "setSchedule", "(Lcom/example/shortsky/data/InviteOverlayData$Schedule;)V", "getTotalInviteCount", "()Ljava/lang/String;", "setTotalInviteCount", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Reward", "Schedule", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InviteOverlayData {

    @InterfaceC0981b("reward_list")
    private List<Reward> rewardList;

    @InterfaceC0981b("schedule")
    private Schedule schedule;

    @InterfaceC0981b("total_invite_count")
    private String totalInviteCount;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002*+B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006,"}, d2 = {"Lcom/example/shortsky/data/InviteOverlayData$Reward;", "", "step", "", CampaignEx.JSON_KEY_TITLE, "Lcom/example/shortsky/data/InviteOverlayData$Reward$Title;", CampaignEx.JSON_KEY_DESC, "", "reward", "Lcom/example/shortsky/data/InviteOverlayData$Reward$Reward;", NotificationCompat.CATEGORY_STATUS, "<init>", "(ILcom/example/shortsky/data/InviteOverlayData$Reward$Title;Ljava/lang/String;Lcom/example/shortsky/data/InviteOverlayData$Reward$Reward;I)V", "getStep", "()I", "setStep", "(I)V", "getTitle", "()Lcom/example/shortsky/data/InviteOverlayData$Reward$Title;", "setTitle", "(Lcom/example/shortsky/data/InviteOverlayData$Reward$Title;)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getReward", "()Lcom/example/shortsky/data/InviteOverlayData$Reward$Reward;", "setReward", "(Lcom/example/shortsky/data/InviteOverlayData$Reward$Reward;)V", "getStatus", "setStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Title", "Reward", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Reward {

        @InterfaceC0981b(CampaignEx.JSON_KEY_DESC)
        private String desc;

        @InterfaceC0981b("reward")
        private C0167Reward reward;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        @InterfaceC0981b("step")
        private int step;

        @InterfaceC0981b(CampaignEx.JSON_KEY_TITLE)
        private Title title;

        /* JADX INFO: renamed from: com.example.shortsky.data.InviteOverlayData$Reward$Reward, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/InviteOverlayData$Reward$Reward;", "", "vipDays", "", "coin", "<init>", "(II)V", "getVipDays", "()I", "setVipDays", "(I)V", "getCoin", "setCoin", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class C0167Reward {

            @InterfaceC0981b("coin")
            private int coin;

            @InterfaceC0981b("vip_days")
            private int vipDays;

            /* JADX WARN: Illegal instructions before constructor call */
            public C0167Reward() {
                int i7 = 0;
                this(i7, i7, 3, null);
            }

            public static /* synthetic */ C0167Reward copy$default(C0167Reward c0167Reward, int i7, int i9, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    i7 = c0167Reward.vipDays;
                }
                if ((i10 & 2) != 0) {
                    i9 = c0167Reward.coin;
                }
                return c0167Reward.copy(i7, i9);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getVipDays() {
                return this.vipDays;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getCoin() {
                return this.coin;
            }

            public final C0167Reward copy(int vipDays, int coin) {
                return new C0167Reward(vipDays, coin);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0167Reward)) {
                    return false;
                }
                C0167Reward c0167Reward = (C0167Reward) other;
                return this.vipDays == c0167Reward.vipDays && this.coin == c0167Reward.coin;
            }

            public final int getCoin() {
                return this.coin;
            }

            public final int getVipDays() {
                return this.vipDays;
            }

            public int hashCode() {
                return Integer.hashCode(this.coin) + (Integer.hashCode(this.vipDays) * 31);
            }

            public final void setCoin(int i7) {
                this.coin = i7;
            }

            public final void setVipDays(int i7) {
                this.vipDays = i7;
            }

            public String toString() {
                return AbstractC4549a.f("Reward(vipDays=", this.vipDays, ", coin=", this.coin, ")");
            }

            public C0167Reward(int i7, int i9) {
                this.vipDays = i7;
                this.coin = i9;
            }

            public /* synthetic */ C0167Reward(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/example/shortsky/data/InviteOverlayData$Reward$Title;", "", RightFloatData.TYPE_VIP, "", "coin", "", "<init>", "(Ljava/lang/String;I)V", "getVip", "()Ljava/lang/String;", "setVip", "(Ljava/lang/String;)V", "getCoin", "()I", "setCoin", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Title {

            @InterfaceC0981b("coin")
            private int coin;

            @InterfaceC0981b(RightFloatData.TYPE_VIP)
            private String vip;

            public Title() {
                this(null, 0, 3, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Title copy$default(Title title, String str, int i7, int i9, Object obj) {
                if ((i9 & 1) != 0) {
                    str = title.vip;
                }
                if ((i9 & 2) != 0) {
                    i7 = title.coin;
                }
                return title.copy(str, i7);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getVip() {
                return this.vip;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getCoin() {
                return this.coin;
            }

            public final Title copy(String vip, int coin) {
                Intrinsics.checkNotNullParameter(vip, "vip");
                return new Title(vip, coin);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Title)) {
                    return false;
                }
                Title title = (Title) other;
                return Intrinsics.areEqual(this.vip, title.vip) && this.coin == title.coin;
            }

            public final int getCoin() {
                return this.coin;
            }

            public final String getVip() {
                return this.vip;
            }

            public int hashCode() {
                return Integer.hashCode(this.coin) + (this.vip.hashCode() * 31);
            }

            public final void setCoin(int i7) {
                this.coin = i7;
            }

            public final void setVip(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.vip = str;
            }

            public String toString() {
                return "Title(vip=" + this.vip + ", coin=" + this.coin + ")";
            }

            public Title(String vip, int i7) {
                Intrinsics.checkNotNullParameter(vip, "vip");
                this.vip = vip;
                this.coin = i7;
            }

            public /* synthetic */ Title(String str, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
                this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? 0 : i7);
            }
        }

        public Reward() {
            this(0, null, null, null, 0, 31, null);
        }

        public static /* synthetic */ Reward copy$default(Reward reward, int i7, Title title, String str, C0167Reward c0167Reward, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = reward.step;
            }
            if ((i10 & 2) != 0) {
                title = reward.title;
            }
            Title title2 = title;
            if ((i10 & 4) != 0) {
                str = reward.desc;
            }
            String str2 = str;
            if ((i10 & 8) != 0) {
                c0167Reward = reward.reward;
            }
            C0167Reward c0167Reward2 = c0167Reward;
            if ((i10 & 16) != 0) {
                i9 = reward.status;
            }
            return reward.copy(i7, title2, str2, c0167Reward2, i9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final C0167Reward getReward() {
            return this.reward;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final Reward copy(int step, Title title, String desc, C0167Reward reward, int status) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(reward, "reward");
            return new Reward(step, title, desc, reward, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reward)) {
                return false;
            }
            Reward reward = (Reward) other;
            return this.step == reward.step && Intrinsics.areEqual(this.title, reward.title) && Intrinsics.areEqual(this.desc, reward.desc) && Intrinsics.areEqual(this.reward, reward.reward) && this.status == reward.status;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final C0167Reward getReward() {
            return this.reward;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getStep() {
            return this.step;
        }

        public final Title getTitle() {
            return this.title;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + ((this.reward.hashCode() + AbstractC3879d.f((this.title.hashCode() + (Integer.hashCode(this.step) * 31)) * 31, 31, this.desc)) * 31);
        }

        public final void setDesc(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.desc = str;
        }

        public final void setReward(C0167Reward c0167Reward) {
            Intrinsics.checkNotNullParameter(c0167Reward, "<set-?>");
            this.reward = c0167Reward;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final void setStep(int i7) {
            this.step = i7;
        }

        public final void setTitle(Title title) {
            Intrinsics.checkNotNullParameter(title, "<set-?>");
            this.title = title;
        }

        public String toString() {
            int i7 = this.step;
            Title title = this.title;
            String str = this.desc;
            C0167Reward c0167Reward = this.reward;
            int i9 = this.status;
            StringBuilder sb2 = new StringBuilder("Reward(step=");
            sb2.append(i7);
            sb2.append(", title=");
            sb2.append(title);
            sb2.append(", desc=");
            sb2.append(str);
            sb2.append(", reward=");
            sb2.append(c0167Reward);
            sb2.append(", status=");
            return AbstractC3879d.p(sb2, i9, ")");
        }

        public Reward(int i7, Title title, String desc, C0167Reward reward, int i9) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(reward, "reward");
            this.step = i7;
            this.title = title;
            this.desc = desc;
            this.reward = reward;
            this.status = i9;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Reward(int i7, Title title, String str, C0167Reward c0167Reward, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            int i11 = 0;
            int i12 = 3;
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? new Title(null, i11, i12, 0 == true ? 1 : 0) : title, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? new C0167Reward(i11, i11, i12, 0 == true ? 1 : 0) : c0167Reward, (i10 & 16) != 0 ? 0 : i9);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/InviteOverlayData$Schedule;", "", "curr", "", "condition", "<init>", "(II)V", "getCurr", "()I", "setCurr", "(I)V", "getCondition", "setCondition", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Schedule {

        @InterfaceC0981b("condition")
        private int condition;

        @InterfaceC0981b("curr")
        private int curr;

        /* JADX WARN: Illegal instructions before constructor call */
        public Schedule() {
            int i7 = 0;
            this(i7, i7, 3, null);
        }

        public static /* synthetic */ Schedule copy$default(Schedule schedule, int i7, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = schedule.curr;
            }
            if ((i10 & 2) != 0) {
                i9 = schedule.condition;
            }
            return schedule.copy(i7, i9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCurr() {
            return this.curr;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCondition() {
            return this.condition;
        }

        public final Schedule copy(int curr, int condition) {
            return new Schedule(curr, condition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Schedule)) {
                return false;
            }
            Schedule schedule = (Schedule) other;
            return this.curr == schedule.curr && this.condition == schedule.condition;
        }

        public final int getCondition() {
            return this.condition;
        }

        public final int getCurr() {
            return this.curr;
        }

        public int hashCode() {
            return Integer.hashCode(this.condition) + (Integer.hashCode(this.curr) * 31);
        }

        public final void setCondition(int i7) {
            this.condition = i7;
        }

        public final void setCurr(int i7) {
            this.curr = i7;
        }

        public String toString() {
            return AbstractC4549a.f("Schedule(curr=", this.curr, ", condition=", this.condition, ")");
        }

        public Schedule(int i7, int i9) {
            this.curr = i7;
            this.condition = i9;
        }

        public /* synthetic */ Schedule(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
        }
    }

    public InviteOverlayData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteOverlayData copy$default(InviteOverlayData inviteOverlayData, List list, Schedule schedule, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = inviteOverlayData.rewardList;
        }
        if ((i7 & 2) != 0) {
            schedule = inviteOverlayData.schedule;
        }
        if ((i7 & 4) != 0) {
            str = inviteOverlayData.totalInviteCount;
        }
        return inviteOverlayData.copy(list, schedule, str);
    }

    public final List<Reward> component1() {
        return this.rewardList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Schedule getSchedule() {
        return this.schedule;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalInviteCount() {
        return this.totalInviteCount;
    }

    public final InviteOverlayData copy(List<Reward> rewardList, Schedule schedule, String totalInviteCount) {
        Intrinsics.checkNotNullParameter(rewardList, "rewardList");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(totalInviteCount, "totalInviteCount");
        return new InviteOverlayData(rewardList, schedule, totalInviteCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteOverlayData)) {
            return false;
        }
        InviteOverlayData inviteOverlayData = (InviteOverlayData) other;
        return Intrinsics.areEqual(this.rewardList, inviteOverlayData.rewardList) && Intrinsics.areEqual(this.schedule, inviteOverlayData.schedule) && Intrinsics.areEqual(this.totalInviteCount, inviteOverlayData.totalInviteCount);
    }

    public final List<Reward> getRewardList() {
        return this.rewardList;
    }

    public final Schedule getSchedule() {
        return this.schedule;
    }

    public final String getTotalInviteCount() {
        return this.totalInviteCount;
    }

    public int hashCode() {
        return this.totalInviteCount.hashCode() + ((this.schedule.hashCode() + (this.rewardList.hashCode() * 31)) * 31);
    }

    public final void setRewardList(List<Reward> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rewardList = list;
    }

    public final void setSchedule(Schedule schedule) {
        Intrinsics.checkNotNullParameter(schedule, "<set-?>");
        this.schedule = schedule;
    }

    public final void setTotalInviteCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalInviteCount = str;
    }

    public String toString() {
        List<Reward> list = this.rewardList;
        Schedule schedule = this.schedule;
        String str = this.totalInviteCount;
        StringBuilder sb2 = new StringBuilder("InviteOverlayData(rewardList=");
        sb2.append(list);
        sb2.append(", schedule=");
        sb2.append(schedule);
        sb2.append(", totalInviteCount=");
        return e.i(sb2, str, ")");
    }

    public InviteOverlayData(List<Reward> rewardList, Schedule schedule, String totalInviteCount) {
        Intrinsics.checkNotNullParameter(rewardList, "rewardList");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(totalInviteCount, "totalInviteCount");
        this.rewardList = rewardList;
        this.schedule = schedule;
        this.totalInviteCount = totalInviteCount;
    }

    public /* synthetic */ InviteOverlayData(List list, Schedule schedule, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i7 & 1) != 0 ? w.f4882a : list;
        if ((i7 & 2) != 0) {
            int i9 = 0;
            schedule = new Schedule(i9, i9, 3, null);
        }
        this(list, schedule, (i7 & 4) != 0 ? "0" : str);
    }
}
