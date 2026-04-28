package v3;

import android.os.Parcel;
import android.os.Parcelable;
import d1.j;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new j(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Parcelable f38118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38120c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f38118a, i7);
        parcel.writeInt(this.f38119b);
        parcel.writeInt(this.f38120c);
    }
}
