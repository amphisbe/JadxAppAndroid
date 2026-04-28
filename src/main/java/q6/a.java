package Q6;

import com.mbridge.msdk.video.bt.component.e;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6715g;

    public a(String str, int i7, long j, String str2, String str3, String str4, long j9) {
        this.f6709a = str;
        this.f6710b = i7;
        this.f6711c = str2;
        this.f6712d = str3;
        this.f6713e = j;
        this.f6714f = j9;
        this.f6715g = str4;
    }

    public final Ca.b a() {
        Ca.b bVar = new Ca.b();
        bVar.f1039b = this.f6709a;
        bVar.f1040c = this.f6710b;
        bVar.f1041d = this.f6711c;
        bVar.f1042e = this.f6712d;
        bVar.f1043f = Long.valueOf(this.f6713e);
        bVar.f1044g = Long.valueOf(this.f6714f);
        bVar.f1045h = this.f6715g;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f6709a;
        if (str != null ? str.equals(aVar.f6709a) : aVar.f6709a == null) {
            if (AbstractC4428f.a(this.f6710b, aVar.f6710b)) {
                String str2 = aVar.f6711c;
                String str3 = this.f6711c;
                if (str3 != null ? str3.equals(str2) : str2 == null) {
                    String str4 = aVar.f6712d;
                    String str5 = this.f6712d;
                    if (str5 != null ? str5.equals(str4) : str4 == null) {
                        if (this.f6713e == aVar.f6713e && this.f6714f == aVar.f6714f) {
                            String str6 = aVar.f6715g;
                            String str7 = this.f6715g;
                            if (str7 == null) {
                                if (str6 == null) {
                                    return true;
                                }
                            } else if (str7.equals(str6)) {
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
        String str = this.f6709a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ AbstractC4428f.d(this.f6710b)) * 1000003;
        String str2 = this.f6711c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6712d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f6713e;
        int i7 = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j9 = this.f6714f;
        int i9 = (i7 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        String str4 = this.f6715g;
        return (str4 != null ? str4.hashCode() : 0) ^ i9;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f6709a);
        sb2.append(", registrationStatus=");
        int i7 = this.f6710b;
        sb2.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? "null" : "REGISTER_ERROR" : "REGISTERED" : "UNREGISTERED" : "NOT_GENERATED" : "ATTEMPT_MIGRATION");
        sb2.append(", authToken=");
        sb2.append(this.f6711c);
        sb2.append(", refreshToken=");
        sb2.append(this.f6712d);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f6713e);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f6714f);
        sb2.append(", fisError=");
        return e.i(sb2, this.f6715g, "}");
    }
}
