package Y0;

import A0.A;
import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.C4654p;
import y0.C4655q;
import y0.E;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {
    public static final Parcelable.Creator<a> CREATOR;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4655q f8591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4655q f8592h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f8597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8598f;

    static {
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.APPLICATION_ID3;
        f8591g = new C4655q(c4654p);
        C4654p c4654p2 = new C4654p();
        c4654p2.k = MimeTypes.APPLICATION_SCTE35;
        f8592h = new C4655q(c4654p2);
        CREATOR = new f(10);
    }

    public a(String str, String str2, long j, long j9, byte[] bArr) {
        this.f8593a = str;
        this.f8594b = str2;
        this.f8595c = j;
        this.f8596d = j9;
        this.f8597e = bArr;
    }

    @Override // y0.E
    public final byte[] U() {
        if (m() != null) {
            return this.f8597e;
        }
        return null;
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
        return this.f8595c == aVar.f8595c && this.f8596d == aVar.f8596d && A.a(this.f8593a, aVar.f8593a) && A.a(this.f8594b, aVar.f8594b) && Arrays.equals(this.f8597e, aVar.f8597e);
    }

    public final int hashCode() {
        if (this.f8598f == 0) {
            String str = this.f8593a;
            int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f8594b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.f8595c;
            int i7 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j9 = this.f8596d;
            this.f8598f = Arrays.hashCode(this.f8597e) + ((i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31);
        }
        return this.f8598f;
    }

    @Override // y0.E
    public final C4655q m() {
        String str = this.f8593a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f8592h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f8591g;
            default:
                return null;
        }
    }

    public final String toString() {
        String str = this.f8593a;
        int iG = AbstractC3879d.g(79, str);
        String str2 = this.f8594b;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(iG, str2));
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(this.f8596d);
        sb2.append(", durationMs=");
        sb2.append(this.f8595c);
        sb2.append(", value=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f8593a);
        parcel.writeString(this.f8594b);
        parcel.writeLong(this.f8595c);
        parcel.writeLong(this.f8596d);
        parcel.writeByteArray(this.f8597e);
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f8593a = string;
        this.f8594b = parcel.readString();
        this.f8595c = parcel.readLong();
        this.f8596d = parcel.readLong();
        this.f8597e = parcel.createByteArray();
    }
}
