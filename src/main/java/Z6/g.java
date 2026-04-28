package Z6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f8883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f8884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f8885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f8886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f8887e;

    public g(Boolean bool, Double d9, Integer num, Integer num2, Long l9) {
        this.f8883a = bool;
        this.f8884b = d9;
        this.f8885c = num;
        this.f8886d = num2;
        this.f8887e = l9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f8883a, gVar.f8883a) && Intrinsics.areEqual((Object) this.f8884b, (Object) gVar.f8884b) && Intrinsics.areEqual(this.f8885c, gVar.f8885c) && Intrinsics.areEqual(this.f8886d, gVar.f8886d) && Intrinsics.areEqual(this.f8887e, gVar.f8887e);
    }

    public final int hashCode() {
        Boolean bool = this.f8883a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d9 = this.f8884b;
        int iHashCode2 = (iHashCode + (d9 == null ? 0 : d9.hashCode())) * 31;
        Integer num = this.f8885c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f8886d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l9 = this.f8887e;
        return iHashCode4 + (l9 != null ? l9.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f8883a + ", sessionSamplingRate=" + this.f8884b + ", sessionRestartTimeout=" + this.f8885c + ", cacheDuration=" + this.f8886d + ", cacheUpdatedTime=" + this.f8887e + ')';
    }
}
