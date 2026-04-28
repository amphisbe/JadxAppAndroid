package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k {
    public static final Parcelable.Creator<n> CREATOR = new C0827b(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f10483c;

    public n(String str, byte[] bArr) {
        super(PrivFrame.ID);
        this.f10482b = str;
        this.f10483c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return A.a(this.f10482b, nVar.f10482b) && Arrays.equals(this.f10483c, nVar.f10483c);
    }

    public final int hashCode() {
        String str = this.f10482b;
        return Arrays.hashCode(this.f10483c) + ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(8, str);
        String str2 = this.f10482b;
        return AbstractC3879d.l(AbstractC3879d.g(iG, str2), str, ": owner=", str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10482b);
        parcel.writeByteArray(this.f10483c);
    }

    public n(Parcel parcel) {
        super(PrivFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10482b = string;
        this.f10483c = parcel.createByteArray();
    }
}
