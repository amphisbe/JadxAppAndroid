package a1;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y0.B;
import y0.E;

/* JADX INFO: renamed from: a1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0695c implements E {
    public static final Parcelable.Creator<C0695c> CREATOR = new f(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9065c;

    public C0695c(byte[] bArr, String str, String str2) {
        this.f9063a = bArr;
        this.f9064b = str;
        this.f9065c = str2;
    }

    @Override // y0.E
    public final void K(B b8) {
        String str = this.f9064b;
        if (str != null) {
            b8.f38913a = str;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0695c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f9063a, ((C0695c) obj).f9063a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9063a);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f9064b + "\", url=\"" + this.f9065c + "\", rawMetadata.length=\"" + this.f9063a.length + "\"";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByteArray(this.f9063a);
        parcel.writeString(this.f9064b);
        parcel.writeString(this.f9065c);
    }

    public C0695c(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.f9063a = bArrCreateByteArray;
        this.f9064b = parcel.readString();
        this.f9065c = parcel.readString();
    }
}
