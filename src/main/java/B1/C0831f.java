package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: b1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0831f extends k {
    public static final Parcelable.Creator<C0831f> CREATOR = new C0827b(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10463d;

    public C0831f(String str, String str2, String str3) {
        super(CommentFrame.ID);
        this.f10461b = str;
        this.f10462c = str2;
        this.f10463d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0831f.class != obj.getClass()) {
            return false;
        }
        C0831f c0831f = (C0831f) obj;
        return A.a(this.f10462c, c0831f.f10462c) && A.a(this.f10461b, c0831f.f10461b) && A.a(this.f10463d, c0831f.f10463d);
    }

    public final int hashCode() {
        String str = this.f10461b;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10462c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10463d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // b1.k
    public final String toString() {
        String str = this.f10473a;
        int iG = AbstractC3879d.g(25, str);
        String str2 = this.f10461b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.f10462c;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG2, str3), str, ": language=", str2, ", description=");
        sbB.append(str3);
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10473a);
        parcel.writeString(this.f10461b);
        parcel.writeString(this.f10463d);
    }

    public C0831f(Parcel parcel) {
        super(CommentFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10461b = string;
        this.f10462c = parcel.readString();
        this.f10463d = parcel.readString();
    }
}
