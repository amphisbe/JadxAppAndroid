package y0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: renamed from: y0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4650l implements Comparator, Parcelable {
    public static final Parcelable.Creator<C4650l> CREATOR = new d1.j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4649k[] f39129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39131c;

    public C4650l(String str, boolean z3, C4649k... c4649kArr) {
        this.f39131c = str;
        c4649kArr = z3 ? (C4649k[]) c4649kArr.clone() : c4649kArr;
        this.f39129a = c4649kArr;
        int length = c4649kArr.length;
        Arrays.sort(c4649kArr, this);
    }

    public final C4650l a(String str) {
        return A0.A.a(this.f39131c, str) ? this : new C4650l(str, false, this.f39129a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C4649k c4649k = (C4649k) obj;
        C4649k c4649k2 = (C4649k) obj2;
        UUID uuid = AbstractC4645g.f39107a;
        return uuid.equals(c4649k.f39125b) ? uuid.equals(c4649k2.f39125b) ? 0 : 1 : c4649k.f39125b.compareTo(c4649k2.f39125b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4650l.class != obj.getClass()) {
            return false;
        }
        C4650l c4650l = (C4650l) obj;
        return A0.A.a(this.f39131c, c4650l.f39131c) && Arrays.equals(this.f39129a, c4650l.f39129a);
    }

    public final int hashCode() {
        if (this.f39130b == 0) {
            String str = this.f39131c;
            this.f39130b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f39129a);
        }
        return this.f39130b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f39131c);
        parcel.writeTypedArray(this.f39129a, 0);
    }

    public C4650l(Parcel parcel) {
        this.f39131c = parcel.readString();
        C4649k[] c4649kArr = (C4649k[]) parcel.createTypedArray(C4649k.CREATOR);
        int i7 = A0.A.f7a;
        this.f39129a = c4649kArr;
        int length = c4649kArr.length;
    }
}
