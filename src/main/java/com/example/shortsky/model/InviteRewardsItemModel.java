package com.example.shortsky.model;

import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006 "}, d2 = {"Lcom/example/shortsky/model/InviteRewardsItemModel;", "", "state", "", "step", "rewardsStr", "", "rewards", "needCoins", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()I", "getStep", "getRewardsStr", "()Ljava/lang/String;", "getRewards", "getNeedCoins", "getText", "isReceive", "", "getBackground", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InviteRewardsItemModel {
    private final String needCoins;
    private final String rewards;
    private final String rewardsStr;
    private final int state;
    private final int step;

    public InviteRewardsItemModel(int i7, int i9, String rewardsStr, String rewards, String needCoins) {
        Intrinsics.checkNotNullParameter(rewardsStr, "rewardsStr");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(needCoins, "needCoins");
        this.state = i7;
        this.step = i9;
        this.rewardsStr = rewardsStr;
        this.rewards = rewards;
        this.needCoins = needCoins;
    }

    public static /* synthetic */ InviteRewardsItemModel copy$default(InviteRewardsItemModel inviteRewardsItemModel, int i7, int i9, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = inviteRewardsItemModel.state;
        }
        if ((i10 & 2) != 0) {
            i9 = inviteRewardsItemModel.step;
        }
        int i11 = i9;
        if ((i10 & 4) != 0) {
            str = inviteRewardsItemModel.rewardsStr;
        }
        String str4 = str;
        if ((i10 & 8) != 0) {
            str2 = inviteRewardsItemModel.rewards;
        }
        String str5 = str2;
        if ((i10 & 16) != 0) {
            str3 = inviteRewardsItemModel.needCoins;
        }
        return inviteRewardsItemModel.copy(i7, i11, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardsStr() {
        return this.rewardsStr;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRewards() {
        return this.rewards;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNeedCoins() {
        return this.needCoins;
    }

    public final InviteRewardsItemModel copy(int state, int step, String rewardsStr, String rewards, String needCoins) {
        Intrinsics.checkNotNullParameter(rewardsStr, "rewardsStr");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(needCoins, "needCoins");
        return new InviteRewardsItemModel(state, step, rewardsStr, rewards, needCoins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteRewardsItemModel)) {
            return false;
        }
        InviteRewardsItemModel inviteRewardsItemModel = (InviteRewardsItemModel) other;
        return this.state == inviteRewardsItemModel.state && this.step == inviteRewardsItemModel.step && Intrinsics.areEqual(this.rewardsStr, inviteRewardsItemModel.rewardsStr) && Intrinsics.areEqual(this.rewards, inviteRewardsItemModel.rewards) && Intrinsics.areEqual(this.needCoins, inviteRewardsItemModel.needCoins);
    }

    public final int getBackground() {
        return this.state == 1 ? R.drawable.invite_rewards_item_default_bg : R.drawable.invite_rewards_item_selected_bg;
    }

    public final String getNeedCoins() {
        return this.needCoins;
    }

    public final String getRewards() {
        return this.rewards;
    }

    public final String getRewardsStr() {
        return this.rewardsStr;
    }

    public final int getState() {
        return this.state;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getText() {
        int i7 = this.state;
        return i7 != 0 ? i7 != 1 ? i7 != 2 ? "" : e.a("reward_receive") : e.a("reward_received") : this.rewardsStr;
    }

    public int hashCode() {
        return this.needCoins.hashCode() + AbstractC3879d.f(AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.step, Integer.hashCode(this.state) * 31, 31), 31, this.rewardsStr), 31, this.rewards);
    }

    public final boolean isReceive() {
        return this.state == 2;
    }

    public String toString() {
        int i7 = this.state;
        int i9 = this.step;
        String str = this.rewardsStr;
        String str2 = this.rewards;
        String str3 = this.needCoins;
        StringBuilder sbS = AbstractC3879d.s("InviteRewardsItemModel(state=", i7, ", step=", i9, ", rewardsStr=");
        AbstractC3879d.w(sbS, str, ", rewards=", str2, ", needCoins=");
        return com.mbridge.msdk.video.bt.component.e.i(sbS, str3, ")");
    }
}
