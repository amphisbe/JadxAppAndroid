package y0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.UUID;
import m.AbstractC3879d;

/* JADX INFO: renamed from: y0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4649k implements Parcelable {
    public static final Parcelable.Creator<C4649k> CREATOR = new d1.j(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f39125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f39128e;

    public C4649k(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f39125b = uuid;
        this.f39126c = str;
        str2.getClass();
        this.f39127d = str2;
        this.f39128e = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4649k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C4649k c4649k = (C4649k) obj;
        return A0.A.a(this.f39126c, c4649k.f39126c) && A0.A.a(this.f39127d, c4649k.f39127d) && A0.A.a(this.f39125b, c4649k.f39125b) && Arrays.equals(this.f39128e, c4649k.f39128e);
    }

    public final int hashCode() {
        if (this.f39124a == 0) {
            int iHashCode = this.f39125b.hashCode() * 31;
            String str = this.f39126c;
            this.f39124a = Arrays.hashCode(this.f39128e) + AbstractC3879d.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f39127d);
        }
        return this.f39124a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        UUID uuid = this.f39125b;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f39126c);
        parcel.writeString(this.f39127d);
        parcel.writeByteArray(this.f39128e);
    }

    public C4649k(Parcel parcel) {
        this.f39125b = new UUID(parcel.readLong(), parcel.readLong());
        this.f39126c = parcel.readString();
        String string = parcel.readString();
        int i7 = A0.A.f7a;
        this.f39127d = string;
        this.f39128e = parcel.createByteArray();
    }
}
