package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/example/shortsky/data/ChannelInfo;", "Landroid/os/Parcelable;", "", "adCount", "dramaPlayCount", "", "reportEffective", "<init>", "(IIZ)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "()Z", "copy", "(IIZ)Lcom/example/shortsky/data/ChannelInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getAdCount", "setAdCount", "(I)V", "getDramaPlayCount", "setDramaPlayCount", "Z", "getReportEffective", "setReportEffective", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChannelInfo implements Parcelable {
    public static final Parcelable.Creator<ChannelInfo> CREATOR = new Creator();

    @InterfaceC0981b("ad_count")
    private int adCount;

    @InterfaceC0981b("drama_play_count")
    private int dramaPlayCount;

    @InterfaceC0981b("report_effective")
    private boolean reportEffective;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ChannelInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChannelInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChannelInfo(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChannelInfo[] newArray(int i7) {
            return new ChannelInfo[i7];
        }
    }

    public ChannelInfo() {
        this(0, 0, false, 7, null);
    }

    public static /* synthetic */ ChannelInfo copy$default(ChannelInfo channelInfo, int i7, int i9, boolean z3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = channelInfo.adCount;
        }
        if ((i10 & 2) != 0) {
            i9 = channelInfo.dramaPlayCount;
        }
        if ((i10 & 4) != 0) {
            z3 = channelInfo.reportEffective;
        }
        return channelInfo.copy(i7, i9, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdCount() {
        return this.adCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDramaPlayCount() {
        return this.dramaPlayCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReportEffective() {
        return this.reportEffective;
    }

    public final ChannelInfo copy(int adCount, int dramaPlayCount, boolean reportEffective) {
        return new ChannelInfo(adCount, dramaPlayCount, reportEffective);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelInfo)) {
            return false;
        }
        ChannelInfo channelInfo = (ChannelInfo) other;
        return this.adCount == channelInfo.adCount && this.dramaPlayCount == channelInfo.dramaPlayCount && this.reportEffective == channelInfo.reportEffective;
    }

    public final int getAdCount() {
        return this.adCount;
    }

    public final int getDramaPlayCount() {
        return this.dramaPlayCount;
    }

    public final boolean getReportEffective() {
        return this.reportEffective;
    }

    public int hashCode() {
        return Boolean.hashCode(this.reportEffective) + e.a(this.dramaPlayCount, Integer.hashCode(this.adCount) * 31, 31);
    }

    public final void setAdCount(int i7) {
        this.adCount = i7;
    }

    public final void setDramaPlayCount(int i7) {
        this.dramaPlayCount = i7;
    }

    public final void setReportEffective(boolean z3) {
        this.reportEffective = z3;
    }

    public String toString() {
        int i7 = this.adCount;
        int i9 = this.dramaPlayCount;
        boolean z3 = this.reportEffective;
        StringBuilder sbS = AbstractC3879d.s("ChannelInfo(adCount=", i7, ", dramaPlayCount=", i9, ", reportEffective=");
        sbS.append(z3);
        sbS.append(")");
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.adCount);
        dest.writeInt(this.dramaPlayCount);
        dest.writeInt(this.reportEffective ? 1 : 0);
    }

    public ChannelInfo(int i7, int i9, boolean z3) {
        this.adCount = i7;
        this.dramaPlayCount = i9;
        this.reportEffective = z3;
    }

    public /* synthetic */ ChannelInfo(int i7, int i9, boolean z3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? false : z3);
    }
}
