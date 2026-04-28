package c1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.E;

/* JADX INFO: renamed from: c1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1024a implements E {
    public static final Parcelable.Creator<C1024a> CREATOR = new C0827b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11935d;

    public C1024a(String str, byte[] bArr, int i7, int i9) {
        this.f11932a = str;
        this.f11933b = bArr;
        this.f11934c = i7;
        this.f11935d = i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1024a.class != obj.getClass()) {
            return false;
        }
        C1024a c1024a = (C1024a) obj;
        return this.f11932a.equals(c1024a.f11932a) && Arrays.equals(this.f11933b, c1024a.f11933b) && this.f11934c == c1024a.f11934c && this.f11935d == c1024a.f11935d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f11933b) + AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f11932a)) * 31) + this.f11934c) * 31) + this.f11935d;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11932a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f11932a);
        parcel.writeByteArray(this.f11933b);
        parcel.writeInt(this.f11934c);
        parcel.writeInt(this.f11935d);
    }

    public C1024a(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f11932a = string;
        this.f11933b = parcel.createByteArray();
        this.f11934c = parcel.readInt();
        this.f11935d = parcel.readInt();
    }
}
