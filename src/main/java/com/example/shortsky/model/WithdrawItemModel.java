package com.example.shortsky.model;

import android.graphics.Color;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import h0.AbstractC3562a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\\\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b*\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b+\u0010\u0012R*\u0010-\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R\u0017\u00102\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b2\u0010/R\u0011\u00104\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u0010\u0010R\u0011\u00106\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b5\u0010\u0010¨\u00067"}, d2 = {"Lcom/example/shortsky/model/WithdrawItemModel;", "Lh0/a;", "", "id", "", "amount", "coins", ITTVideoEngineEventSource.KEY_TAG, "", "Lcom/example/shortsky/model/WithdrawTypeModel;", "typeList", "playDramaCount", "platform", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)Lcom/example/shortsky/model/WithdrawItemModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getAmount", "getCoins", "getTag", "Ljava/util/List;", "getTypeList", "getPlayDramaCount", "getPlatform", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isSelected", "Z", "()Z", "setSelected", "(Z)V", "isShowTag", "getSelectedAmountColor", "selectedAmountColor", "getSelectedCoinsColor", "selectedCoinsColor", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWithdrawItemModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithdrawItemModel.kt\ncom/example/shortsky/model/WithdrawItemModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,37:1\n470#2:38\n470#2:39\n470#2:40\n470#2:41\n*S KotlinDebug\n*F\n+ 1 WithdrawItemModel.kt\ncom/example/shortsky/model/WithdrawItemModel\n*L\n26#1:38\n28#1:39\n33#1:40\n35#1:41\n*E\n"})
public final /* data */ class WithdrawItemModel extends AbstractC3562a {
    private final String amount;
    private final String coins;
    private final int id;
    private boolean isSelected;
    private final boolean isShowTag;
    private final String platform;
    private final int playDramaCount;
    private final String tag;
    private final List<WithdrawTypeModel> typeList;

    public WithdrawItemModel(int i7, String amount, String coins, String tag, List<WithdrawTypeModel> typeList, int i9, String platform) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.id = i7;
        this.amount = amount;
        this.coins = coins;
        this.tag = tag;
        this.typeList = typeList;
        this.playDramaCount = i9;
        this.platform = platform;
        this.isShowTag = tag.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WithdrawItemModel copy$default(WithdrawItemModel withdrawItemModel, int i7, String str, String str2, String str3, List list, int i9, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = withdrawItemModel.id;
        }
        if ((i10 & 2) != 0) {
            str = withdrawItemModel.amount;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = withdrawItemModel.coins;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = withdrawItemModel.tag;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            list = withdrawItemModel.typeList;
        }
        List list2 = list;
        if ((i10 & 32) != 0) {
            i9 = withdrawItemModel.playDramaCount;
        }
        int i11 = i9;
        if ((i10 & 64) != 0) {
            str4 = withdrawItemModel.platform;
        }
        return withdrawItemModel.copy(i7, str5, str6, str7, list2, i11, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final List<WithdrawTypeModel> component5() {
        return this.typeList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPlayDramaCount() {
        return this.playDramaCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final WithdrawItemModel copy(int id, String amount, String coins, String tag, List<WithdrawTypeModel> typeList, int playDramaCount, String platform) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new WithdrawItemModel(id, amount, coins, tag, typeList, playDramaCount, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WithdrawItemModel)) {
            return false;
        }
        WithdrawItemModel withdrawItemModel = (WithdrawItemModel) other;
        return this.id == withdrawItemModel.id && Intrinsics.areEqual(this.amount, withdrawItemModel.amount) && Intrinsics.areEqual(this.coins, withdrawItemModel.coins) && Intrinsics.areEqual(this.tag, withdrawItemModel.tag) && Intrinsics.areEqual(this.typeList, withdrawItemModel.typeList) && this.playDramaCount == withdrawItemModel.playDramaCount && Intrinsics.areEqual(this.platform, withdrawItemModel.platform);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCoins() {
        return this.coins;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final int getPlayDramaCount() {
        return this.playDramaCount;
    }

    public final int getSelectedAmountColor() {
        return this.isSelected ? Color.parseColor("#FF6F17") : Color.parseColor("#FFFFFF");
    }

    public final int getSelectedCoinsColor() {
        return this.isSelected ? Color.parseColor("#F0F0F0") : Color.parseColor("#B7B7B7");
    }

    public final String getTag() {
        return this.tag;
    }

    public final List<WithdrawTypeModel> getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        return this.platform.hashCode() + e.a(this.playDramaCount, AbstractC4549a.d(this.typeList, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.amount), 31, this.coins), 31, this.tag), 31), 31);
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: isShowTag, reason: from getter */
    public final boolean getIsShowTag() {
        return this.isShowTag;
    }

    public final void setSelected(boolean z3) {
        this.isSelected = z3;
        notifyChange();
    }

    public String toString() {
        int i7 = this.id;
        String str = this.amount;
        String str2 = this.coins;
        String str3 = this.tag;
        List<WithdrawTypeModel> list = this.typeList;
        int i9 = this.playDramaCount;
        String str4 = this.platform;
        StringBuilder sbP = Z1.a.p(i7, "WithdrawItemModel(id=", ", amount=", str, ", coins=");
        AbstractC3879d.w(sbP, str2, ", tag=", str3, ", typeList=");
        sbP.append(list);
        sbP.append(", playDramaCount=");
        sbP.append(i9);
        sbP.append(", platform=");
        return e.i(sbP, str4, ")");
    }
}
