package y6;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class J extends N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f39479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f39480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f39481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4702k0 f39482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4700j0 f39483i;
    public final N j;
    public final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f39484l;

    public J(String str, String str2, String str3, long j, Long l9, boolean z3, K k, C4702k0 c4702k0, C4700j0 c4700j0, N n10, List list, int i7) {
        this.f39475a = str;
        this.f39476b = str2;
        this.f39477c = str3;
        this.f39478d = j;
        this.f39479e = l9;
        this.f39480f = z3;
        this.f39481g = k;
        this.f39482h = c4702k0;
        this.f39483i = c4700j0;
        this.j = n10;
        this.k = list;
        this.f39484l = i7;
    }

    public final I a() {
        I i7 = new I();
        i7.f39464a = this.f39475a;
        i7.f39465b = this.f39476b;
        i7.f39466c = this.f39477c;
        i7.f39467d = this.f39478d;
        i7.f39468e = this.f39479e;
        i7.f39469f = this.f39480f;
        i7.f39470g = this.f39481g;
        i7.f39471h = this.f39482h;
        i7.f39472i = this.f39483i;
        i7.j = this.j;
        i7.k = this.k;
        i7.f39473l = this.f39484l;
        i7.f39474m = (byte) 7;
        return i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        J j = (J) ((N0) obj);
        if (this.f39475a.equals(j.f39475a)) {
            if (this.f39476b.equals(j.f39476b)) {
                String str = j.f39477c;
                String str2 = this.f39477c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f39478d == j.f39478d) {
                        Long l9 = j.f39479e;
                        Long l10 = this.f39479e;
                        if (l10 != null ? l10.equals(l9) : l9 == null) {
                            if (this.f39480f == j.f39480f && this.f39481g.equals(j.f39481g)) {
                                C4702k0 c4702k0 = j.f39482h;
                                C4702k0 c4702k02 = this.f39482h;
                                if (c4702k02 != null ? c4702k02.equals(c4702k0) : c4702k0 == null) {
                                    C4700j0 c4700j0 = j.f39483i;
                                    C4700j0 c4700j02 = this.f39483i;
                                    if (c4700j02 != null ? c4700j02.equals(c4700j0) : c4700j0 == null) {
                                        N n10 = j.j;
                                        N n11 = this.j;
                                        if (n11 != null ? n11.equals(n10) : n10 == null) {
                                            List list = j.k;
                                            List list2 = this.k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.f39484l == j.f39484l) {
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
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f39475a.hashCode() ^ 1000003) * 1000003) ^ this.f39476b.hashCode()) * 1000003;
        String str = this.f39477c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j = this.f39478d;
        int i7 = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l9 = this.f39479e;
        int iHashCode3 = (((((i7 ^ (l9 == null ? 0 : l9.hashCode())) * 1000003) ^ (this.f39480f ? 1231 : 1237)) * 1000003) ^ this.f39481g.hashCode()) * 1000003;
        C4702k0 c4702k0 = this.f39482h;
        int iHashCode4 = (iHashCode3 ^ (c4702k0 == null ? 0 : c4702k0.hashCode())) * 1000003;
        C4700j0 c4700j0 = this.f39483i;
        int iHashCode5 = (iHashCode4 ^ (c4700j0 == null ? 0 : c4700j0.hashCode())) * 1000003;
        N n10 = this.j;
        int iHashCode6 = (iHashCode5 ^ (n10 == null ? 0 : n10.hashCode())) * 1000003;
        List list = this.k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f39484l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f39475a);
        sb2.append(", identifier=");
        sb2.append(this.f39476b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f39477c);
        sb2.append(", startedAt=");
        sb2.append(this.f39478d);
        sb2.append(", endedAt=");
        sb2.append(this.f39479e);
        sb2.append(", crashed=");
        sb2.append(this.f39480f);
        sb2.append(", app=");
        sb2.append(this.f39481g);
        sb2.append(", user=");
        sb2.append(this.f39482h);
        sb2.append(", os=");
        sb2.append(this.f39483i);
        sb2.append(", device=");
        sb2.append(this.j);
        sb2.append(", events=");
        sb2.append(this.k);
        sb2.append(", generatorType=");
        return AbstractC3879d.p(sb2, this.f39484l, "}");
    }
}
