package com.example.shortsky.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcom/example/shortsky/model/PointRuleInfoModel;", "Landroid/os/Parcelable;", "", "ranking", "num", "magnification1", "magnification2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/PointRuleInfoModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRanking", "getNum", "getMagnification1", "getMagnification2", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PointRuleInfoModel implements Parcelable {
    public static final Parcelable.Creator<PointRuleInfoModel> CREATOR = new Creator();
    private final String magnification1;
    private final String magnification2;
    private final String num;
    private final String ranking;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PointRuleInfoModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PointRuleInfoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PointRuleInfoModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PointRuleInfoModel[] newArray(int i7) {
            return new PointRuleInfoModel[i7];
        }
    }

    public PointRuleInfoModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PointRuleInfoModel copy$default(PointRuleInfoModel pointRuleInfoModel, String str, String str2, String str3, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = pointRuleInfoModel.ranking;
        }
        if ((i7 & 2) != 0) {
            str2 = pointRuleInfoModel.num;
        }
        if ((i7 & 4) != 0) {
            str3 = pointRuleInfoModel.magnification1;
        }
        if ((i7 & 8) != 0) {
            str4 = pointRuleInfoModel.magnification2;
        }
        return pointRuleInfoModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRanking() {
        return this.ranking;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMagnification1() {
        return this.magnification1;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMagnification2() {
        return this.magnification2;
    }

    public final PointRuleInfoModel copy(String ranking, String num, String magnification1, String magnification2) {
        Intrinsics.checkNotNullParameter(ranking, "ranking");
        Intrinsics.checkNotNullParameter(num, "num");
        Intrinsics.checkNotNullParameter(magnification1, "magnification1");
        Intrinsics.checkNotNullParameter(magnification2, "magnification2");
        return new PointRuleInfoModel(ranking, num, magnification1, magnification2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointRuleInfoModel)) {
            return false;
        }
        PointRuleInfoModel pointRuleInfoModel = (PointRuleInfoModel) other;
        return Intrinsics.areEqual(this.ranking, pointRuleInfoModel.ranking) && Intrinsics.areEqual(this.num, pointRuleInfoModel.num) && Intrinsics.areEqual(this.magnification1, pointRuleInfoModel.magnification1) && Intrinsics.areEqual(this.magnification2, pointRuleInfoModel.magnification2);
    }

    public final String getMagnification1() {
        return this.magnification1;
    }

    public final String getMagnification2() {
        return this.magnification2;
    }

    public final String getNum() {
        return this.num;
    }

    public final String getRanking() {
        return this.ranking;
    }

    public int hashCode() {
        return this.magnification2.hashCode() + AbstractC3879d.f(AbstractC3879d.f(this.ranking.hashCode() * 31, 31, this.num), 31, this.magnification1);
    }

    public String toString() {
        String str = this.ranking;
        String str2 = this.num;
        return e.j(Z1.a.q("PointRuleInfoModel(ranking=", str, ", num=", str2, ", magnification1="), this.magnification1, ", magnification2=", this.magnification2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ranking);
        dest.writeString(this.num);
        dest.writeString(this.magnification1);
        dest.writeString(this.magnification2);
    }

    public PointRuleInfoModel(String ranking, String num, String magnification1, String magnification2) {
        Intrinsics.checkNotNullParameter(ranking, "ranking");
        Intrinsics.checkNotNullParameter(num, "num");
        Intrinsics.checkNotNullParameter(magnification1, "magnification1");
        Intrinsics.checkNotNullParameter(magnification2, "magnification2");
        this.ranking = ranking;
        this.num = num;
        this.magnification1 = magnification1;
        this.magnification2 = magnification2;
    }

    public /* synthetic */ PointRuleInfoModel(String str, String str2, String str3, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? "" : str4);
    }
}
