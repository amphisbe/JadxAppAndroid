package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010!R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, d2 = {"Lcom/example/shortsky/data/VideoIndexData;", "Landroid/os/Parcelable;", "", TextureRenderKeys.KEY_IS_INDEX, "", "indexList", "<init>", "(ILjava/util/Set;)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "()Ljava/util/Set;", "copy", "(ILjava/util/Set;)Lcom/example/shortsky/data/VideoIndexData;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", "setIndex", "(I)V", "Ljava/util/Set;", "getIndexList", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoIndexData implements Parcelable {
    public static final Parcelable.Creator<VideoIndexData> CREATOR = new Creator();
    private int index;
    private final Set<Integer> indexList;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VideoIndexData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoIndexData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i7 = parcel.readInt();
            int i9 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                linkedHashSet.add(Integer.valueOf(parcel.readInt()));
            }
            return new VideoIndexData(i7, linkedHashSet);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoIndexData[] newArray(int i7) {
            return new VideoIndexData[i7];
        }
    }

    public VideoIndexData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoIndexData copy$default(VideoIndexData videoIndexData, int i7, Set set, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = videoIndexData.index;
        }
        if ((i9 & 2) != 0) {
            set = videoIndexData.indexList;
        }
        return videoIndexData.copy(i7, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final Set<Integer> component2() {
        return this.indexList;
    }

    public final VideoIndexData copy(int index, Set<Integer> indexList) {
        Intrinsics.checkNotNullParameter(indexList, "indexList");
        return new VideoIndexData(index, indexList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoIndexData)) {
            return false;
        }
        VideoIndexData videoIndexData = (VideoIndexData) other;
        return this.index == videoIndexData.index && Intrinsics.areEqual(this.indexList, videoIndexData.indexList);
    }

    public final int getIndex() {
        return this.index;
    }

    public final Set<Integer> getIndexList() {
        return this.indexList;
    }

    public int hashCode() {
        return this.indexList.hashCode() + (Integer.hashCode(this.index) * 31);
    }

    public final void setIndex(int i7) {
        this.index = i7;
    }

    public String toString() {
        return "VideoIndexData(index=" + this.index + ", indexList=" + this.indexList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.index);
        Set<Integer> set = this.indexList;
        dest.writeInt(set.size());
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
    }

    public VideoIndexData(int i7, Set<Integer> indexList) {
        Intrinsics.checkNotNullParameter(indexList, "indexList");
        this.index = i7;
        this.indexList = indexList;
    }

    public /* synthetic */ VideoIndexData(int i7, Set set, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 1 : i7, (i9 & 2) != 0 ? new LinkedHashSet() : set);
    }
}
