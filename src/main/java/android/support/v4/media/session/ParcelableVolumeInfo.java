package android.support.v4.media.session;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new f(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9189e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f9185a);
        parcel.writeInt(this.f9187c);
        parcel.writeInt(this.f9188d);
        parcel.writeInt(this.f9189e);
        parcel.writeInt(this.f9186b);
    }
}
