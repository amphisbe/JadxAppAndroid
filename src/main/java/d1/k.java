package d1;

import A0.u;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b {
    public static final Parcelable.Creator<k> CREATOR = new j(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30989b;

    public k(long j, long j9) {
        this.f30988a = j;
        this.f30989b = j9;
    }

    public static long a(long j, u uVar) {
        long jO = uVar.o();
        if ((128 & jO) != 0) {
            return 8589934591L & ((((jO & 1) << 32) | uVar.p()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f30988a);
        parcel.writeLong(this.f30989b);
    }
}
