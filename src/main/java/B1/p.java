package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k {
    public static final Parcelable.Creator<p> CREATOR = new C0827b(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10487c;

    public p(String str, String str2, String str3) {
        super(str);
        this.f10486b = str2;
        this.f10487c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f10473a.equals(pVar.f10473a) && A.a(this.f10486b, pVar.f10486b) && A.a(this.f10487c, pVar.f10487c);
    }

    public final int hashCode() {
        int iF = AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f10473a);
        String str = this.f10486b;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10487c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(6, str);
        String str2 = this.f10487c;
        return AbstractC3879d.l(AbstractC3879d.g(iG, str2), str, ": url=", str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10473a);
        parcel.writeString(this.f10486b);
        parcel.writeString(this.f10487c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        super(string);
        this.f10486b = parcel.readString();
        this.f10487c = parcel.readString();
    }
}
