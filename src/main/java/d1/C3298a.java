package d1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;

/* JADX INFO: renamed from: d1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3298a extends b {
    public static final Parcelable.Creator<C3298a> CREATOR = new C0827b(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30957c;

    public C3298a(long j, byte[] bArr, long j9) {
        this.f30955a = j9;
        this.f30956b = j;
        this.f30957c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f30955a);
        parcel.writeLong(this.f30956b);
        parcel.writeByteArray(this.f30957c);
    }

    public C3298a(Parcel parcel) {
        this.f30955a = parcel.readLong();
        this.f30956b = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i7 = A.f7a;
        this.f30957c = bArrCreateByteArray;
    }
}
