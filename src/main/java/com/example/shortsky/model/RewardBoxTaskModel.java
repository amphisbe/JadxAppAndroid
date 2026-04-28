package com.example.shortsky.model;

import android.graphics.Color;
import com.applovin.impl.N;
import com.example.shortsky.common.language.e;
import com.formal.shortsky.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\r¨\u0006&"}, d2 = {"Lcom/example/shortsky/model/RewardBoxTaskModel;", "", "type", "", "num", "", "maxNum", CampaignEx.JSON_KEY_TITLE, "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "getNum", "()I", "getMaxNum", "getTitle", "btnShapeModel", "Lcom/example/shortsky/model/ShapeViewModel;", "getBtnShapeModel", "()Lcom/example/shortsky/model/ShapeViewModel;", "progressStr", "getProgressStr", "doneState", "", "getDoneState", "()Z", RewardPlus.ICON, "getIcon", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardBoxTaskModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardBoxTaskModel.kt\ncom/example/shortsky/model/RewardBoxTaskModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,47:1\n470#2:48\n470#2:59\n470#2:60\n27#3,10:49\n*S KotlinDebug\n*F\n+ 1 RewardBoxTaskModel.kt\ncom/example/shortsky/model/RewardBoxTaskModel\n*L\n24#1:48\n27#1:59\n31#1:60\n26#1:49,10\n*E\n"})
public final /* data */ class RewardBoxTaskModel {
    public static final String TYPE_INVITE_COUNT = "invite_count";
    public static final String TYPE_WATCH_DRAMA = "watch_drama";
    private final ShapeViewModel btnShapeModel;
    private final boolean doneState;
    private final int icon;
    private final int maxNum;
    private final int num;
    private final String progressStr;
    private final String title;
    private final String type;

    public RewardBoxTaskModel(String type, int i7, int i9, String title) {
        boolean z3;
        ShapeViewModel shapeViewModel;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.num = i7;
        this.maxNum = i9;
        this.title = title;
        if (i7 >= i9) {
            z3 = true;
            shapeViewModel = new ShapeViewModel(0, Integer.valueOf(Color.parseColor("#E0E0E0")), Integer.valueOf((int) AbstractC4549a.b(1, 1)), null, null, Integer.valueOf(Color.parseColor("#A4A4A4")), e.a("completed"), 24, null);
        } else {
            z3 = true;
            shapeViewModel = new ShapeViewModel(Integer.valueOf(Color.parseColor("#FF2E4F")), null, 0, null, null, -1, e.a(Intrinsics.areEqual(type, TYPE_WATCH_DRAMA) ? "watch_go" : "button_invite"), 26, null);
        }
        this.btnShapeModel = shapeViewModel;
        this.progressStr = i7 + "/" + i9;
        this.doneState = i7 >= i9 ? z3 : false;
        this.icon = Intrinsics.areEqual(type, TYPE_WATCH_DRAMA) ? R.drawable.pop_box_icon_watch : R.drawable.pop_box_icon_invite;
    }

    public static /* synthetic */ RewardBoxTaskModel copy$default(RewardBoxTaskModel rewardBoxTaskModel, String str, int i7, int i9, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rewardBoxTaskModel.type;
        }
        if ((i10 & 2) != 0) {
            i7 = rewardBoxTaskModel.num;
        }
        if ((i10 & 4) != 0) {
            i9 = rewardBoxTaskModel.maxNum;
        }
        if ((i10 & 8) != 0) {
            str2 = rewardBoxTaskModel.title;
        }
        return rewardBoxTaskModel.copy(str, i7, i9, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxNum() {
        return this.maxNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final RewardBoxTaskModel copy(String type, int num, int maxNum, String title) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RewardBoxTaskModel(type, num, maxNum, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardBoxTaskModel)) {
            return false;
        }
        RewardBoxTaskModel rewardBoxTaskModel = (RewardBoxTaskModel) other;
        return Intrinsics.areEqual(this.type, rewardBoxTaskModel.type) && this.num == rewardBoxTaskModel.num && this.maxNum == rewardBoxTaskModel.maxNum && Intrinsics.areEqual(this.title, rewardBoxTaskModel.title);
    }

    public final ShapeViewModel getBtnShapeModel() {
        return this.btnShapeModel;
    }

    public final boolean getDoneState() {
        return this.doneState;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getMaxNum() {
        return this.maxNum;
    }

    public final int getNum() {
        return this.num;
    }

    public final String getProgressStr() {
        return this.progressStr;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.title.hashCode() + com.mbridge.msdk.video.bt.component.e.a(this.maxNum, com.mbridge.msdk.video.bt.component.e.a(this.num, this.type.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.type;
        int i7 = this.num;
        int i9 = this.maxNum;
        String str2 = this.title;
        StringBuilder sbO = N.o(i7, "RewardBoxTaskModel(type=", str, ", num=", ", maxNum=");
        sbO.append(i9);
        sbO.append(", title=");
        sbO.append(str2);
        sbO.append(")");
        return sbO.toString();
    }
}
