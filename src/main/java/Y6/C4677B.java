package y6;

/* JADX INFO: renamed from: y6.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4677B extends O0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f39432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f39434i;
    public final String j;
    public final J k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final G f39435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C4679D f39436m;

    public C4677B(String str, String str2, int i7, String str3, String str4, String str5, String str6, String str7, String str8, J j, G g10, C4679D c4679d) {
        this.f39427b = str;
        this.f39428c = str2;
        this.f39429d = i7;
        this.f39430e = str3;
        this.f39431f = str4;
        this.f39432g = str5;
        this.f39433h = str6;
        this.f39434i = str7;
        this.j = str8;
        this.k = j;
        this.f39435l = g10;
        this.f39436m = c4679d;
    }

    public final C4676A a() {
        C4676A c4676a = new C4676A();
        c4676a.f39416a = this.f39427b;
        c4676a.f39417b = this.f39428c;
        c4676a.f39418c = this.f39429d;
        c4676a.f39419d = this.f39430e;
        c4676a.f39420e = this.f39431f;
        c4676a.f39421f = this.f39432g;
        c4676a.f39422g = this.f39433h;
        c4676a.f39423h = this.f39434i;
        c4676a.f39424i = this.j;
        c4676a.j = this.k;
        c4676a.k = this.f39435l;
        c4676a.f39425l = this.f39436m;
        c4676a.f39426m = (byte) 1;
        return c4676a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O0)) {
            return false;
        }
        C4677B c4677b = (C4677B) ((O0) obj);
        if (this.f39427b.equals(c4677b.f39427b)) {
            if (this.f39428c.equals(c4677b.f39428c) && this.f39429d == c4677b.f39429d && this.f39430e.equals(c4677b.f39430e)) {
                String str = c4677b.f39431f;
                String str2 = this.f39431f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = c4677b.f39432g;
                    String str4 = this.f39432g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = c4677b.f39433h;
                        String str6 = this.f39433h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.f39434i.equals(c4677b.f39434i) && this.j.equals(c4677b.j)) {
                                J j = c4677b.k;
                                J j9 = this.k;
                                if (j9 != null ? j9.equals(j) : j == null) {
                                    G g10 = c4677b.f39435l;
                                    G g11 = this.f39435l;
                                    if (g11 != null ? g11.equals(g10) : g10 == null) {
                                        C4679D c4679d = c4677b.f39436m;
                                        C4679D c4679d2 = this.f39436m;
                                        if (c4679d2 == null) {
                                            if (c4679d == null) {
                                                return true;
                                            }
                                        } else if (c4679d2.equals(c4679d)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f39427b.hashCode() ^ 1000003) * 1000003) ^ this.f39428c.hashCode()) * 1000003) ^ this.f39429d) * 1000003) ^ this.f39430e.hashCode()) * 1000003;
        String str = this.f39431f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f39432g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f39433h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f39434i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        J j = this.k;
        int iHashCode5 = (iHashCode4 ^ (j == null ? 0 : j.hashCode())) * 1000003;
        G g10 = this.f39435l;
        int iHashCode6 = (iHashCode5 ^ (g10 == null ? 0 : g10.hashCode())) * 1000003;
        C4679D c4679d = this.f39436m;
        return iHashCode6 ^ (c4679d != null ? c4679d.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f39427b + ", gmpAppId=" + this.f39428c + ", platform=" + this.f39429d + ", installationUuid=" + this.f39430e + ", firebaseInstallationId=" + this.f39431f + ", firebaseAuthenticationToken=" + this.f39432g + ", appQualitySessionId=" + this.f39433h + ", buildVersion=" + this.f39434i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.f39435l + ", appExitInfo=" + this.f39436m + "}";
    }
}
