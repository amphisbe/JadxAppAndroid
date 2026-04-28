package com.example.shortsky.model;

import E4.C0404b;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010)J:\u0010*\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010)J\u0010\u0010-\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b-\u0010#J\u001a\u00100\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010'\"\u0004\b6\u00107R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00108\u001a\u0004\b9\u0010)\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/example/shortsky/model/VideoRewardRecordModel;", "Landroid/os/Parcelable;", "", "", "", "map", "", "totalReward", "saveDate", "<init>", "(Ljava/util/Map;FLjava/lang/String;)V", "dramaId", "", TextureRenderKeys.KEY_IS_INDEX, "getKey", "(JI)Ljava/lang/String;", "rewardAmount", "runMilliseconds", "LJ9/A;", "claimReward", "(JIFJ)V", "totalTime", "", "isRewardClaimed", "(JIJ)Z", "getIndexTime", "(JI)J", "checkTime", "()Z", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/Map;", "component2", "()F", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/Map;FLjava/lang/String;)Lcom/example/shortsky/model/VideoRewardRecordModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getMap", "F", "getTotalReward", "setTotalReward", "(F)V", "Ljava/lang/String;", "getSaveDate", "setSaveDate", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoRewardRecordModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoRewardRecordModel.kt\ncom/example/shortsky/model/VideoRewardRecordModel\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,53:1\n381#2,7:54\n*S KotlinDebug\n*F\n+ 1 VideoRewardRecordModel.kt\ncom/example/shortsky/model/VideoRewardRecordModel\n*L\n18#1:54,7\n*E\n"})
public final /* data */ class VideoRewardRecordModel implements Parcelable {
    public static final Parcelable.Creator<VideoRewardRecordModel> CREATOR = new Creator();
    private final Map<String, Long> map;
    private String saveDate;
    private float totalReward;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VideoRewardRecordModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoRewardRecordModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i7 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i7);
            for (int i9 = 0; i9 != i7; i9++) {
                linkedHashMap.put(parcel.readString(), Long.valueOf(parcel.readLong()));
            }
            return new VideoRewardRecordModel(linkedHashMap, parcel.readFloat(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoRewardRecordModel[] newArray(int i7) {
            return new VideoRewardRecordModel[i7];
        }
    }

    public VideoRewardRecordModel() {
        this(null, 0.0f, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoRewardRecordModel copy$default(VideoRewardRecordModel videoRewardRecordModel, Map map, float f5, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            map = videoRewardRecordModel.map;
        }
        if ((i7 & 2) != 0) {
            f5 = videoRewardRecordModel.totalReward;
        }
        if ((i7 & 4) != 0) {
            str = videoRewardRecordModel.saveDate;
        }
        return videoRewardRecordModel.copy(map, f5, str);
    }

    private final String getKey(long dramaId, int index) {
        return dramaId + "-" + index;
    }

    public final boolean checkTime() {
        if (this.saveDate.length() == 0) {
            this.saveDate = C0404b.e(null, 3);
        }
        boolean zAreEqual = Intrinsics.areEqual(this.saveDate, C0404b.e(null, 3));
        boolean z3 = !zAreEqual;
        if (!zAreEqual) {
            this.saveDate = C0404b.e(null, 3);
            this.map.clear();
            this.totalReward = 0.0f;
        }
        return z3;
    }

    public final void claimReward(long dramaId, int index, float rewardAmount, long runMilliseconds) {
        Map<String, Long> map = this.map;
        String key = getKey(dramaId, index);
        Map<String, Long> map2 = this.map;
        String key2 = getKey(dramaId, index);
        Long l9 = map2.get(key2);
        if (l9 == null) {
            l9 = 0L;
            map2.put(key2, l9);
        }
        map.put(key, Long.valueOf(l9.longValue() + runMilliseconds));
        this.totalReward = rewardAmount;
    }

    public final Map<String, Long> component1() {
        return this.map;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTotalReward() {
        return this.totalReward;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSaveDate() {
        return this.saveDate;
    }

    public final VideoRewardRecordModel copy(Map<String, Long> map, float totalReward, String saveDate) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(saveDate, "saveDate");
        return new VideoRewardRecordModel(map, totalReward, saveDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoRewardRecordModel)) {
            return false;
        }
        VideoRewardRecordModel videoRewardRecordModel = (VideoRewardRecordModel) other;
        return Intrinsics.areEqual(this.map, videoRewardRecordModel.map) && Float.compare(this.totalReward, videoRewardRecordModel.totalReward) == 0 && Intrinsics.areEqual(this.saveDate, videoRewardRecordModel.saveDate);
    }

    public final long getIndexTime(long dramaId, int index) {
        return this.map.getOrDefault(getKey(dramaId, index), 0L).longValue();
    }

    public final Map<String, Long> getMap() {
        return this.map;
    }

    public final String getSaveDate() {
        return this.saveDate;
    }

    public final float getTotalReward() {
        return this.totalReward;
    }

    public int hashCode() {
        return this.saveDate.hashCode() + ((Float.hashCode(this.totalReward) + (this.map.hashCode() * 31)) * 31);
    }

    public final boolean isRewardClaimed(long dramaId, int index, long totalTime) {
        return getIndexTime(dramaId, index) >= totalTime;
    }

    public final void setSaveDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveDate = str;
    }

    public final void setTotalReward(float f5) {
        this.totalReward = f5;
    }

    public String toString() {
        Map<String, Long> map = this.map;
        float f5 = this.totalReward;
        String str = this.saveDate;
        StringBuilder sb2 = new StringBuilder("VideoRewardRecordModel(map=");
        sb2.append(map);
        sb2.append(", totalReward=");
        sb2.append(f5);
        sb2.append(", saveDate=");
        return e.i(sb2, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Map<String, Long> map = this.map;
        dest.writeInt(map.size());
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeLong(entry.getValue().longValue());
        }
        dest.writeFloat(this.totalReward);
        dest.writeString(this.saveDate);
    }

    public VideoRewardRecordModel(Map<String, Long> map, float f5, String saveDate) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(saveDate, "saveDate");
        this.map = map;
        this.totalReward = f5;
        this.saveDate = saveDate;
    }

    public /* synthetic */ VideoRewardRecordModel(Map map, float f5, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new LinkedHashMap() : map, (i7 & 2) != 0 ? 0.0f : f5, (i7 & 4) != 0 ? "" : str);
    }
}
