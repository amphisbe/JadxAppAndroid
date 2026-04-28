package com.example.shortsky.data;

import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018Jj\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b2\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b3\u0010\u0018¨\u00064"}, d2 = {"Lcom/example/shortsky/data/Contact;", "Landroid/os/Parcelable;", "", "platformName", "accountLink", TtmlNode.ATTR_TTS_COLOR, RewardPlus.ICON, "iconColorless", "iconColorfull", "iconNew", "colorStart", "colorEnd", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/data/Contact;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPlatformName", "getAccountLink", "getColor", "getIcon", "getIconColorless", "getIconColorfull", "getIconNew", "getColorStart", "getColorEnd", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Contact implements Parcelable {
    public static final Parcelable.Creator<Contact> CREATOR = new Creator();

    @InterfaceC0981b("account_link")
    private final String accountLink;

    @InterfaceC0981b(TtmlNode.ATTR_TTS_COLOR)
    private final String color;

    @InterfaceC0981b("color_2")
    private final String colorEnd;

    @InterfaceC0981b("color_1")
    private final String colorStart;

    @InterfaceC0981b(RewardPlus.ICON)
    private final String icon;

    @InterfaceC0981b("icon_colorfull")
    private final String iconColorfull;

    @InterfaceC0981b("icon_colorless")
    private final String iconColorless;

    @InterfaceC0981b("icon_new")
    private final String iconNew;

    @InterfaceC0981b("platform_name")
    private final String platformName;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Contact> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Contact createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Contact(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Contact[] newArray(int i7) {
            return new Contact[i7];
        }
    }

    public Contact() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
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

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconNew() {
        return this.iconNew;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getColorStart() {
        return this.colorStart;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getColorEnd() {
        return this.colorEnd;
    }

    public final Contact copy(String platformName, String accountLink, String color, String icon, String iconColorless, String iconColorfull, String iconNew, String colorStart, String colorEnd) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        Intrinsics.checkNotNullParameter(accountLink, "accountLink");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(iconColorless, "iconColorless");
        Intrinsics.checkNotNullParameter(iconColorfull, "iconColorfull");
        Intrinsics.checkNotNullParameter(iconNew, "iconNew");
        Intrinsics.checkNotNullParameter(colorStart, "colorStart");
        Intrinsics.checkNotNullParameter(colorEnd, "colorEnd");
        return new Contact(platformName, accountLink, color, icon, iconColorless, iconColorfull, iconNew, colorStart, colorEnd);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) other;
        return Intrinsics.areEqual(this.platformName, contact.platformName) && Intrinsics.areEqual(this.accountLink, contact.accountLink) && Intrinsics.areEqual(this.color, contact.color) && Intrinsics.areEqual(this.icon, contact.icon) && Intrinsics.areEqual(this.iconColorless, contact.iconColorless) && Intrinsics.areEqual(this.iconColorfull, contact.iconColorfull) && Intrinsics.areEqual(this.iconNew, contact.iconNew) && Intrinsics.areEqual(this.colorStart, contact.colorStart) && Intrinsics.areEqual(this.colorEnd, contact.colorEnd);
    }

    public final String getAccountLink() {
        return this.accountLink;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getColorEnd() {
        return this.colorEnd;
    }

    public final String getColorStart() {
        return this.colorStart;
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

    public final String getIconNew() {
        return this.iconNew;
    }

    public final String getPlatformName() {
        return this.platformName;
    }

    public int hashCode() {
        return this.colorEnd.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.platformName.hashCode() * 31, 31, this.accountLink), 31, this.color), 31, this.icon), 31, this.iconColorless), 31, this.iconColorfull), 31, this.iconNew), 31, this.colorStart);
    }

    public String toString() {
        String str = this.platformName;
        String str2 = this.accountLink;
        String str3 = this.color;
        String str4 = this.icon;
        String str5 = this.iconColorless;
        String str6 = this.iconColorfull;
        String str7 = this.iconNew;
        String str8 = this.colorStart;
        String str9 = this.colorEnd;
        StringBuilder sbQ = a.q("Contact(platformName=", str, ", accountLink=", str2, ", color=");
        AbstractC3879d.w(sbQ, str3, ", icon=", str4, ", iconColorless=");
        AbstractC3879d.w(sbQ, str5, ", iconColorfull=", str6, ", iconNew=");
        AbstractC3879d.w(sbQ, str7, ", colorStart=", str8, ", colorEnd=");
        return e.i(sbQ, str9, ")");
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
        dest.writeString(this.iconNew);
        dest.writeString(this.colorStart);
        dest.writeString(this.colorEnd);
    }

    public Contact(String platformName, String accountLink, String color, String icon, String iconColorless, String iconColorfull, String iconNew, String colorStart, String colorEnd) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        Intrinsics.checkNotNullParameter(accountLink, "accountLink");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(iconColorless, "iconColorless");
        Intrinsics.checkNotNullParameter(iconColorfull, "iconColorfull");
        Intrinsics.checkNotNullParameter(iconNew, "iconNew");
        Intrinsics.checkNotNullParameter(colorStart, "colorStart");
        Intrinsics.checkNotNullParameter(colorEnd, "colorEnd");
        this.platformName = platformName;
        this.accountLink = accountLink;
        this.color = color;
        this.icon = icon;
        this.iconColorless = iconColorless;
        this.iconColorfull = iconColorfull;
        this.iconNew = iconNew;
        this.colorStart = colorStart;
        this.colorEnd = colorEnd;
    }

    public /* synthetic */ Contact(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? "" : str4, (i7 & 16) != 0 ? "" : str5, (i7 & 32) != 0 ? "" : str6, (i7 & 64) != 0 ? "" : str7, (i7 & 128) != 0 ? "" : str8, (i7 & 256) == 0 ? str9 : "");
    }
}
