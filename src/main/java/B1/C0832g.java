package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: b1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0832g extends k {
    public static final Parcelable.Creator<C0832g> CREATOR = new C0827b(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f10467e;

    public C0832g(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.ID);
        this.f10464b = str;
        this.f10465c = str2;
        this.f10466d = str3;
        this.f10467e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0832g.class != obj.getClass()) {
            return false;
        }
        C0832g c0832g = (C0832g) obj;
        return A.a(this.f10464b, c0832g.f10464b) && A.a(this.f10465c, c0832g.f10465c) && A.a(this.f10466d, c0832g.f10466d) && Arrays.equals(this.f10467e, c0832g.f10467e);
    }

    public final int hashCode() {
        String str = this.f10464b;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10465c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10466d;
        return Arrays.hashCode(this.f10467e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(36, str);
        String str2 = this.f10464b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.f10465c;
        int iG3 = AbstractC3879d.g(iG2, str3);
        String str4 = this.f10466d;
        return Z1.a.m(AbstractC4653o.b(AbstractC3879d.g(iG3, str4), str, ": mimeType=", str2, ", filename="), str3, ", description=", str4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10464b);
        parcel.writeString(this.f10465c);
        parcel.writeString(this.f10466d);
        parcel.writeByteArray(this.f10467e);
    }

    public C0832g(Parcel parcel) {
        super(GeobFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10464b = string;
        this.f10465c = parcel.readString();
        this.f10466d = parcel.readString();
        this.f10467e = parcel.createByteArray();
    }
}
