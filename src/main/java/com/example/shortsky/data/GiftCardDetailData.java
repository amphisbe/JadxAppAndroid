package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.example.shortsky.model.GiftCardModel;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/GiftCardDetailData;", "", "giftCard", "Lcom/example/shortsky/model/GiftCardModel;", "content", "", "emailTaskKey", "emailBindCoin", "<init>", "(Lcom/example/shortsky/model/GiftCardModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGiftCard", "()Lcom/example/shortsky/model/GiftCardModel;", "getContent", "()Ljava/lang/String;", "getEmailTaskKey", "getEmailBindCoin", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GiftCardDetailData {

    @InterfaceC0981b("content")
    private final String content;

    @InterfaceC0981b("email_bind_coin")
    private final String emailBindCoin;

    @InterfaceC0981b("email_task_key")
    private final String emailTaskKey;

    @InterfaceC0981b("gift_card")
    private final GiftCardModel giftCard;

    public GiftCardDetailData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ GiftCardDetailData copy$default(GiftCardDetailData giftCardDetailData, GiftCardModel giftCardModel, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            giftCardModel = giftCardDetailData.giftCard;
        }
        if ((i7 & 2) != 0) {
            str = giftCardDetailData.content;
        }
        if ((i7 & 4) != 0) {
            str2 = giftCardDetailData.emailTaskKey;
        }
        if ((i7 & 8) != 0) {
            str3 = giftCardDetailData.emailBindCoin;
        }
        return giftCardDetailData.copy(giftCardModel, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GiftCardModel getGiftCard() {
        return this.giftCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailTaskKey() {
        return this.emailTaskKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmailBindCoin() {
        return this.emailBindCoin;
    }

    public final GiftCardDetailData copy(GiftCardModel giftCard, String content, String emailTaskKey, String emailBindCoin) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(emailTaskKey, "emailTaskKey");
        Intrinsics.checkNotNullParameter(emailBindCoin, "emailBindCoin");
        return new GiftCardDetailData(giftCard, content, emailTaskKey, emailBindCoin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardDetailData)) {
            return false;
        }
        GiftCardDetailData giftCardDetailData = (GiftCardDetailData) other;
        return Intrinsics.areEqual(this.giftCard, giftCardDetailData.giftCard) && Intrinsics.areEqual(this.content, giftCardDetailData.content) && Intrinsics.areEqual(this.emailTaskKey, giftCardDetailData.emailTaskKey) && Intrinsics.areEqual(this.emailBindCoin, giftCardDetailData.emailBindCoin);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getEmailBindCoin() {
        return this.emailBindCoin;
    }

    public final String getEmailTaskKey() {
        return this.emailTaskKey;
    }

    public final GiftCardModel getGiftCard() {
        return this.giftCard;
    }

    public int hashCode() {
        GiftCardModel giftCardModel = this.giftCard;
        return this.emailBindCoin.hashCode() + AbstractC3879d.f(AbstractC3879d.f((giftCardModel == null ? 0 : giftCardModel.hashCode()) * 31, 31, this.content), 31, this.emailTaskKey);
    }

    public String toString() {
        GiftCardModel giftCardModel = this.giftCard;
        String str = this.content;
        String str2 = this.emailTaskKey;
        String str3 = this.emailBindCoin;
        StringBuilder sb2 = new StringBuilder("GiftCardDetailData(giftCard=");
        sb2.append(giftCardModel);
        sb2.append(", content=");
        sb2.append(str);
        sb2.append(", emailTaskKey=");
        return e.j(sb2, str2, ", emailBindCoin=", str3, ")");
    }

    public GiftCardDetailData(GiftCardModel giftCardModel, String content, String emailTaskKey, String emailBindCoin) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(emailTaskKey, "emailTaskKey");
        Intrinsics.checkNotNullParameter(emailBindCoin, "emailBindCoin");
        this.giftCard = giftCardModel;
        this.content = content;
        this.emailTaskKey = emailTaskKey;
        this.emailBindCoin = emailBindCoin;
    }

    public /* synthetic */ GiftCardDetailData(GiftCardModel giftCardModel, String str, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : giftCardModel, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? "" : str2, (i7 & 8) != 0 ? "" : str3);
    }
}
