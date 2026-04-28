package v3;

import android.os.Parcel;
import android.os.Parcelable;
import d1.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new j(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Parcelable f38106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38108c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f38106a, i7);
        parcel.writeInt(this.f38107b);
        parcel.writeInt(this.f38108c);
    }
}
