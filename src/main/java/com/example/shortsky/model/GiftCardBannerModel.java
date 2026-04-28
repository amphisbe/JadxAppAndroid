package com.example.shortsky.model;

import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/model/GiftCardBannerModel;", "", "nickname", "", CampaignEx.JSON_KEY_TIMESTAMP, "", "cardName", "timeFmt", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getNickname", "()Ljava/lang/String;", "getTimestamp", "()J", "getCardName", "getTimeFmt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GiftCardBannerModel {

    @InterfaceC0981b("card_name")
    private final String cardName;

    @InterfaceC0981b("nickname")
    private final String nickname;

    @InterfaceC0981b("time_fmt")
    private final String timeFmt;

    @InterfaceC0981b(CampaignEx.JSON_KEY_TIMESTAMP)
    private final long timestamp;

    public GiftCardBannerModel(String nickname, long j, String cardName, String timeFmt) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(timeFmt, "timeFmt");
        this.nickname = nickname;
        this.timestamp = j;
        this.cardName = cardName;
        this.timeFmt = timeFmt;
    }

    public static /* synthetic */ GiftCardBannerModel copy$default(GiftCardBannerModel giftCardBannerModel, String str, long j, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = giftCardBannerModel.nickname;
        }
        if ((i7 & 2) != 0) {
            j = giftCardBannerModel.timestamp;
        }
        long j9 = j;
        if ((i7 & 4) != 0) {
            str2 = giftCardBannerModel.cardName;
        }
        String str4 = str2;
        if ((i7 & 8) != 0) {
            str3 = giftCardBannerModel.timeFmt;
        }
        return giftCardBannerModel.copy(str, j9, str4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimeFmt() {
        return this.timeFmt;
    }

    public final GiftCardBannerModel copy(String nickname, long timestamp, String cardName, String timeFmt) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(timeFmt, "timeFmt");
        return new GiftCardBannerModel(nickname, timestamp, cardName, timeFmt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardBannerModel)) {
            return false;
        }
        GiftCardBannerModel giftCardBannerModel = (GiftCardBannerModel) other;
        return Intrinsics.areEqual(this.nickname, giftCardBannerModel.nickname) && this.timestamp == giftCardBannerModel.timestamp && Intrinsics.areEqual(this.cardName, giftCardBannerModel.cardName) && Intrinsics.areEqual(this.timeFmt, giftCardBannerModel.timeFmt);
    }

    public final String getCardName() {
        return this.cardName;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getTimeFmt() {
        return this.timeFmt;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timeFmt.hashCode() + AbstractC3879d.f(AbstractC4549a.c(this.timestamp, this.nickname.hashCode() * 31, 31), 31, this.cardName);
    }

    public String toString() {
        String str = this.nickname;
        long j = this.timestamp;
        String str2 = this.cardName;
        String str3 = this.timeFmt;
        StringBuilder sb2 = new StringBuilder("GiftCardBannerModel(nickname=");
        sb2.append(str);
        sb2.append(", timestamp=");
        sb2.append(j);
        AbstractC3879d.w(sb2, ", cardName=", str2, ", timeFmt=", str3);
        sb2.append(")");
        return sb2.toString();
    }
}
