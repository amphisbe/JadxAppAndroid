package com.example.shortsky.data;

import K9.w;
import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010'R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010'R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010/R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010'¨\u00062"}, d2 = {"Lcom/example/shortsky/data/ShareData;", "Landroid/os/Parcelable;", "", "url", "image", CampaignEx.JSON_KEY_TITLE, "", CampaignEx.JSON_KEY_DESC, "inviteTotalRewardCoin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/example/shortsky/data/ShareData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getImage", "setImage", "getTitle", "setTitle", "Ljava/util/List;", "getDesc", "setDesc", "(Ljava/util/List;)V", "getInviteTotalRewardCoin", "setInviteTotalRewardCoin", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareData implements Parcelable {
    public static final Parcelable.Creator<ShareData> CREATOR = new Creator();

    @InterfaceC0981b(CampaignEx.JSON_KEY_DESC)
    private List<String> desc;

    @InterfaceC0981b("image")
    private String image;

    @InterfaceC0981b("invite_total_reward_coin")
    private String inviteTotalRewardCoin;

    @InterfaceC0981b(CampaignEx.JSON_KEY_TITLE)
    private String title;

    @InterfaceC0981b("url")
    private String url;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ShareData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareData[] newArray(int i7) {
            return new ShareData[i7];
        }
    }

    public ShareData() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareData copy$default(ShareData shareData, String str, String str2, String str3, List list, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = shareData.url;
        }
        if ((i7 & 2) != 0) {
            str2 = shareData.image;
        }
        String str5 = str2;
        if ((i7 & 4) != 0) {
            str3 = shareData.title;
        }
        String str6 = str3;
        if ((i7 & 8) != 0) {
            list = shareData.desc;
        }
        List list2 = list;
        if ((i7 & 16) != 0) {
            str4 = shareData.inviteTotalRewardCoin;
        }
        return shareData.copy(str, str5, str6, list2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<String> component4() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInviteTotalRewardCoin() {
        return this.inviteTotalRewardCoin;
    }

    public final ShareData copy(String url, String image, String title, List<String> desc, String inviteTotalRewardCoin) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(inviteTotalRewardCoin, "inviteTotalRewardCoin");
        return new ShareData(url, image, title, desc, inviteTotalRewardCoin);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareData)) {
            return false;
        }
        ShareData shareData = (ShareData) other;
        return Intrinsics.areEqual(this.url, shareData.url) && Intrinsics.areEqual(this.image, shareData.image) && Intrinsics.areEqual(this.title, shareData.title) && Intrinsics.areEqual(this.desc, shareData.desc) && Intrinsics.areEqual(this.inviteTotalRewardCoin, shareData.inviteTotalRewardCoin);
    }

    public final List<String> getDesc() {
        return this.desc;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getInviteTotalRewardCoin() {
        return this.inviteTotalRewardCoin;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.inviteTotalRewardCoin.hashCode() + AbstractC4549a.d(this.desc, AbstractC3879d.f(AbstractC3879d.f(this.url.hashCode() * 31, 31, this.image), 31, this.title), 31);
    }

    public final void setDesc(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.desc = list;
    }

    public final void setImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.image = str;
    }

    public final void setInviteTotalRewardCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inviteTotalRewardCoin = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        String str = this.url;
        String str2 = this.image;
        String str3 = this.title;
        List<String> list = this.desc;
        String str4 = this.inviteTotalRewardCoin;
        StringBuilder sbQ = a.q("ShareData(url=", str, ", image=", str2, ", title=");
        sbQ.append(str3);
        sbQ.append(", desc=");
        sbQ.append(list);
        sbQ.append(", inviteTotalRewardCoin=");
        return e.i(sbQ, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.url);
        dest.writeString(this.image);
        dest.writeString(this.title);
        dest.writeStringList(this.desc);
        dest.writeString(this.inviteTotalRewardCoin);
    }

    public ShareData(String url, String image, String title, List<String> desc, String inviteTotalRewardCoin) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(inviteTotalRewardCoin, "inviteTotalRewardCoin");
        this.url = url;
        this.image = image;
        this.title = title;
        this.desc = desc;
        this.inviteTotalRewardCoin = inviteTotalRewardCoin;
    }

    public /* synthetic */ ShareData(String str, String str2, String str3, List list, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? w.f4882a : list, (i7 & 16) != 0 ? "" : str4);
    }
}
