package F4;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2959c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f2957a, oVar.f2957a) && Intrinsics.areEqual(this.f2958b, oVar.f2958b) && Intrinsics.areEqual(this.f2959c, oVar.f2959c);
    }

    public final int hashCode() {
        String str = this.f2957a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f2958b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2959c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f2958b;
        String str2 = this.f2959c;
        StringBuilder sb2 = new StringBuilder("TgData(deepLinkData=");
        AbstractC3879d.w(sb2, this.f2957a, ", deliveryLinkData=", str, ", channel=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, str2, ")");
    }
}
