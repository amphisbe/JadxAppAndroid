package com.example.shortsky.data;

import K9.w;
import b7.InterfaceC0981b;
import com.example.shortsky.model.GiftCardModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/GiftCardData;", "", "giftCardList", "", "Lcom/example/shortsky/model/GiftCardModel;", "yue", "Lcom/example/shortsky/data/Yue;", "todayWithdraw", "", "<init>", "(Ljava/util/List;Lcom/example/shortsky/data/Yue;I)V", "getGiftCardList", "()Ljava/util/List;", "getYue", "()Lcom/example/shortsky/data/Yue;", "getTodayWithdraw", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GiftCardData {

    @InterfaceC0981b("gift_card_list")
    private final List<GiftCardModel> giftCardList;

    @InterfaceC0981b("today_withdraw")
    private final int todayWithdraw;

    @InterfaceC0981b("yue")
    private final Yue yue;

    public GiftCardData() {
        this(null, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GiftCardData copy$default(GiftCardData giftCardData, List list, Yue yue, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = giftCardData.giftCardList;
        }
        if ((i9 & 2) != 0) {
            yue = giftCardData.yue;
        }
        if ((i9 & 4) != 0) {
            i7 = giftCardData.todayWithdraw;
        }
        return giftCardData.copy(list, yue, i7);
    }

    public final List<GiftCardModel> component1() {
        return this.giftCardList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Yue getYue() {
        return this.yue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTodayWithdraw() {
        return this.todayWithdraw;
    }

    public final GiftCardData copy(List<GiftCardModel> giftCardList, Yue yue, int todayWithdraw) {
        Intrinsics.checkNotNullParameter(giftCardList, "giftCardList");
        Intrinsics.checkNotNullParameter(yue, "yue");
        return new GiftCardData(giftCardList, yue, todayWithdraw);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardData)) {
            return false;
        }
        GiftCardData giftCardData = (GiftCardData) other;
        return Intrinsics.areEqual(this.giftCardList, giftCardData.giftCardList) && Intrinsics.areEqual(this.yue, giftCardData.yue) && this.todayWithdraw == giftCardData.todayWithdraw;
    }

    public final List<GiftCardModel> getGiftCardList() {
        return this.giftCardList;
    }

    public final int getTodayWithdraw() {
        return this.todayWithdraw;
    }

    public final Yue getYue() {
        return this.yue;
    }

    public int hashCode() {
        return Integer.hashCode(this.todayWithdraw) + ((this.yue.hashCode() + (this.giftCardList.hashCode() * 31)) * 31);
    }

    public String toString() {
        List<GiftCardModel> list = this.giftCardList;
        Yue yue = this.yue;
        int i7 = this.todayWithdraw;
        StringBuilder sb2 = new StringBuilder("GiftCardData(giftCardList=");
        sb2.append(list);
        sb2.append(", yue=");
        sb2.append(yue);
        sb2.append(", todayWithdraw=");
        return AbstractC3879d.p(sb2, i7, ")");
    }

    public GiftCardData(List<GiftCardModel> giftCardList, Yue yue, int i7) {
        Intrinsics.checkNotNullParameter(giftCardList, "giftCardList");
        Intrinsics.checkNotNullParameter(yue, "yue");
        this.giftCardList = giftCardList;
        this.yue = yue;
        this.todayWithdraw = i7;
    }

    public /* synthetic */ GiftCardData(List list, Yue yue, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? w.f4882a : list, (i9 & 2) != 0 ? new Yue(null, null, null, null, null, 31, null) : yue, (i9 & 4) != 0 ? 0 : i7);
    }
}
