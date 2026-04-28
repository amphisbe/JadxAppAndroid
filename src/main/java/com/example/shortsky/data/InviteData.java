package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/example/shortsky/data/InviteData;", "Landroid/os/Parcelable;", "", MetricsSQLiteCacheKt.METRICS_COUNT, "rewardCoin", "<init>", "(II)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "copy", "(II)Lcom/example/shortsky/data/InviteData;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCount", "setCount", "(I)V", "getRewardCoin", "setRewardCoin", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InviteData implements Parcelable {
    public static final Parcelable.Creator<InviteData> CREATOR = new Creator();

    @InterfaceC0981b(MetricsSQLiteCacheKt.METRICS_COUNT)
    private int count;

    @InterfaceC0981b("reward_coin")
    private int rewardCoin;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InviteData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InviteData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InviteData(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InviteData[] newArray(int i7) {
            return new InviteData[i7];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InviteData() {
        int i7 = 0;
        this(i7, i7, 3, null);
    }

    public static /* synthetic */ InviteData copy$default(InviteData inviteData, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = inviteData.count;
        }
        if ((i10 & 2) != 0) {
            i9 = inviteData.rewardCoin;
        }
        return inviteData.copy(i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRewardCoin() {
        return this.rewardCoin;
    }

    public final InviteData copy(int count, int rewardCoin) {
        return new InviteData(count, rewardCoin);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteData)) {
            return false;
        }
        InviteData inviteData = (InviteData) other;
        return this.count == inviteData.count && this.rewardCoin == inviteData.rewardCoin;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getRewardCoin() {
        return this.rewardCoin;
    }

    public int hashCode() {
        return Integer.hashCode(this.rewardCoin) + (Integer.hashCode(this.count) * 31);
    }

    public final void setCount(int i7) {
        this.count = i7;
    }

    public final void setRewardCoin(int i7) {
        this.rewardCoin = i7;
    }

    public String toString() {
        return AbstractC4549a.f("InviteData(count=", this.count, ", rewardCoin=", this.rewardCoin, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.count);
        dest.writeInt(this.rewardCoin);
    }

    public InviteData(int i7, int i9) {
        this.count = i7;
        this.rewardCoin = i9;
    }

    public /* synthetic */ InviteData(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
    }
}
