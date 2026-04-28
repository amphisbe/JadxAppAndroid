package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/UserSignData;", "Landroid/os/Parcelable;", "", "yiqiandao", "", "todaySignCoin", "<init>", "(ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/example/shortsky/data/UserSignData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getYiqiandao", "Ljava/lang/String;", "getTodaySignCoin", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserSignData implements Parcelable {
    public static final Parcelable.Creator<UserSignData> CREATOR = new Creator();

    @InterfaceC0981b("today_sign_coin")
    private final String todaySignCoin;

    @InterfaceC0981b("yiqiandao")
    private final int yiqiandao;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserSignData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSignData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserSignData(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSignData[] newArray(int i7) {
            return new UserSignData[i7];
        }
    }

    public UserSignData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UserSignData copy$default(UserSignData userSignData, int i7, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = userSignData.yiqiandao;
        }
        if ((i9 & 2) != 0) {
            str = userSignData.todaySignCoin;
        }
        return userSignData.copy(i7, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getYiqiandao() {
        return this.yiqiandao;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTodaySignCoin() {
        return this.todaySignCoin;
    }

    public final UserSignData copy(int yiqiandao, String todaySignCoin) {
        Intrinsics.checkNotNullParameter(todaySignCoin, "todaySignCoin");
        return new UserSignData(yiqiandao, todaySignCoin);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSignData)) {
            return false;
        }
        UserSignData userSignData = (UserSignData) other;
        return this.yiqiandao == userSignData.yiqiandao && Intrinsics.areEqual(this.todaySignCoin, userSignData.todaySignCoin);
    }

    public final String getTodaySignCoin() {
        return this.todaySignCoin;
    }

    public final int getYiqiandao() {
        return this.yiqiandao;
    }

    public int hashCode() {
        return this.todaySignCoin.hashCode() + (Integer.hashCode(this.yiqiandao) * 31);
    }

    public String toString() {
        return "UserSignData(yiqiandao=" + this.yiqiandao + ", todaySignCoin=" + this.todaySignCoin + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.yiqiandao);
        dest.writeString(this.todaySignCoin);
    }

    public UserSignData(int i7, String todaySignCoin) {
        Intrinsics.checkNotNullParameter(todaySignCoin, "todaySignCoin");
        this.yiqiandao = i7;
        this.todaySignCoin = todaySignCoin;
    }

    public /* synthetic */ UserSignData(int i7, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str);
    }
}
