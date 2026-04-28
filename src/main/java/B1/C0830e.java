package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: renamed from: b1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0830e extends k {
    public static final Parcelable.Creator<C0830e> CREATOR = new C0827b(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f10459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k[] f10460f;

    public C0830e(String str, boolean z3, boolean z7, String[] strArr, k[] kVarArr) {
        super(ChapterTocFrame.ID);
        this.f10456b = str;
        this.f10457c = z3;
        this.f10458d = z7;
        this.f10459e = strArr;
        this.f10460f = kVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0830e.class != obj.getClass()) {
            return false;
        }
        C0830e c0830e = (C0830e) obj;
        return this.f10457c == c0830e.f10457c && this.f10458d == c0830e.f10458d && A.a(this.f10456b, c0830e.f10456b) && Arrays.equals(this.f10459e, c0830e.f10459e) && Arrays.equals(this.f10460f, c0830e.f10460f);
    }

    public final int hashCode() {
        int i7 = (((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (this.f10457c ? 1 : 0)) * 31) + (this.f10458d ? 1 : 0)) * 31;
        String str = this.f10456b;
        return i7 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10456b);
        parcel.writeByte(this.f10457c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10458d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f10459e);
        k[] kVarArr = this.f10460f;
        parcel.writeInt(kVarArr.length);
        for (k kVar : kVarArr) {
            parcel.writeParcelable(kVar, 0);
        }
    }

    public C0830e(Parcel parcel) {
        super(ChapterTocFrame.ID);
        String string = parcel.readString();
        int i7 = A.f7a;
        this.f10456b = string;
        this.f10457c = parcel.readByte() != 0;
        this.f10458d = parcel.readByte() != 0;
        this.f10459e = parcel.createStringArray();
        int i9 = parcel.readInt();
        this.f10460f = new k[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            this.f10460f[i10] = (k) parcel.readParcelable(k.class.getClassLoader());
        }
    }
}
