package Z0;

import A0.A;
import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import m.AbstractC3879d;
import y0.B;
import y0.E;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E {
    public static final Parcelable.Creator<b> CREATOR = new f(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8735b;

    public b(String str, String str2) {
        this.f8734a = str;
        this.f8735b = str2;
    }

    @Override // y0.E
    public final void K(B b8) {
        String str;
        String str2 = this.f8734a;
        str2.getClass();
        str = this.f8735b;
        switch (str2) {
            case "ALBUM":
                b8.f38915c = str;
                break;
            case "TITLE":
                b8.f38913a = str;
                break;
            case "DESCRIPTION":
                b8.f38919g = str;
                break;
            case "ALBUMARTIST":
                b8.f38916d = str;
                break;
            case "ARTIST":
                b8.f38914b = str;
                break;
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8734a.equals(bVar.f8734a) && this.f8735b.equals(bVar.f8735b);
    }

    public final int hashCode() {
        return this.f8735b.hashCode() + AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f8734a);
    }

    public final String toString() {
        String str = this.f8734a;
        int iG = AbstractC3879d.g(5, str);
        String str2 = this.f8735b;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(iG, str2));
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f8734a);
        parcel.writeString(this.f8735b);
    }

    public b(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f8734a = string;
        this.f8735b = parcel.readString();
    }
}
