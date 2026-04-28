package v6;

/* JADX INFO: renamed from: v6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4527b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38213c;

    public C4527b(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f38211a = str;
        this.f38212b = str2;
        this.f38213c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4527b)) {
            return false;
        }
        C4527b c4527b = (C4527b) obj;
        if (this.f38211a.equals(c4527b.f38211a)) {
            String str = c4527b.f38212b;
            String str2 = this.f38212b;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = c4527b.f38213c;
                String str4 = this.f38213c;
                if (str4 == null) {
                    if (str3 == null) {
                        return true;
                    }
                } else if (str4.equals(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f38211a.hashCode() ^ 1000003) * 1000003;
        String str = this.f38212b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f38213c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f38211a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f38212b);
        sb2.append(", firebaseAuthenticationToken=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f38213c, "}");
    }
}
