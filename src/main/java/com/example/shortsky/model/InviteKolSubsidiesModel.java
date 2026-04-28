package com.example.shortsky.model;

import android.graphics.Color;
import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0010J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u0010J`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0010J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u001a\u0010(\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b/\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b0\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b4\u0010\u0010¨\u00065"}, d2 = {"Lcom/example/shortsky/model/InviteKolSubsidiesModel;", "Lh0/a;", "", TextureRenderKeys.KEY_IS_INDEX, "", "totalCoin", "extractCoin", "coins", "money", "needCount", "", "activeState", ITTVideoEngineEventSource.KEY_TAG, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V", "getIndexStr", "()Ljava/lang/String;", "getIndexBg", "()I", "isShowTag", "()Z", "getCoinsTextColor", "getCoinsIntColor", "getActiveTextColor", "getActiveText", "getCoinStr", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)Lcom/example/shortsky/model/InviteKolSubsidiesModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", "Ljava/lang/String;", "getTotalCoin", "getExtractCoin", "getCoins", "getMoney", "getNeedCount", "Z", "getActiveState", "getTag", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteKolSubsidiesModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteKolSubsidiesModel.kt\ncom/example/shortsky/model/InviteKolSubsidiesModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,44:1\n470#2:45\n470#2:46\n470#2:47\n*S KotlinDebug\n*F\n+ 1 InviteKolSubsidiesModel.kt\ncom/example/shortsky/model/InviteKolSubsidiesModel\n*L\n31#1:45\n33#1:46\n35#1:47\n*E\n"})
public final /* data */ class InviteKolSubsidiesModel extends AbstractC3562a {
    private final boolean activeState;
    private final String coins;
    private final String extractCoin;
    private final int index;
    private final String money;
    private final int needCount;
    private final String tag;
    private final String totalCoin;

    public /* synthetic */ InviteKolSubsidiesModel(int i7, String str, String str2, String str3, String str4, int i9, boolean z3, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, str, str2, str3, str4, i9, z3, (i10 & 128) != 0 ? "" : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalCoin() {
        return this.totalCoin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExtractCoin() {
        return this.extractCoin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMoney() {
        return this.money;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getNeedCount() {
        return this.needCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getActiveState() {
        return this.activeState;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final InviteKolSubsidiesModel copy(int index, String totalCoin, String extractCoin, String coins, String money, int needCount, boolean activeState, String tag) {
        Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
        Intrinsics.checkNotNullParameter(extractCoin, "extractCoin");
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new InviteKolSubsidiesModel(index, totalCoin, extractCoin, coins, money, needCount, activeState, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteKolSubsidiesModel)) {
            return false;
        }
        InviteKolSubsidiesModel inviteKolSubsidiesModel = (InviteKolSubsidiesModel) other;
        return this.index == inviteKolSubsidiesModel.index && Intrinsics.areEqual(this.totalCoin, inviteKolSubsidiesModel.totalCoin) && Intrinsics.areEqual(this.extractCoin, inviteKolSubsidiesModel.extractCoin) && Intrinsics.areEqual(this.coins, inviteKolSubsidiesModel.coins) && Intrinsics.areEqual(this.money, inviteKolSubsidiesModel.money) && this.needCount == inviteKolSubsidiesModel.needCount && this.activeState == inviteKolSubsidiesModel.activeState && Intrinsics.areEqual(this.tag, inviteKolSubsidiesModel.tag);
    }

    public final boolean getActiveState() {
        return this.activeState;
    }

    public final String getActiveText() {
        return this.activeState ? e.a("reward_task_invite_activate") : e.a("reward_task_invite_fail");
    }

    public final int getActiveTextColor() {
        return Color.parseColor(this.activeState ? "#FF2E4F" : "#999999");
    }

    public final String getCoinStr() {
        return this.totalCoin;
    }

    public final String getCoins() {
        return this.coins;
    }

    public final int getCoinsIntColor() {
        return Color.parseColor(this.activeState ? "#FF2E4F" : "#666666");
    }

    public final int getCoinsTextColor() {
        return Color.parseColor(this.activeState ? "#ffcb9c9c" : "#999999");
    }

    public final String getExtractCoin() {
        return this.extractCoin;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getIndexBg() {
        int i7 = this.index;
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? R.drawable.kol_corner_bg1 : R.drawable.kol_corner_bg3 : R.drawable.kol_corner_bg2 : R.drawable.kol_corner_bg1;
    }

    public final String getIndexStr() {
        return String.valueOf(this.index);
    }

    public final String getMoney() {
        return this.money;
    }

    public final int getNeedCount() {
        return this.needCount;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTotalCoin() {
        return this.totalCoin;
    }

    public int hashCode() {
        return this.tag.hashCode() + com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.a(this.needCount, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.index) * 31, 31, this.totalCoin), 31, this.extractCoin), 31, this.coins), 31, this.money), 31), 31, this.activeState);
    }

    public final boolean isShowTag() {
        return this.tag.length() > 0;
    }

    public String toString() {
        int i7 = this.index;
        String str = this.totalCoin;
        String str2 = this.extractCoin;
        String str3 = this.coins;
        String str4 = this.money;
        int i9 = this.needCount;
        boolean z3 = this.activeState;
        String str5 = this.tag;
        StringBuilder sbP = Z1.a.p(i7, "InviteKolSubsidiesModel(index=", ", totalCoin=", str, ", extractCoin=");
        AbstractC3879d.w(sbP, str2, ", coins=", str3, ", money=");
        AbstractC3879d.u(i9, str4, ", needCount=", ", activeState=", sbP);
        sbP.append(z3);
        sbP.append(", tag=");
        sbP.append(str5);
        sbP.append(")");
        return sbP.toString();
    }

    public InviteKolSubsidiesModel(int i7, String totalCoin, String extractCoin, String coins, String money, int i9, boolean z3, String tag) {
        Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
        Intrinsics.checkNotNullParameter(extractCoin, "extractCoin");
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.index = i7;
        this.totalCoin = totalCoin;
        this.extractCoin = extractCoin;
        this.coins = coins;
        this.money = money;
        this.needCount = i9;
        this.activeState = z3;
        this.tag = tag;
    }
}
