package com.example.shortsky.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.impl.N;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lcom/example/shortsky/model/DayWatchModel;", "Landroid/os/Parcelable;", "", "time", "", "watchCount", "watchAdCount", "<init>", "(Ljava/lang/String;II)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;II)Lcom/example/shortsky/model/DayWatchModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTime", "I", "getWatchCount", "setWatchCount", "(I)V", "getWatchAdCount", "setWatchAdCount", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DayWatchModel implements Parcelable {
    public static final Parcelable.Creator<DayWatchModel> CREATOR = new Creator();
    private final String time;
    private int watchAdCount;
    private int watchCount;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DayWatchModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DayWatchModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DayWatchModel(parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DayWatchModel[] newArray(int i7) {
            return new DayWatchModel[i7];
        }
    }

    public DayWatchModel() {
        this(null, 0, 0, 7, null);
    }

    public static /* synthetic */ DayWatchModel copy$default(DayWatchModel dayWatchModel, String str, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dayWatchModel.time;
        }
        if ((i10 & 2) != 0) {
            i7 = dayWatchModel.watchCount;
        }
        if ((i10 & 4) != 0) {
            i9 = dayWatchModel.watchAdCount;
        }
        return dayWatchModel.copy(str, i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWatchCount() {
        return this.watchCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWatchAdCount() {
        return this.watchAdCount;
    }

    public final DayWatchModel copy(String time, int watchCount, int watchAdCount) {
        Intrinsics.checkNotNullParameter(time, "time");
        return new DayWatchModel(time, watchCount, watchAdCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayWatchModel)) {
            return false;
        }
        DayWatchModel dayWatchModel = (DayWatchModel) other;
        return Intrinsics.areEqual(this.time, dayWatchModel.time) && this.watchCount == dayWatchModel.watchCount && this.watchAdCount == dayWatchModel.watchAdCount;
    }

    public final String getTime() {
        return this.time;
    }

    public final int getWatchAdCount() {
        return this.watchAdCount;
    }

    public final int getWatchCount() {
        return this.watchCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.watchAdCount) + e.a(this.watchCount, this.time.hashCode() * 31, 31);
    }

    public final void setWatchAdCount(int i7) {
        this.watchAdCount = i7;
    }

    public final void setWatchCount(int i7) {
        this.watchCount = i7;
    }

    public String toString() {
        String str = this.time;
        int i7 = this.watchCount;
        return AbstractC3879d.p(N.o(i7, "DayWatchModel(time=", str, ", watchCount=", ", watchAdCount="), this.watchAdCount, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.time);
        dest.writeInt(this.watchCount);
        dest.writeInt(this.watchAdCount);
    }

    public DayWatchModel(String time, int i7, int i9) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.time = time;
        this.watchCount = i7;
        this.watchAdCount = i9;
    }

    public /* synthetic */ DayWatchModel(String str, int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i7, (i10 & 4) != 0 ? 0 : i9);
    }
}
