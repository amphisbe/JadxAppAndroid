package c1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import y0.E;

/* JADX INFO: renamed from: c1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1028e implements E {
    public static final Parcelable.Creator<C1028e> CREATOR = new C0827b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11946b;

    public C1028e(float f5, int i7) {
        this.f11945a = f5;
        this.f11946b = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1028e.class != obj.getClass()) {
            return false;
        }
        C1028e c1028e = (C1028e) obj;
        return this.f11945a == c1028e.f11945a && this.f11946b == c1028e.f11946b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f11945a).hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.f11946b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(73);
        sb2.append("smta: captureFrameRate=");
        sb2.append(this.f11945a);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(this.f11946b);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeFloat(this.f11945a);
        parcel.writeInt(this.f11946b);
    }

    public C1028e(Parcel parcel) {
        this.f11945a = parcel.readFloat();
        this.f11946b = parcel.readInt();
    }
}
