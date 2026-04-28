package com.example.shortsky.model;

import E4.C0405c;
import android.graphics.Color;
import com.example.shortsky.common.language.e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u0013R\u0017\u0010(\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\u0017R\u0017\u0010*\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010\u0017R\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/example/shortsky/model/InviteExtraRewardsModel;", "", "", "id", "coins", "vipDayNum", "", CampaignEx.JSON_KEY_DESC, "state", "<init>", "(IIILjava/lang/String;I)V", "T", "Lkotlin/Function0;", "unDone", "done", "onPending", "handleState", "(LW9/a;LW9/a;LW9/a;)Ljava/lang/Object;", "component1", "()I", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "copy", "(IIILjava/lang/String;I)Lcom/example/shortsky/model/InviteExtraRewardsModel;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "getCoins", "getVipDayNum", "Ljava/lang/String;", "getDesc", "getState", "vipStr", "getVipStr", "coinsStr", "getCoinsStr", "Lcom/example/shortsky/model/ShapeViewModel;", "btnShapeModel", "Lcom/example/shortsky/model/ShapeViewModel;", "getBtnShapeModel", "()Lcom/example/shortsky/model/ShapeViewModel;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteExtraRewardsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteExtraRewardsModel.kt\ncom/example/shortsky/model/InviteExtraRewardsModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,70:1\n470#2:71\n470#2:72\n470#2:73\n470#2:74\n*S KotlinDebug\n*F\n+ 1 InviteExtraRewardsModel.kt\ncom/example/shortsky/model/InviteExtraRewardsModel\n*L\n51#1:71\n57#1:72\n58#1:73\n63#1:74\n*E\n"})
public final /* data */ class InviteExtraRewardsModel {
    private final ShapeViewModel btnShapeModel;
    private final int coins;
    private final String coinsStr;
    private final String desc;
    private final int id;
    private final int state;
    private final int vipDayNum;
    private final String vipStr;

    public InviteExtraRewardsModel(int i7, int i9, int i10, String desc, int i11) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.id = i7;
        this.coins = i9;
        this.vipDayNum = i10;
        this.desc = desc;
        this.state = i11;
        this.vipStr = e.b("event_vip_days_increase", String.valueOf(i10));
        this.coinsStr = AbstractC3879d.k(i9, "+");
        this.btnShapeModel = (ShapeViewModel) handleState(new C0405c(19), new C0405c(20), new C0405c(21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShapeViewModel btnShapeModel$lambda$0() {
        return new ShapeViewModel(Integer.valueOf(Color.parseColor("#FF2E4F")), null, null, null, null, -1, e.a("button_invite"), 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShapeViewModel btnShapeModel$lambda$1() {
        return new ShapeViewModel(Integer.valueOf(Color.parseColor("#4E4E60")), null, null, null, null, Integer.valueOf(Color.parseColor("#9A9AAC")), e.a("button_finished"), 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShapeViewModel btnShapeModel$lambda$2() {
        return new ShapeViewModel(Integer.valueOf(Color.parseColor("#FF9200")), null, null, null, null, -1, e.a("button_claim"), 30, null);
    }

    public static /* synthetic */ InviteExtraRewardsModel copy$default(InviteExtraRewardsModel inviteExtraRewardsModel, int i7, int i9, int i10, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i7 = inviteExtraRewardsModel.id;
        }
        if ((i12 & 2) != 0) {
            i9 = inviteExtraRewardsModel.coins;
        }
        int i13 = i9;
        if ((i12 & 4) != 0) {
            i10 = inviteExtraRewardsModel.vipDayNum;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            str = inviteExtraRewardsModel.desc;
        }
        String str2 = str;
        if ((i12 & 16) != 0) {
            i11 = inviteExtraRewardsModel.state;
        }
        return inviteExtraRewardsModel.copy(i7, i13, i14, str2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVipDayNum() {
        return this.vipDayNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final InviteExtraRewardsModel copy(int id, int coins, int vipDayNum, String desc, int state) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new InviteExtraRewardsModel(id, coins, vipDayNum, desc, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteExtraRewardsModel)) {
            return false;
        }
        InviteExtraRewardsModel inviteExtraRewardsModel = (InviteExtraRewardsModel) other;
        return this.id == inviteExtraRewardsModel.id && this.coins == inviteExtraRewardsModel.coins && this.vipDayNum == inviteExtraRewardsModel.vipDayNum && Intrinsics.areEqual(this.desc, inviteExtraRewardsModel.desc) && this.state == inviteExtraRewardsModel.state;
    }

    public final ShapeViewModel getBtnShapeModel() {
        return this.btnShapeModel;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final String getCoinsStr() {
        return this.coinsStr;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public final int getState() {
        return this.state;
    }

    public final int getVipDayNum() {
        return this.vipDayNum;
    }

    public final String getVipStr() {
        return this.vipStr;
    }

    public final <T> T handleState(W9.a unDone, W9.a done, W9.a onPending) {
        Intrinsics.checkNotNullParameter(unDone, "unDone");
        Intrinsics.checkNotNullParameter(done, "done");
        Intrinsics.checkNotNullParameter(onPending, "onPending");
        int i7 = this.state;
        if (i7 == 0) {
            return (T) unDone.invoke();
        }
        if (i7 == 1) {
            return (T) onPending.invoke();
        }
        if (i7 != 2) {
            return null;
        }
        return (T) done.invoke();
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.vipDayNum, com.mbridge.msdk.video.bt.component.e.a(this.coins, Integer.hashCode(this.id) * 31, 31), 31), 31, this.desc);
    }

    public String toString() {
        int i7 = this.id;
        int i9 = this.coins;
        int i10 = this.vipDayNum;
        String str = this.desc;
        int i11 = this.state;
        StringBuilder sbS = AbstractC3879d.s("InviteExtraRewardsModel(id=", i7, ", coins=", i9, ", vipDayNum=");
        AbstractC4653o.c(i10, ", desc=", str, ", state=", sbS);
        return AbstractC3879d.p(sbS, i11, ")");
    }
}
