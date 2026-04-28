package F4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2952c;

    public l(String type, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f2950a = type;
        this.f2951b = str;
        this.f2952c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f2950a, lVar.f2950a) && Intrinsics.areEqual(this.f2951b, lVar.f2951b) && Intrinsics.areEqual(this.f2952c, lVar.f2952c);
    }

    public final int hashCode() {
        int iHashCode = this.f2950a.hashCode() * 31;
        String str = this.f2951b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2952c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SingularLinkData(type=");
        sb2.append(this.f2950a);
        sb2.append(", playletld=");
        sb2.append(this.f2951b);
        sb2.append(", episode=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f2952c, ")");
    }
}
