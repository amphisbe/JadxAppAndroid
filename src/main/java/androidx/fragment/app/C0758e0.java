package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.fragment.app.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0758e0 implements Parcelable {
    public static final Parcelable.Creator<C0758e0> CREATOR = new A5.f(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10017b;

    public C0758e0(String str, int i7) {
        this.f10016a = str;
        this.f10017b = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10016a);
        parcel.writeInt(this.f10017b);
    }
}
