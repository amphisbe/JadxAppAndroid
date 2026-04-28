package android.support.v4.media;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new f(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9180b;

    public RatingCompat(int i7, float f5) {
        this.f9179a = i7;
        this.f9180b = f5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f9179a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f9179a);
        sb2.append(" rating=");
        float f5 = this.f9180b;
        sb2.append(f5 < 0.0f ? "unrated" : String.valueOf(f5));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f9179a);
        parcel.writeFloat(this.f9180b);
    }
}
