package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: renamed from: b1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0829d extends k {
    public static final Parcelable.Creator<C0829d> CREATOR = new C0827b(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k[] f10455g;

    public C0829d(String str, int i7, int i9, long j, long j9, k[] kVarArr) {
        super(ChapterFrame.ID);
        this.f10450b = str;
        this.f10451c = i7;
        this.f10452d = i9;
        this.f10453e = j;
        this.f10454f = j9;
        this.f10455g = kVarArr;
    }

    @Override // b1.k, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0829d.class != obj.getClass()) {
            return false;
        }
        C0829d c0829d = (C0829d) obj;
        return this.f10451c == c0829d.f10451c && this.f10452d == c0829d.f10452d && this.f10453e == c0829d.f10453e && this.f10454f == c0829d.f10454f && A.a(this.f10450b, c0829d.f10450b) && Arrays.equals(this.f10455g, c0829d.f10455g);
    }

    public final int hashCode() {
        int i7 = (((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10451c) * 31) + this.f10452d) * 31) + ((int) this.f10453e)) * 31) + ((int) this.f10454f)) * 31;
        String str = this.f10450b;
        return i7 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10450b);
        parcel.writeInt(this.f10451c);
        parcel.writeInt(this.f10452d);
        parcel.writeLong(this.f10453e);
        parcel.writeLong(this.f10454f);
        k[] kVarArr = this.f10455g;
        parcel.writeInt(kVarArr.length);
        for (k kVar : kVarArr) {
            parcel.writeParcelable(kVar, 0);
        }
    }

    public C0829d(Parcel parcel) {
        super(ChapterFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10450b = string;
        this.f10451c = parcel.readInt();
        this.f10452d = parcel.readInt();
        this.f10453e = parcel.readLong();
        this.f10454f = parcel.readLong();
        int i9 = parcel.readInt();
        this.f10455g = new k[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            this.f10455g[i10] = (k) parcel.readParcelable(k.class.getClassLoader());
        }
    }
}
