package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\fJ8\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b\u0003\u0010\u0014\"\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b\u0004\u0010\u0014\"\u0004\b&\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010*R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/example/shortsky/data/VipData;", "Landroid/os/Parcelable;", "", "isVip", "isSub", "", "expireTime", "", "name", "<init>", "(IIJLjava/lang/String;)V", "getTimeStr", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "()J", "component4", "copy", "(IIJLjava/lang/String;)Lcom/example/shortsky/data/VipData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "setVip", "(I)V", "setSub", "J", "getExpireTime", "setExpireTime", "(J)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VipData implements Parcelable {
    public static final Parcelable.Creator<VipData> CREATOR = new Creator();

    @InterfaceC0981b("expireTime")
    private long expireTime;

    @InterfaceC0981b("isSub")
    private int isSub;

    @InterfaceC0981b("isVip")
    private int isVip;

    @InterfaceC0981b("name")
    private String name;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VipData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VipData(parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipData[] newArray(int i7) {
            return new VipData[i7];
        }
    }

    public VipData() {
        this(0, 0, 0L, null, 15, null);
    }

    public static /* synthetic */ VipData copy$default(VipData vipData, int i7, int i9, long j, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = vipData.isVip;
        }
        if ((i10 & 2) != 0) {
            i9 = vipData.isSub;
        }
        int i11 = i9;
        if ((i10 & 4) != 0) {
            j = vipData.expireTime;
        }
        long j9 = j;
        if ((i10 & 8) != 0) {
            str = vipData.name;
        }
        return vipData.copy(i7, i11, j9, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsVip() {
        return this.isVip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsSub() {
        return this.isSub;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final VipData copy(int isVip, int isSub, long expireTime, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new VipData(isVip, isSub, expireTime, name);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipData)) {
            return false;
        }
        VipData vipData = (VipData) other;
        return this.isVip == vipData.isVip && this.isSub == vipData.isSub && this.expireTime == vipData.expireTime && Intrinsics.areEqual(this.name, vipData.name);
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTimeStr() {
        long j = this.expireTime * ((long) 1000);
        String format = (2 & 2) != 0 ? "yyyy-MM-dd" : null;
        Intrinsics.checkNotNullParameter(format, "format");
        String str = new SimpleDateFormat(format, Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public int hashCode() {
        return this.name.hashCode() + AbstractC4549a.c(this.expireTime, e.a(this.isSub, Integer.hashCode(this.isVip) * 31, 31), 31);
    }

    public final int isSub() {
        return this.isSub;
    }

    public final int isVip() {
        return this.isVip;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setSub(int i7) {
        this.isSub = i7;
    }

    public final void setVip(int i7) {
        this.isVip = i7;
    }

    public String toString() {
        int i7 = this.isVip;
        int i9 = this.isSub;
        long j = this.expireTime;
        String str = this.name;
        StringBuilder sbS = AbstractC3879d.s("VipData(isVip=", i7, ", isSub=", i9, ", expireTime=");
        sbS.append(j);
        sbS.append(", name=");
        sbS.append(str);
        sbS.append(")");
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isVip);
        dest.writeInt(this.isSub);
        dest.writeLong(this.expireTime);
        dest.writeString(this.name);
    }

    public VipData(int i7, int i9, long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.isVip = i7;
        this.isSub = i9;
        this.expireTime = j;
        this.name = name;
    }

    public /* synthetic */ VipData(int i7, int i9, long j, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) == 0 ? i9 : 0, (i10 & 4) != 0 ? 0L : j, (i10 & 8) != 0 ? "" : str);
    }
}
