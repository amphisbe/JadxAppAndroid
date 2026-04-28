package com.example.shortsky.data;

import K9.w;
import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002,-B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J:\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010%R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010%R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/example/shortsky/data/KolData;", "Landroid/os/Parcelable;", "", "Lcom/example/shortsky/data/KolData$InviteRewardConfig;", "inviteRewardConfig", "Lcom/example/shortsky/data/KolData$ContactData;", "contactList", "", "currMonthCoin", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;I)Lcom/example/shortsky/data/KolData;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getInviteRewardConfig", "setInviteRewardConfig", "(Ljava/util/List;)V", "getContactList", "setContactList", "I", "getCurrMonthCoin", "setCurrMonthCoin", "(I)V", "InviteRewardConfig", "ContactData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KolData implements Parcelable {
    public static final Parcelable.Creator<KolData> CREATOR = new Creator();

    @InterfaceC0981b("contact_list")
    private List<ContactData> contactList;

    @InterfaceC0981b("curr_month_coin")
    private int currMonthCoin;

    @InterfaceC0981b("invite_reward_config")
    private List<InviteRewardConfig> inviteRewardConfig;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015JL\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010'R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010'R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010'R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010'R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010'¨\u00062"}, d2 = {"Lcom/example/shortsky/data/KolData$ContactData;", "Landroid/os/Parcelable;", "", "platformName", "accountLink", TtmlNode.ATTR_TTS_COLOR, RewardPlus.ICON, "iconColorless", "iconColorfull", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/data/KolData$ContactData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPlatformName", "setPlatformName", "(Ljava/lang/String;)V", "getAccountLink", "setAccountLink", "getColor", "setColor", "getIcon", "setIcon", "getIconColorless", "setIconColorless", "getIconColorfull", "setIconColorfull", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ContactData implements Parcelable {
        public static final Parcelable.Creator<ContactData> CREATOR = new Creator();

        @InterfaceC0981b("account_link")
        private String accountLink;

        @InterfaceC0981b(TtmlNode.ATTR_TTS_COLOR)
        private String color;

        @InterfaceC0981b(RewardPlus.ICON)
        private String icon;

        @InterfaceC0981b("icon_colorfull")
        private String iconColorfull;

        @InterfaceC0981b("icon_colorless")
        private String iconColorless;

        @InterfaceC0981b("platform_name")
        private String platformName;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ContactData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContactData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ContactData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContactData[] newArray(int i7) {
                return new ContactData[i7];
            }
        }

        public ContactData() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ ContactData copy$default(ContactData contactData, String str, String str2, String str3, String str4, String str5, String str6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = contactData.platformName;
            }
            if ((i7 & 2) != 0) {
                str2 = contactData.accountLink;
            }
            String str7 = str2;
            if ((i7 & 4) != 0) {
                str3 = contactData.color;
            }
            String str8 = str3;
            if ((i7 & 8) != 0) {
                str4 = contactData.icon;
            }
            String str9 = str4;
            if ((i7 & 16) != 0) {
                str5 = contactData.iconColorless;
            }
            String str10 = str5;
            if ((i7 & 32) != 0) {
                str6 = contactData.iconColorfull;
            }
            return contactData.copy(str, str7, str8, str9, str10, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlatformName() {
            return this.platformName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccountLink() {
            return this.accountLink;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIconColorless() {
            return this.iconColorless;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getIconColorfull() {
            return this.iconColorfull;
        }

        public final ContactData copy(String platformName, String accountLink, String color, String icon, String iconColorless, String iconColorfull) {
            Intrinsics.checkNotNullParameter(platformName, "platformName");
            Intrinsics.checkNotNullParameter(accountLink, "accountLink");
            Intrinsics.checkNotNullParameter(color, "color");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(iconColorless, "iconColorless");
            Intrinsics.checkNotNullParameter(iconColorfull, "iconColorfull");
            return new ContactData(platformName, accountLink, color, icon, iconColorless, iconColorfull);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactData)) {
                return false;
            }
            ContactData contactData = (ContactData) other;
            return Intrinsics.areEqual(this.platformName, contactData.platformName) && Intrinsics.areEqual(this.accountLink, contactData.accountLink) && Intrinsics.areEqual(this.color, contactData.color) && Intrinsics.areEqual(this.icon, contactData.icon) && Intrinsics.areEqual(this.iconColorless, contactData.iconColorless) && Intrinsics.areEqual(this.iconColorfull, contactData.iconColorfull);
        }

        public final String getAccountLink() {
            return this.accountLink;
        }

        public final String getColor() {
            return this.color;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getIconColorfull() {
            return this.iconColorfull;
        }

        public final String getIconColorless() {
            return this.iconColorless;
        }

        public final String getPlatformName() {
            return this.platformName;
        }

        public int hashCode() {
            return this.iconColorfull.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.platformName.hashCode() * 31, 31, this.accountLink), 31, this.color), 31, this.icon), 31, this.iconColorless);
        }

        public final void setAccountLink(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.accountLink = str;
        }

        public final void setColor(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.color = str;
        }

        public final void setIcon(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.icon = str;
        }

        public final void setIconColorfull(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.iconColorfull = str;
        }

        public final void setIconColorless(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.iconColorless = str;
        }

        public final void setPlatformName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.platformName = str;
        }

        public String toString() {
            String str = this.platformName;
            String str2 = this.accountLink;
            String str3 = this.color;
            String str4 = this.icon;
            String str5 = this.iconColorless;
            String str6 = this.iconColorfull;
            StringBuilder sbQ = a.q("ContactData(platformName=", str, ", accountLink=", str2, ", color=");
            AbstractC3879d.w(sbQ, str3, ", icon=", str4, ", iconColorless=");
            return e.j(sbQ, str5, ", iconColorfull=", str6, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.platformName);
            dest.writeString(this.accountLink);
            dest.writeString(this.color);
            dest.writeString(this.icon);
            dest.writeString(this.iconColorless);
            dest.writeString(this.iconColorfull);
        }

        public ContactData(String platformName, String accountLink, String color, String icon, String iconColorless, String iconColorfull) {
            Intrinsics.checkNotNullParameter(platformName, "platformName");
            Intrinsics.checkNotNullParameter(accountLink, "accountLink");
            Intrinsics.checkNotNullParameter(color, "color");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(iconColorless, "iconColorless");
            Intrinsics.checkNotNullParameter(iconColorfull, "iconColorfull");
            this.platformName = platformName;
            this.accountLink = accountLink;
            this.color = color;
            this.icon = icon;
            this.iconColorless = iconColorless;
            this.iconColorfull = iconColorfull;
        }

        public /* synthetic */ ContactData(String str, String str2, String str3, String str4, String str5, String str6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? "" : str4, (i7 & 16) != 0 ? "" : str5, (i7 & 32) != 0 ? "" : str6);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<KolData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KolData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i7 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i7);
            for (int i9 = 0; i9 != i7; i9++) {
                arrayList.add(InviteRewardConfig.CREATOR.createFromParcel(parcel));
            }
            int i10 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList2.add(ContactData.CREATOR.createFromParcel(parcel));
            }
            return new KolData(arrayList, arrayList2, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KolData[] newArray(int i7) {
            return new KolData[i7];
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013JL\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010'R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010'R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010'R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010'R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/example/shortsky/data/KolData$InviteRewardConfig;", "Landroid/os/Parcelable;", "", "step", "coin", "coinFormat", "money", "moneyFormat", "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/example/shortsky/data/KolData$InviteRewardConfig;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStep", "setStep", "(Ljava/lang/String;)V", "getCoin", "setCoin", "getCoinFormat", "setCoinFormat", "getMoney", "setMoney", "getMoneyFormat", "setMoneyFormat", "I", "getStatus", "setStatus", "(I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InviteRewardConfig implements Parcelable {
        public static final Parcelable.Creator<InviteRewardConfig> CREATOR = new Creator();

        @InterfaceC0981b("coin")
        private String coin;

        @InterfaceC0981b("coin_format")
        private String coinFormat;

        @InterfaceC0981b("money")
        private String money;

        @InterfaceC0981b("money_format")
        private String moneyFormat;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        @InterfaceC0981b("step")
        private String step;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InviteRewardConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InviteRewardConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InviteRewardConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InviteRewardConfig[] newArray(int i7) {
                return new InviteRewardConfig[i7];
            }
        }

        public InviteRewardConfig() {
            this(null, null, null, null, null, 0, 63, null);
        }

        public static /* synthetic */ InviteRewardConfig copy$default(InviteRewardConfig inviteRewardConfig, String str, String str2, String str3, String str4, String str5, int i7, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = inviteRewardConfig.step;
            }
            if ((i9 & 2) != 0) {
                str2 = inviteRewardConfig.coin;
            }
            String str6 = str2;
            if ((i9 & 4) != 0) {
                str3 = inviteRewardConfig.coinFormat;
            }
            String str7 = str3;
            if ((i9 & 8) != 0) {
                str4 = inviteRewardConfig.money;
            }
            String str8 = str4;
            if ((i9 & 16) != 0) {
                str5 = inviteRewardConfig.moneyFormat;
            }
            String str9 = str5;
            if ((i9 & 32) != 0) {
                i7 = inviteRewardConfig.status;
            }
            return inviteRewardConfig.copy(str, str6, str7, str8, str9, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCoinFormat() {
            return this.coinFormat;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMoney() {
            return this.money;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMoneyFormat() {
            return this.moneyFormat;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final InviteRewardConfig copy(String step, String coin, String coinFormat, String money, String moneyFormat, int status) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(coinFormat, "coinFormat");
            Intrinsics.checkNotNullParameter(money, "money");
            Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
            return new InviteRewardConfig(step, coin, coinFormat, money, moneyFormat, status);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteRewardConfig)) {
                return false;
            }
            InviteRewardConfig inviteRewardConfig = (InviteRewardConfig) other;
            return Intrinsics.areEqual(this.step, inviteRewardConfig.step) && Intrinsics.areEqual(this.coin, inviteRewardConfig.coin) && Intrinsics.areEqual(this.coinFormat, inviteRewardConfig.coinFormat) && Intrinsics.areEqual(this.money, inviteRewardConfig.money) && Intrinsics.areEqual(this.moneyFormat, inviteRewardConfig.moneyFormat) && this.status == inviteRewardConfig.status;
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getCoinFormat() {
            return this.coinFormat;
        }

        public final String getMoney() {
            return this.money;
        }

        public final String getMoneyFormat() {
            return this.moneyFormat;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getStep() {
            return this.step;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.step.hashCode() * 31, 31, this.coin), 31, this.coinFormat), 31, this.money), 31, this.moneyFormat);
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setCoinFormat(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coinFormat = str;
        }

        public final void setMoney(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.money = str;
        }

        public final void setMoneyFormat(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.moneyFormat = str;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final void setStep(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.step = str;
        }

        public String toString() {
            String str = this.step;
            String str2 = this.coin;
            String str3 = this.coinFormat;
            String str4 = this.money;
            String str5 = this.moneyFormat;
            int i7 = this.status;
            StringBuilder sbQ = a.q("InviteRewardConfig(step=", str, ", coin=", str2, ", coinFormat=");
            AbstractC3879d.w(sbQ, str3, ", money=", str4, ", moneyFormat=");
            sbQ.append(str5);
            sbQ.append(", status=");
            sbQ.append(i7);
            sbQ.append(")");
            return sbQ.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.step);
            dest.writeString(this.coin);
            dest.writeString(this.coinFormat);
            dest.writeString(this.money);
            dest.writeString(this.moneyFormat);
            dest.writeInt(this.status);
        }

        public InviteRewardConfig(String step, String coin, String coinFormat, String money, String moneyFormat, int i7) {
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(coin, "coin");
            Intrinsics.checkNotNullParameter(coinFormat, "coinFormat");
            Intrinsics.checkNotNullParameter(money, "money");
            Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
            this.step = step;
            this.coin = coin;
            this.coinFormat = coinFormat;
            this.money = money;
            this.moneyFormat = moneyFormat;
            this.status = i7;
        }

        public /* synthetic */ InviteRewardConfig(String str, String str2, String str3, String str4, String str5, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? "" : str2, (i9 & 4) != 0 ? "" : str3, (i9 & 8) != 0 ? "" : str4, (i9 & 16) == 0 ? str5 : "", (i9 & 32) != 0 ? 0 : i7);
        }
    }

    public KolData() {
        this(null, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KolData copy$default(KolData kolData, List list, List list2, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = kolData.inviteRewardConfig;
        }
        if ((i9 & 2) != 0) {
            list2 = kolData.contactList;
        }
        if ((i9 & 4) != 0) {
            i7 = kolData.currMonthCoin;
        }
        return kolData.copy(list, list2, i7);
    }

    public final List<InviteRewardConfig> component1() {
        return this.inviteRewardConfig;
    }

    public final List<ContactData> component2() {
        return this.contactList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurrMonthCoin() {
        return this.currMonthCoin;
    }

    public final KolData copy(List<InviteRewardConfig> inviteRewardConfig, List<ContactData> contactList, int currMonthCoin) {
        Intrinsics.checkNotNullParameter(inviteRewardConfig, "inviteRewardConfig");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        return new KolData(inviteRewardConfig, contactList, currMonthCoin);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KolData)) {
            return false;
        }
        KolData kolData = (KolData) other;
        return Intrinsics.areEqual(this.inviteRewardConfig, kolData.inviteRewardConfig) && Intrinsics.areEqual(this.contactList, kolData.contactList) && this.currMonthCoin == kolData.currMonthCoin;
    }

    public final List<ContactData> getContactList() {
        return this.contactList;
    }

    public final int getCurrMonthCoin() {
        return this.currMonthCoin;
    }

    public final List<InviteRewardConfig> getInviteRewardConfig() {
        return this.inviteRewardConfig;
    }

    public int hashCode() {
        return Integer.hashCode(this.currMonthCoin) + AbstractC4549a.d(this.contactList, this.inviteRewardConfig.hashCode() * 31, 31);
    }

    public final void setContactList(List<ContactData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contactList = list;
    }

    public final void setCurrMonthCoin(int i7) {
        this.currMonthCoin = i7;
    }

    public final void setInviteRewardConfig(List<InviteRewardConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.inviteRewardConfig = list;
    }

    public String toString() {
        List<InviteRewardConfig> list = this.inviteRewardConfig;
        List<ContactData> list2 = this.contactList;
        int i7 = this.currMonthCoin;
        StringBuilder sb2 = new StringBuilder("KolData(inviteRewardConfig=");
        sb2.append(list);
        sb2.append(", contactList=");
        sb2.append(list2);
        sb2.append(", currMonthCoin=");
        return AbstractC3879d.p(sb2, i7, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InviteRewardConfig> list = this.inviteRewardConfig;
        dest.writeInt(list.size());
        Iterator<InviteRewardConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<ContactData> list2 = this.contactList;
        dest.writeInt(list2.size());
        Iterator<ContactData> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.currMonthCoin);
    }

    public KolData(List<InviteRewardConfig> inviteRewardConfig, List<ContactData> contactList, int i7) {
        Intrinsics.checkNotNullParameter(inviteRewardConfig, "inviteRewardConfig");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        this.inviteRewardConfig = inviteRewardConfig;
        this.contactList = contactList;
        this.currMonthCoin = i7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KolData(List list, List list2, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        int i10 = i9 & 1;
        w wVar = w.f4882a;
        this(i10 != 0 ? wVar : list, (i9 & 2) != 0 ? wVar : list2, (i9 & 4) != 0 ? 0 : i7);
    }
}
