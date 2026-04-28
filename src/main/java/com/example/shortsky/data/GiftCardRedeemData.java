package com.example.shortsky.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/data/GiftCardRedeemData;", "", "tips", "", "yue", "Lcom/example/shortsky/data/Yue;", "<init>", "(Ljava/lang/String;Lcom/example/shortsky/data/Yue;)V", "getTips", "()Ljava/lang/String;", "getYue", "()Lcom/example/shortsky/data/Yue;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GiftCardRedeemData {
    private final String tips;
    private final Yue yue;

    public GiftCardRedeemData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GiftCardRedeemData copy$default(GiftCardRedeemData giftCardRedeemData, String str, Yue yue, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = giftCardRedeemData.tips;
        }
        if ((i7 & 2) != 0) {
            yue = giftCardRedeemData.yue;
        }
        return giftCardRedeemData.copy(str, yue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Yue getYue() {
        return this.yue;
    }

    public final GiftCardRedeemData copy(String tips, Yue yue) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(yue, "yue");
        return new GiftCardRedeemData(tips, yue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardRedeemData)) {
            return false;
        }
        GiftCardRedeemData giftCardRedeemData = (GiftCardRedeemData) other;
        return Intrinsics.areEqual(this.tips, giftCardRedeemData.tips) && Intrinsics.areEqual(this.yue, giftCardRedeemData.yue);
    }

    public final String getTips() {
        return this.tips;
    }

    public final Yue getYue() {
        return this.yue;
    }

    public int hashCode() {
        return this.yue.hashCode() + (this.tips.hashCode() * 31);
    }

    public String toString() {
        return "GiftCardRedeemData(tips=" + this.tips + ", yue=" + this.yue + ")";
    }

    public GiftCardRedeemData(String tips, Yue yue) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(yue, "yue");
        this.tips = tips;
        this.yue = yue;
    }

    public /* synthetic */ GiftCardRedeemData(String str, Yue yue, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? new Yue(null, null, null, null, null, 31, null) : yue);
    }
}
