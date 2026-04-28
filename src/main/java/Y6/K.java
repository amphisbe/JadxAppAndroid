package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class K extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39490f;

    public K(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f39485a = str;
        this.f39486b = str2;
        this.f39487c = str3;
        this.f39488d = str4;
        this.f39489e = str5;
        this.f39490f = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (this.f39485a.equals(((K) v0Var).f39485a)) {
            K k = (K) v0Var;
            if (this.f39486b.equals(k.f39486b)) {
                String str = k.f39487c;
                String str2 = this.f39487c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = k.f39488d;
                    String str4 = this.f39488d;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = k.f39489e;
                        String str6 = this.f39489e;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            String str7 = k.f39490f;
                            String str8 = this.f39490f;
                            if (str8 == null) {
                                if (str7 == null) {
                                    return true;
                                }
                            } else if (str8.equals(str7)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f39485a.hashCode() ^ 1000003) * 1000003) ^ this.f39486b.hashCode()) * 1000003;
        String str = this.f39487c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f39488d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f39489e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f39490f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f39485a);
        sb2.append(", version=");
        sb2.append(this.f39486b);
        sb2.append(", displayVersion=");
        sb2.append(this.f39487c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f39488d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f39489e);
        sb2.append(", developmentPlatformVersion=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39490f, "}");
    }
}
