package c1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: c1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1026c implements Parcelable {
    public static final Parcelable.Creator<C1026c> CREATOR = new C0827b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11943c;

    public C1026c(long j, long j9, int i7) {
        A0.b.e(j < j9);
        this.f11941a = j;
        this.f11942b = j9;
        this.f11943c = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1026c.class != obj.getClass()) {
            return false;
        }
        C1026c c1026c = (C1026c) obj;
        return this.f11941a == c1026c.f11941a && this.f11942b == c1026c.f11942b && this.f11943c == c1026c.f11943c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f11941a), Long.valueOf(this.f11942b), Integer.valueOf(this.f11943c)});
    }

    public final String toString() {
        int i7 = A.f7a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f11941a + ", endTimeMs=" + this.f11942b + ", speedDivisor=" + this.f11943c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f11941a);
        parcel.writeLong(this.f11942b);
        parcel.writeInt(this.f11943c);
    }
}
