package o5;

import c3.C1034b;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f35495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f35496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f35499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f35500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f35502i;
    public final byte[] j;

    public h(String str, Integer num, k kVar, long j, long j9, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f35494a = str;
        this.f35495b = num;
        this.f35496c = kVar;
        this.f35497d = j;
        this.f35498e = j9;
        this.f35499f = map;
        this.f35500g = num2;
        this.f35501h = str2;
        this.f35502i = bArr;
        this.j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f35499f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f35499f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final C1034b c() {
        C1034b c1034b = new C1034b();
        String str = this.f35494a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c1034b.f11992a = str;
        c1034b.f11993b = this.f35495b;
        c1034b.f11998g = this.f35500g;
        c1034b.f11999h = this.f35501h;
        c1034b.f12000i = this.f35502i;
        c1034b.j = this.j;
        k kVar = this.f35496c;
        if (kVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c1034b.f11994c = kVar;
        c1034b.f11995d = Long.valueOf(this.f35497d);
        c1034b.f11996e = Long.valueOf(this.f35498e);
        c1034b.f11997f = new HashMap(this.f35499f);
        return c1034b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f35494a.equals(hVar.f35494a)) {
            Integer num = hVar.f35495b;
            Integer num2 = this.f35495b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.f35496c.equals(hVar.f35496c) && this.f35497d == hVar.f35497d && this.f35498e == hVar.f35498e && this.f35499f.equals(hVar.f35499f)) {
                    Integer num3 = hVar.f35500g;
                    Integer num4 = this.f35500g;
                    if (num4 != null ? num4.equals(num3) : num3 == null) {
                        String str = hVar.f35501h;
                        String str2 = this.f35501h;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (Arrays.equals(this.f35502i, hVar.f35502i) && Arrays.equals(this.j, hVar.j)) {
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
        int iHashCode = (this.f35494a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f35495b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f35496c.hashCode()) * 1000003;
        long j = this.f35497d;
        int i7 = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j9 = this.f35498e;
        int iHashCode3 = (((i7 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f35499f.hashCode()) * 1000003;
        Integer num2 = this.f35500g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f35501h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f35502i)) * 1000003) ^ Arrays.hashCode(this.j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f35494a + ", code=" + this.f35495b + ", encodedPayload=" + this.f35496c + ", eventMillis=" + this.f35497d + ", uptimeMillis=" + this.f35498e + ", autoMetadata=" + this.f35499f + ", productId=" + this.f35500g + ", pseudonymousId=" + this.f35501h + ", experimentIdsClear=" + Arrays.toString(this.f35502i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + "}";
    }
}
