package androidx.versionedparcelable;

import A5.f;
import M1.b;
import M1.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new f(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10323a;

    public ParcelImpl(Parcel parcel) {
        this.f10323a = new b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        new b(parcel).k(this.f10323a);
    }
}
