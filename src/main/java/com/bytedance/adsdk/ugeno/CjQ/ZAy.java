package com.bytedance.adsdk.ugeno.CjQ;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements Parcelable {
    private final Parcelable ed;
    public static final ZAy ZAy = new ZAy() { // from class: com.bytedance.adsdk.ugeno.CjQ.ZAy.1
    };
    public static final Parcelable.Creator<ZAy> CREATOR = new Parcelable.ClassLoaderCreator<ZAy>() { // from class: com.bytedance.adsdk.ugeno.CjQ.ZAy.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public ZAy createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public ZAy createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return ZAy.ZAy;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public ZAy[] newArray(int i7) {
            return new ZAy[i7];
        }
    };

    public final Parcelable ZAy() {
        return this.ed;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.ed, i7);
    }

    private ZAy() {
        this.ed = null;
    }

    public ZAy(Parcelable parcelable) {
        if (parcelable != null) {
            this.ed = parcelable == ZAy ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public ZAy(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.ed = parcelable == null ? ZAy : parcelable;
    }
}
