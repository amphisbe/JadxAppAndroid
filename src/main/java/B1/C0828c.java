package b1;

import A0.A;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: renamed from: b1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0828c extends k {
    public static final Parcelable.Creator<C0828c> CREATOR = new C0827b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f10449b;

    public C0828c(String str, byte[] bArr) {
        super(str);
        this.f10449b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0828c.class != obj.getClass()) {
            return false;
        }
        C0828c c0828c = (C0828c) obj;
        return this.f10473a.equals(c0828c.f10473a) && Arrays.equals(this.f10449b, c0828c.f10449b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10449b) + AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f10473a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10473a);
        parcel.writeByteArray(this.f10449b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0828c(Parcel parcel) {
        String string = parcel.readString();
        int i7 = A.f7a;
        super(string);
        this.f10449b = parcel.createByteArray();
    }
}
