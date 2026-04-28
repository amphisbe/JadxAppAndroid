package n5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f34986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f34987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f34989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f34991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f34992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f34993i;

    public s(long j, Integer num, o oVar, long j9, byte[] bArr, String str, long j10, v vVar, p pVar) {
        this.f34985a = j;
        this.f34986b = num;
        this.f34987c = oVar;
        this.f34988d = j9;
        this.f34989e = bArr;
        this.f34990f = str;
        this.f34991g = j10;
        this.f34992h = vVar;
        this.f34993i = pVar;
    }

    public final boolean equals(Object obj) {
        Integer num;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e2 = (E) obj;
        s sVar = (s) e2;
        if (this.f34985a == sVar.f34985a && ((num = this.f34986b) != null ? num.equals(sVar.f34986b) : sVar.f34986b == null) && ((oVar = this.f34987c) != null ? oVar.equals(sVar.f34987c) : sVar.f34987c == null)) {
            if (this.f34988d == sVar.f34988d) {
                if (Arrays.equals(this.f34989e, e2 instanceof s ? ((s) e2).f34989e : sVar.f34989e)) {
                    String str = sVar.f34990f;
                    String str2 = this.f34990f;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f34991g == sVar.f34991g) {
                            v vVar = sVar.f34992h;
                            v vVar2 = this.f34992h;
                            if (vVar2 != null ? vVar2.equals(vVar) : vVar == null) {
                                p pVar = sVar.f34993i;
                                p pVar2 = this.f34993i;
                                if (pVar2 == null) {
                                    if (pVar == null) {
                                        return true;
                                    }
                                } else if (pVar2.equals(pVar)) {
                                    return true;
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
        long j = this.f34985a;
        int i7 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f34986b;
        int iHashCode = (i7 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        o oVar = this.f34987c;
        int iHashCode2 = (iHashCode ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        long j9 = this.f34988d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f34989e)) * 1000003;
        String str = this.f34990f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j10 = this.f34991g;
        int i9 = (iHashCode4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        v vVar = this.f34992h;
        int iHashCode5 = (i9 ^ (vVar == null ? 0 : vVar.hashCode())) * 1000003;
        p pVar = this.f34993i;
        return iHashCode5 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f34985a + ", eventCode=" + this.f34986b + ", complianceData=" + this.f34987c + ", eventUptimeMs=" + this.f34988d + ", sourceExtension=" + Arrays.toString(this.f34989e) + ", sourceExtensionJsonProto3=" + this.f34990f + ", timezoneOffsetSeconds=" + this.f34991g + ", networkConnectionInfo=" + this.f34992h + ", experimentIds=" + this.f34993i + "}";
    }
}
