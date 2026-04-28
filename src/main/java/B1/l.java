package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k {
    public static final Parcelable.Creator<l> CREATOR = new C0827b(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10476d;

    public l(String str, String str2, String str3) {
        super(InternalFrame.ID);
        this.f10474b = str;
        this.f10475c = str2;
        this.f10476d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return A.a(this.f10475c, lVar.f10475c) && A.a(this.f10474b, lVar.f10474b) && A.a(this.f10476d, lVar.f10476d);
    }

    public final int hashCode() {
        String str = this.f10474b;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10475c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10476d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(23, str);
        String str2 = this.f10474b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.f10475c;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG2, str3), str, ": domain=", str2, ", description=");
        sbB.append(str3);
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10473a);
        parcel.writeString(this.f10474b);
        parcel.writeString(this.f10476d);
    }

    public l(Parcel parcel) {
        super(InternalFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10474b = string;
        this.f10475c = parcel.readString();
        this.f10476d = parcel.readString();
    }
}
