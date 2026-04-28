package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.AbstractC4653o;
import y0.B;

/* JADX INFO: renamed from: b1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0826a extends k {
    public static final Parcelable.Creator<C0826a> CREATOR = new A5.f(29);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f10447e;

    public C0826a(String str, String str2, int i7, byte[] bArr) {
        super(ApicFrame.ID);
        this.f10444b = str;
        this.f10445c = str2;
        this.f10446d = i7;
        this.f10447e = bArr;
    }

    @Override // y0.E
    public final void K(B b8) {
        b8.a(this.f10446d, this.f10447e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0826a.class != obj.getClass()) {
            return false;
        }
        C0826a c0826a = (C0826a) obj;
        return this.f10446d == c0826a.f10446d && A.a(this.f10444b, c0826a.f10444b) && A.a(this.f10445c, c0826a.f10445c) && Arrays.equals(this.f10447e, c0826a.f10447e);
    }

    public final int hashCode() {
        int i7 = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10446d) * 31;
        String str = this.f10444b;
        int iHashCode = (i7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10445c;
        return Arrays.hashCode(this.f10447e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(25, str);
        String str2 = this.f10444b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.f10445c;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG2, str3), str, ": mimeType=", str2, ", description=");
        sbB.append(str3);
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10444b);
        parcel.writeString(this.f10445c);
        parcel.writeInt(this.f10446d);
        parcel.writeByteArray(this.f10447e);
    }

    public C0826a(Parcel parcel) {
        super(ApicFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10444b = string;
        this.f10445c = parcel.readString();
        this.f10446d = parcel.readInt();
        this.f10447e = parcel.createByteArray();
    }
}
