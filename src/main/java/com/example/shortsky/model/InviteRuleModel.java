package com.example.shortsky.model;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/example/shortsky/model/InviteRuleModel;", "", "coins", "", "diamond", MimeTypes.BASE_TYPE_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCoins", "()Ljava/lang/String;", "getDiamond", "getText", "showDiamond", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InviteRuleModel {
    private final String coins;
    private final String diamond;
    private final String text;

    public InviteRuleModel(String coins, String diamond, String text) {
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(text, "text");
        this.coins = coins;
        this.diamond = diamond;
        this.text = text;
    }

    public static /* synthetic */ InviteRuleModel copy$default(InviteRuleModel inviteRuleModel, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = inviteRuleModel.coins;
        }
        if ((i7 & 2) != 0) {
            str2 = inviteRuleModel.diamond;
        }
        if ((i7 & 4) != 0) {
            str3 = inviteRuleModel.text;
        }
        return inviteRuleModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiamond() {
        return this.diamond;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final InviteRuleModel copy(String coins, String diamond, String text) {
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(text, "text");
        return new InviteRuleModel(coins, diamond, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteRuleModel)) {
            return false;
        }
        InviteRuleModel inviteRuleModel = (InviteRuleModel) other;
        return Intrinsics.areEqual(this.coins, inviteRuleModel.coins) && Intrinsics.areEqual(this.diamond, inviteRuleModel.diamond) && Intrinsics.areEqual(this.text, inviteRuleModel.text);
    }

    public final String getCoins() {
        return this.coins;
    }

    public final String getDiamond() {
        return this.diamond;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode() + AbstractC3879d.f(this.coins.hashCode() * 31, 31, this.diamond);
    }

    public final boolean showDiamond() {
        return Integer.parseInt(this.diamond) > 0;
    }

    public String toString() {
        String str = this.coins;
        String str2 = this.diamond;
        return e.i(Z1.a.q("InviteRuleModel(coins=", str, ", diamond=", str2, ", text="), this.text, ")");
    }
}
