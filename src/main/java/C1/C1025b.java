package c1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import y0.E;

/* JADX INFO: renamed from: c1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1025b implements E {
    public static final Parcelable.Creator<C1025b> CREATOR = new C0827b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11940e;

    public C1025b(long j, long j9, long j10, long j11, long j12) {
        this.f11936a = j;
        this.f11937b = j9;
        this.f11938c = j10;
        this.f11939d = j11;
        this.f11940e = j12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1025b.class != obj.getClass()) {
            return false;
        }
        C1025b c1025b = (C1025b) obj;
        return this.f11936a == c1025b.f11936a && this.f11937b == c1025b.f11937b && this.f11938c == c1025b.f11938c && this.f11939d == c1025b.f11939d && this.f11940e == c1025b.f11940e;
    }

    public final int hashCode() {
        long j = this.f11936a;
        int i7 = (((int) (j ^ (j >>> 32))) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
        long j9 = this.f11937b;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) + i7) * 31;
        long j10 = this.f11938c;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) + i9) * 31;
        long j11 = this.f11939d;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) + i10) * 31;
        long j12 = this.f11940e;
        return ((int) (j12 ^ (j12 >>> 32))) + i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(218);
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(this.f11936a);
        sb2.append(", photoSize=");
        sb2.append(this.f11937b);
        sb2.append(", photoPresentationTimestampUs=");
        sb2.append(this.f11938c);
        sb2.append(", videoStartPosition=");
        sb2.append(this.f11939d);
        sb2.append(", videoSize=");
        sb2.append(this.f11940e);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f11936a);
        parcel.writeLong(this.f11937b);
        parcel.writeLong(this.f11938c);
        parcel.writeLong(this.f11939d);
        parcel.writeLong(this.f11940e);
    }

    public C1025b(Parcel parcel) {
        this.f11936a = parcel.readLong();
        this.f11937b = parcel.readLong();
        this.f11938c = parcel.readLong();
        this.f11939d = parcel.readLong();
        this.f11940e = parcel.readLong();
    }
}
