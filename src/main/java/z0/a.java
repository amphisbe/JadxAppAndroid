package Z0;

import A0.A;
import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.B;
import y0.E;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {
    public static final Parcelable.Creator<a> CREATOR = new f(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f8733h;

    public a(int i7, String str, String str2, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f8726a = i7;
        this.f8727b = str;
        this.f8728c = str2;
        this.f8729d = i9;
        this.f8730e = i10;
        this.f8731f = i11;
        this.f8732g = i12;
        this.f8733h = bArr;
    }

    @Override // y0.E
    public final void K(B b8) {
        b8.a(this.f8726a, this.f8733h);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8726a == aVar.f8726a && this.f8727b.equals(aVar.f8727b) && this.f8728c.equals(aVar.f8728c) && this.f8729d == aVar.f8729d && this.f8730e == aVar.f8730e && this.f8731f == aVar.f8731f && this.f8732g == aVar.f8732g && Arrays.equals(this.f8733h, aVar.f8733h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8733h) + ((((((((AbstractC3879d.f(AbstractC3879d.f((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f8726a) * 31, 31, this.f8727b), 31, this.f8728c) + this.f8729d) * 31) + this.f8730e) * 31) + this.f8731f) * 31) + this.f8732g) * 31);
    }

    public final String toString() {
        String str = this.f8727b;
        int iG = AbstractC3879d.g(32, str);
        String str2 = this.f8728c;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(iG, str2));
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f8726a);
        parcel.writeString(this.f8727b);
        parcel.writeString(this.f8728c);
        parcel.writeInt(this.f8729d);
        parcel.writeInt(this.f8730e);
        parcel.writeInt(this.f8731f);
        parcel.writeInt(this.f8732g);
        parcel.writeByteArray(this.f8733h);
    }

    public a(Parcel parcel) {
        this.f8726a = parcel.readInt();
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f8727b = string;
        this.f8728c = parcel.readString();
        this.f8729d = parcel.readInt();
        this.f8730e = parcel.readInt();
        this.f8731f = parcel.readInt();
        this.f8732g = parcel.readInt();
        this.f8733h = parcel.createByteArray();
    }
}
