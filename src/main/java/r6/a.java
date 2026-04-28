package R6;

import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f7052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7053e;

    public a(String str, String str2, String str3, b bVar, int i7) {
        this.f7049a = str;
        this.f7050b = str2;
        this.f7051c = str3;
        this.f7052d = bVar;
        this.f7053e = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f7049a;
        if (str != null ? str.equals(aVar.f7049a) : aVar.f7049a == null) {
            String str2 = this.f7050b;
            if (str2 != null ? str2.equals(aVar.f7050b) : aVar.f7050b == null) {
                String str3 = this.f7051c;
                if (str3 != null ? str3.equals(aVar.f7051c) : aVar.f7051c == null) {
                    b bVar = this.f7052d;
                    if (bVar != null ? bVar.equals(aVar.f7052d) : aVar.f7052d == null) {
                        int i7 = this.f7053e;
                        if (i7 == 0) {
                            if (aVar.f7053e == 0) {
                                return true;
                            }
                        } else if (AbstractC4428f.a(i7, aVar.f7053e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f7049a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f7050b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f7051c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f7052d;
        int iHashCode4 = (iHashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        int i7 = this.f7053e;
        return (i7 != 0 ? AbstractC4428f.d(i7) : 0) ^ iHashCode4;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationResponse{uri=");
        sb2.append(this.f7049a);
        sb2.append(", fid=");
        sb2.append(this.f7050b);
        sb2.append(", refreshToken=");
        sb2.append(this.f7051c);
        sb2.append(", authToken=");
        sb2.append(this.f7052d);
        sb2.append(", responseCode=");
        int i7 = this.f7053e;
        sb2.append(i7 != 1 ? i7 != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb2.append("}");
        return sb2.toString();
    }
}
