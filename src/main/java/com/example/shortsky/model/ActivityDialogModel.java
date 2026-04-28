package com.example.shortsky.model;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJP\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u0016R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u001a¨\u0006,"}, d2 = {"Lcom/example/shortsky/model/ActivityDialogModel;", "Landroid/os/Parcelable;", "", "id", "", "img", "limitType", "redirectType", "", "redirectParam", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/util/Map;)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/util/Map;", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/util/Map;)Lcom/example/shortsky/model/ActivityDialogModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getImg", "getLimitType", "getRedirectType", "Ljava/util/Map;", "getRedirectParam", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivityDialogModel implements Parcelable {
    public static final Parcelable.Creator<ActivityDialogModel> CREATOR = new Creator();

    @InterfaceC0981b("id")
    private final int id;

    @InterfaceC0981b("img")
    private final String img;

    @InterfaceC0981b("limit_type")
    private final int limitType;

    @InterfaceC0981b("redirect_param")
    private final Map<String, String> redirectParam;

    @InterfaceC0981b("redirect_type")
    private final String redirectType;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ActivityDialogModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivityDialogModel createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i7 = parcel.readInt();
            String string = parcel.readString();
            int i9 = parcel.readInt();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new ActivityDialogModel(i7, string, i9, string2, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivityDialogModel[] newArray(int i7) {
            return new ActivityDialogModel[i7];
        }
    }

    public ActivityDialogModel() {
        this(0, null, 0, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityDialogModel copy$default(ActivityDialogModel activityDialogModel, int i7, String str, int i9, String str2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = activityDialogModel.id;
        }
        if ((i10 & 2) != 0) {
            str = activityDialogModel.img;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            i9 = activityDialogModel.limitType;
        }
        int i11 = i9;
        if ((i10 & 8) != 0) {
            str2 = activityDialogModel.redirectType;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            map = activityDialogModel.redirectParam;
        }
        return activityDialogModel.copy(i7, str3, i11, str4, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLimitType() {
        return this.limitType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedirectType() {
        return this.redirectType;
    }

    public final Map<String, String> component5() {
        return this.redirectParam;
    }

    public final ActivityDialogModel copy(int id, String img, int limitType, String redirectType, Map<String, String> redirectParam) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        return new ActivityDialogModel(id, img, limitType, redirectType, redirectParam);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityDialogModel)) {
            return false;
        }
        ActivityDialogModel activityDialogModel = (ActivityDialogModel) other;
        return this.id == activityDialogModel.id && Intrinsics.areEqual(this.img, activityDialogModel.img) && this.limitType == activityDialogModel.limitType && Intrinsics.areEqual(this.redirectType, activityDialogModel.redirectType) && Intrinsics.areEqual(this.redirectParam, activityDialogModel.redirectParam);
    }

    public final int getId() {
        return this.id;
    }

    public final String getImg() {
        return this.img;
    }

    public final int getLimitType() {
        return this.limitType;
    }

    public final Map<String, String> getRedirectParam() {
        return this.redirectParam;
    }

    public final String getRedirectType() {
        return this.redirectType;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(e.a(this.limitType, AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.img), 31), 31, this.redirectType);
        Map<String, String> map = this.redirectParam;
        return iF + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        int i7 = this.id;
        String str = this.img;
        int i9 = this.limitType;
        String str2 = this.redirectType;
        Map<String, String> map = this.redirectParam;
        StringBuilder sbP = Z1.a.p(i7, "ActivityDialogModel(id=", ", img=", str, ", limitType=");
        AbstractC4653o.c(i9, ", redirectType=", str2, ", redirectParam=", sbP);
        sbP.append(map);
        sbP.append(")");
        return sbP.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.img);
        dest.writeInt(this.limitType);
        dest.writeString(this.redirectType);
        Map<String, String> map = this.redirectParam;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public ActivityDialogModel(int i7, String img, int i9, String redirectType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        this.id = i7;
        this.img = img;
        this.limitType = i9;
        this.redirectType = redirectType;
        this.redirectParam = map;
    }

    public /* synthetic */ ActivityDialogModel(int i7, String str, int i9, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? "" : str, (i10 & 4) == 0 ? i9 : 0, (i10 & 8) == 0 ? str2 : "", (i10 & 16) != 0 ? null : map);
    }
}
