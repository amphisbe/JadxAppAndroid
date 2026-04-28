package com.example.shortsky.ad.model;

import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u000fJ`\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u000fR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u00103R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u00103R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010*\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010.R(\u00108\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010>\u001a\u0004\b8\u0010:\"\u0004\b;\u0010<R(\u0010?\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b?\u00109\u0012\u0004\bA\u0010>\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R(\u0010B\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bB\u00109\u0012\u0004\bD\u0010>\u001a\u0004\bB\u0010:\"\u0004\bC\u0010<R(\u0010E\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bE\u00109\u0012\u0004\bG\u0010>\u001a\u0004\bE\u0010:\"\u0004\bF\u0010<¨\u0006H"}, d2 = {"Lcom/example/shortsky/ad/model/AdInfoModel;", "Landroid/os/Parcelable;", "", "gg_id", "", "position", "plat", Module.ResponseKey.Code, "type", "typeInt", "layoutId", "destroyKey", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lcom/example/shortsky/ad/model/AdInfoModel;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getGg_id", "Ljava/lang/String;", "getPosition", "getPlat", "setPlat", "(Ljava/lang/String;)V", "getCode", "getType", "getTypeInt", "setTypeInt", "(I)V", "getLayoutId", "setLayoutId", "getDestroyKey", "setDestroyKey", "isClick", "Z", "()Z", "setClick", "(Z)V", "isClick$annotations", "()V", "isLaqu", "setLaqu", "isLaqu$annotations", "isZhanshi", "setZhanshi", "isZhanshi$annotations", "isWancheng", "setWancheng", "isWancheng$annotations", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdInfoModel implements Parcelable {
    public static final Parcelable.Creator<AdInfoModel> CREATOR = new Creator();
    private final String code;
    private String destroyKey;
    private final int gg_id;
    private boolean isClick;
    private boolean isLaqu;
    private boolean isWancheng;
    private boolean isZhanshi;
    private int layoutId;
    private String plat;
    private final String position;
    private final String type;
    private int typeInt;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AdInfoModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdInfoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AdInfoModel(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdInfoModel[] newArray(int i7) {
            return new AdInfoModel[i7];
        }
    }

    public AdInfoModel(int i7, String position, String plat, String code, String type, int i9, int i10, String destroyKey) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(plat, "plat");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(destroyKey, "destroyKey");
        this.gg_id = i7;
        this.position = position;
        this.plat = plat;
        this.code = code;
        this.type = type;
        this.typeInt = i9;
        this.layoutId = i10;
        this.destroyKey = destroyKey;
    }

    public static /* synthetic */ void isClick$annotations() {
    }

    public static /* synthetic */ void isLaqu$annotations() {
    }

    public static /* synthetic */ void isWancheng$annotations() {
    }

    public static /* synthetic */ void isZhanshi$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGg_id() {
        return this.gg_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlat() {
        return this.plat;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTypeInt() {
        return this.typeInt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLayoutId() {
        return this.layoutId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDestroyKey() {
        return this.destroyKey;
    }

    public final AdInfoModel copy(int gg_id, String position, String plat, String code, String type, int typeInt, int layoutId, String destroyKey) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(plat, "plat");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(destroyKey, "destroyKey");
        return new AdInfoModel(gg_id, position, plat, code, type, typeInt, layoutId, destroyKey);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdInfoModel)) {
            return false;
        }
        AdInfoModel adInfoModel = (AdInfoModel) other;
        return this.gg_id == adInfoModel.gg_id && Intrinsics.areEqual(this.position, adInfoModel.position) && Intrinsics.areEqual(this.plat, adInfoModel.plat) && Intrinsics.areEqual(this.code, adInfoModel.code) && Intrinsics.areEqual(this.type, adInfoModel.type) && this.typeInt == adInfoModel.typeInt && this.layoutId == adInfoModel.layoutId && Intrinsics.areEqual(this.destroyKey, adInfoModel.destroyKey);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDestroyKey() {
        return this.destroyKey;
    }

    public final int getGg_id() {
        return this.gg_id;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final String getPlat() {
        return this.plat;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getType() {
        return this.type;
    }

    public final int getTypeInt() {
        return this.typeInt;
    }

    public int hashCode() {
        return this.destroyKey.hashCode() + e.a(this.layoutId, e.a(this.typeInt, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.gg_id) * 31, 31, this.position), 31, this.plat), 31, this.code), 31, this.type), 31), 31);
    }

    /* JADX INFO: renamed from: isClick, reason: from getter */
    public final boolean getIsClick() {
        return this.isClick;
    }

    /* JADX INFO: renamed from: isLaqu, reason: from getter */
    public final boolean getIsLaqu() {
        return this.isLaqu;
    }

    /* JADX INFO: renamed from: isWancheng, reason: from getter */
    public final boolean getIsWancheng() {
        return this.isWancheng;
    }

    /* JADX INFO: renamed from: isZhanshi, reason: from getter */
    public final boolean getIsZhanshi() {
        return this.isZhanshi;
    }

    public final void setClick(boolean z3) {
        this.isClick = z3;
    }

    public final void setDestroyKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.destroyKey = str;
    }

    public final void setLaqu(boolean z3) {
        this.isLaqu = z3;
    }

    public final void setLayoutId(int i7) {
        this.layoutId = i7;
    }

    public final void setPlat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.plat = str;
    }

    public final void setTypeInt(int i7) {
        this.typeInt = i7;
    }

    public final void setWancheng(boolean z3) {
        this.isWancheng = z3;
    }

    public final void setZhanshi(boolean z3) {
        this.isZhanshi = z3;
    }

    public String toString() {
        int i7 = this.gg_id;
        String str = this.position;
        String str2 = this.plat;
        String str3 = this.code;
        String str4 = this.type;
        StringBuilder sbP = a.p(i7, "GGID:", ",位置:", str, ",平台:");
        AbstractC3879d.w(sbP, str2, ",单元:", str3, ",类型:");
        sbP.append(str4);
        return sbP.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.gg_id);
        dest.writeString(this.position);
        dest.writeString(this.plat);
        dest.writeString(this.code);
        dest.writeString(this.type);
        dest.writeInt(this.typeInt);
        dest.writeInt(this.layoutId);
        dest.writeString(this.destroyKey);
    }

    public /* synthetic */ AdInfoModel(int i7, String str, String str2, String str3, String str4, int i9, int i10, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, str, str2, str3, str4, (i11 & 32) != 0 ? 0 : i9, (i11 & 64) != 0 ? 0 : i10, (i11 & 128) != 0 ? "" : str5);
    }
}
