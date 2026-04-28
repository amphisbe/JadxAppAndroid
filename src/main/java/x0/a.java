package X0;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import m.AbstractC3879d;
import y0.E;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {
    public static final Parcelable.Creator<a> CREATOR = new f(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8278b;

    public a(int i7, String str) {
        this.f8277a = i7;
        this.f8278b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = this.f8278b;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(33, str));
        sb2.append("Ait(controlCode=");
        sb2.append(this.f8277a);
        sb2.append(",url=");
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f8278b);
        parcel.writeInt(this.f8277a);
    }
}
