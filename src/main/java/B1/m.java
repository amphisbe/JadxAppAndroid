package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k {
    public static final Parcelable.Creator<m> CREATOR = new C0827b(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f10480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f10481f;

    public m(int i7, int i9, int i10, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f10477b = i7;
        this.f10478c = i9;
        this.f10479d = i10;
        this.f10480e = iArr;
        this.f10481f = iArr2;
    }

    @Override // b1.k, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f10477b == mVar.f10477b && this.f10478c == mVar.f10478c && this.f10479d == mVar.f10479d && Arrays.equals(this.f10480e, mVar.f10480e) && Arrays.equals(this.f10481f, mVar.f10481f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10481f) + ((Arrays.hashCode(this.f10480e) + ((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10477b) * 31) + this.f10478c) * 31) + this.f10479d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f10477b);
        parcel.writeInt(this.f10478c);
        parcel.writeInt(this.f10479d);
        parcel.writeIntArray(this.f10480e);
        parcel.writeIntArray(this.f10481f);
    }

    public m(Parcel parcel) {
        super("MLLT");
        this.f10477b = parcel.readInt();
        this.f10478c = parcel.readInt();
        this.f10479d = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i7 = A.f7a;
        this.f10480e = iArrCreateIntArray;
        this.f10481f = parcel.createIntArray();
    }
}
