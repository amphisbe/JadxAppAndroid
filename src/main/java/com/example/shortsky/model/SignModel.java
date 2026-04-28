package com.example.shortsky.model;

import J9.j;
import android.graphics.Color;
import b7.InterfaceC0981b;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001e\u001a\u00020\u0005J\u0006\u0010\u001f\u001a\u00020\u0005J\u0006\u0010 \u001a\u00020\u0003J\u0006\u0010!\u001a\u00020\u0003J\u0006\u0010\"\u001a\u00020\u0003J\u0006\u0010#\u001a\u00020\u0003J\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010%\u001a\u00020\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J;\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/example/shortsky/model/SignModel;", "", "day", "", "reward", "", "zhuangtai", "today", "showAd", "<init>", "(ILjava/lang/String;III)V", "getDay", "()I", "getReward", "()Ljava/lang/String;", "getZhuangtai", "getToday", "getShowAd", "isSign", "", "()Z", "isToday", "hasAd", "getHasAd", "day7signed", "getDay7signed", "firstNoSign", "getFirstNoSign", "setFirstNoSign", "(Z)V", "rewardStr", "dayStr", "rewardColor", "rewardColor1", "dayColor", "coinsIcon", "day7Icon", "coinsIcon1", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignModel.kt\ncom/example/shortsky/model/SignModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,115:1\n470#2:116\n470#2:117\n470#2:118\n470#2:119\n470#2:120\n470#2:121\n470#2:122\n*S KotlinDebug\n*F\n+ 1 SignModel.kt\ncom/example/shortsky/model/SignModel\n*L\n51#1:116\n53#1:117\n62#1:118\n64#1:119\n73#1:120\n76#1:121\n78#1:122\n*E\n"})
public final /* data */ class SignModel {

    @InterfaceC0981b("day")
    private final int day;
    private boolean firstNoSign;

    @InterfaceC0981b("jinbi")
    private final String reward;

    @InterfaceC0981b("show_ad")
    private final int showAd;

    @InterfaceC0981b("today")
    private final int today;

    @InterfaceC0981b("zhuangtai")
    private final int zhuangtai;

    public SignModel(int i7, String reward, int i9, int i10, int i11) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        this.day = i7;
        this.reward = reward;
        this.zhuangtai = i9;
        this.today = i10;
        this.showAd = i11;
    }

    public static /* synthetic */ SignModel copy$default(SignModel signModel, int i7, String str, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i7 = signModel.day;
        }
        if ((i12 & 2) != 0) {
            str = signModel.reward;
        }
        String str2 = str;
        if ((i12 & 4) != 0) {
            i9 = signModel.zhuangtai;
        }
        int i13 = i9;
        if ((i12 & 8) != 0) {
            i10 = signModel.today;
        }
        int i14 = i10;
        if ((i12 & 16) != 0) {
            i11 = signModel.showAd;
        }
        return signModel.copy(i7, str2, i13, i14, i11);
    }

    public final int coinsIcon() {
        return this.day == 7 ? isSign() ? R.drawable.task_seven_icon_gift_grey : R.drawable.task_seven_icon_gift : isSign() ? R.drawable.task_top_icon_coins_gray1 : R.drawable.task_top_icon_coins1;
    }

    public final int coinsIcon1() {
        return isSign() ? R.drawable.check_top_icon_coins_gray : R.drawable.task_top_icon_coins;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getZhuangtai() {
        return this.zhuangtai;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getShowAd() {
        return this.showAd;
    }

    public final SignModel copy(int day, String reward, int zhuangtai, int today, int showAd) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        return new SignModel(day, reward, zhuangtai, today, showAd);
    }

    public final int day7Icon() {
        return isSign() ? R.drawable.pop_day_gift : R.drawable.pop_check_day_gift;
    }

    public final int dayColor() {
        return this.firstNoSign ? Color.parseColor("#FFFFFF") : isSign() ? Color.parseColor("#FF6F17") : Color.parseColor("#8C93A3");
    }

    public final String dayStr() {
        return e.c("check_day", new j(MetricsSQLiteCacheKt.METRICS_PARAMS, String.valueOf(this.day)));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignModel)) {
            return false;
        }
        SignModel signModel = (SignModel) other;
        return this.day == signModel.day && Intrinsics.areEqual(this.reward, signModel.reward) && this.zhuangtai == signModel.zhuangtai && this.today == signModel.today && this.showAd == signModel.showAd;
    }

    public final int getDay() {
        return this.day;
    }

    public final boolean getDay7signed() {
        return this.day == 7 && isSign();
    }

    public final boolean getFirstNoSign() {
        return this.firstNoSign;
    }

    public final boolean getHasAd() {
        return this.showAd == 1 && isToday() && !isSign();
    }

    public final String getReward() {
        return this.reward;
    }

    public final int getShowAd() {
        return this.showAd;
    }

    public final int getToday() {
        return this.today;
    }

    public final int getZhuangtai() {
        return this.zhuangtai;
    }

    public int hashCode() {
        return Integer.hashCode(this.showAd) + com.mbridge.msdk.video.bt.component.e.a(this.today, com.mbridge.msdk.video.bt.component.e.a(this.zhuangtai, AbstractC3879d.f(Integer.hashCode(this.day) * 31, 31, this.reward), 31), 31);
    }

    public final boolean isSign() {
        return this.zhuangtai == 1;
    }

    public final boolean isToday() {
        return this.today == 1;
    }

    public final int rewardColor() {
        return isSign() ? Color.parseColor("#747786") : Color.parseColor("#FF6F17");
    }

    public final int rewardColor1() {
        return this.firstNoSign ? Color.parseColor("#FFF200") : Color.parseColor("#FF6F17");
    }

    public final String rewardStr() {
        return Z1.a.l("+", this.reward);
    }

    public final void setFirstNoSign(boolean z3) {
        this.firstNoSign = z3;
    }

    public String toString() {
        int i7 = this.day;
        String str = this.reward;
        int i9 = this.zhuangtai;
        int i10 = this.today;
        int i11 = this.showAd;
        StringBuilder sbP = Z1.a.p(i7, "SignModel(day=", ", reward=", str, ", zhuangtai=");
        com.mbridge.msdk.video.bt.component.e.v(sbP, i9, ", today=", i10, ", showAd=");
        return AbstractC3879d.p(sbP, i11, ")");
    }
}
