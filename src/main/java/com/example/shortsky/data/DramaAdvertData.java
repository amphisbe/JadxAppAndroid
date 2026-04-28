package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.example.shortsky.model.PlayingAdModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0015J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010*R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010*R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010*R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010*R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010*¨\u00065"}, d2 = {"Lcom/example/shortsky/data/DramaAdvertData;", "Landroid/os/Parcelable;", "", "today", "switch", "showType", "todayNum", "showNum", "showTime", "<init>", "(IIIIII)V", "Lcom/example/shortsky/model/PlayingAdModel;", "toPlayingAdModel", "()Lcom/example/shortsky/model/PlayingAdModel;", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIIII)Lcom/example/shortsky/data/DramaAdvertData;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getToday", "setToday", "(I)V", "getSwitch", "setSwitch", "getShowType", "setShowType", "getTodayNum", "setTodayNum", "getShowNum", "setShowNum", "getShowTime", "setShowTime", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaAdvertData implements Parcelable {
    public static final Parcelable.Creator<DramaAdvertData> CREATOR = new Creator();

    @InterfaceC0981b("show_num")
    private int showNum;

    @InterfaceC0981b("show_time")
    private int showTime;

    @InterfaceC0981b(CampaignEx.KEY_SHOW_TYPE)
    private int showType;

    @InterfaceC0981b("switch")
    private int switch;

    @InterfaceC0981b("today")
    private int today;

    @InterfaceC0981b("today_num")
    private int todayNum;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DramaAdvertData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DramaAdvertData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DramaAdvertData(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DramaAdvertData[] newArray(int i7) {
            return new DramaAdvertData[i7];
        }
    }

    public DramaAdvertData() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ DramaAdvertData copy$default(DramaAdvertData dramaAdvertData, int i7, int i9, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i7 = dramaAdvertData.today;
        }
        if ((i14 & 2) != 0) {
            i9 = dramaAdvertData.switch;
        }
        int i15 = i9;
        if ((i14 & 4) != 0) {
            i10 = dramaAdvertData.showType;
        }
        int i16 = i10;
        if ((i14 & 8) != 0) {
            i11 = dramaAdvertData.todayNum;
        }
        int i17 = i11;
        if ((i14 & 16) != 0) {
            i12 = dramaAdvertData.showNum;
        }
        int i18 = i12;
        if ((i14 & 32) != 0) {
            i13 = dramaAdvertData.showTime;
        }
        return dramaAdvertData.copy(i7, i15, i16, i17, i18, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSwitch() {
        return this.switch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShowType() {
        return this.showType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTodayNum() {
        return this.todayNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getShowNum() {
        return this.showNum;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getShowTime() {
        return this.showTime;
    }

    public final DramaAdvertData copy(int today, int i7, int showType, int todayNum, int showNum, int showTime) {
        return new DramaAdvertData(today, i7, showType, todayNum, showNum, showTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaAdvertData)) {
            return false;
        }
        DramaAdvertData dramaAdvertData = (DramaAdvertData) other;
        return this.today == dramaAdvertData.today && this.switch == dramaAdvertData.switch && this.showType == dramaAdvertData.showType && this.todayNum == dramaAdvertData.todayNum && this.showNum == dramaAdvertData.showNum && this.showTime == dramaAdvertData.showTime;
    }

    public final int getShowNum() {
        return this.showNum;
    }

    public final int getShowTime() {
        return this.showTime;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final int getSwitch() {
        return this.switch;
    }

    public final int getToday() {
        return this.today;
    }

    public final int getTodayNum() {
        return this.todayNum;
    }

    public int hashCode() {
        return Integer.hashCode(this.showTime) + e.a(this.showNum, e.a(this.todayNum, e.a(this.showType, e.a(this.switch, Integer.hashCode(this.today) * 31, 31), 31), 31), 31);
    }

    public final void setShowNum(int i7) {
        this.showNum = i7;
    }

    public final void setShowTime(int i7) {
        this.showTime = i7;
    }

    public final void setShowType(int i7) {
        this.showType = i7;
    }

    public final void setSwitch(int i7) {
        this.switch = i7;
    }

    public final void setToday(int i7) {
        this.today = i7;
    }

    public final void setTodayNum(int i7) {
        this.todayNum = i7;
    }

    public final PlayingAdModel toPlayingAdModel() {
        return new PlayingAdModel(this.showType == 0 ? PlayingAdModel.Type.NUM : PlayingAdModel.Type.TIME, this.todayNum, this.showNum, this.showTime, 0, false, 0L, 0L, 0L, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_TIMEOUT, null);
    }

    public String toString() {
        int i7 = this.today;
        int i9 = this.switch;
        int i10 = this.showType;
        int i11 = this.todayNum;
        int i12 = this.showNum;
        int i13 = this.showTime;
        StringBuilder sbS = AbstractC3879d.s("DramaAdvertData(today=", i7, ", switch=", i9, ", showType=");
        e.v(sbS, i10, ", todayNum=", i11, ", showNum=");
        sbS.append(i12);
        sbS.append(", showTime=");
        sbS.append(i13);
        sbS.append(")");
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.today);
        dest.writeInt(this.switch);
        dest.writeInt(this.showType);
        dest.writeInt(this.todayNum);
        dest.writeInt(this.showNum);
        dest.writeInt(this.showTime);
    }

    public DramaAdvertData(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.today = i7;
        this.switch = i9;
        this.showType = i10;
        this.todayNum = i11;
        this.showNum = i12;
        this.showTime = i13;
    }

    public /* synthetic */ DramaAdvertData(int i7, int i9, int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i7, (i14 & 2) != 0 ? 0 : i9, (i14 & 4) != 0 ? 0 : i10, (i14 & 8) != 0 ? 0 : i11, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? 0 : i13);
    }
}
