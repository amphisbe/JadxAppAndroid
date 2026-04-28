package d3;

import com.mbridge.msdk.video.bt.component.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3302c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f30997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f30998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f31004i;
    public final Long j;
    public final Long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f31005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f31006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f31007n;

    public C3302c(long j, Long l9, Long l10, String str, String str2, String str3, String str4, String str5, Integer num, Long l11, Long l12, String str6, boolean z3, String str7) {
        this.f30996a = j;
        this.f30997b = l9;
        this.f30998c = l10;
        this.f30999d = str;
        this.f31000e = str2;
        this.f31001f = str3;
        this.f31002g = str4;
        this.f31003h = str5;
        this.f31004i = num;
        this.j = l11;
        this.k = l12;
        this.f31005l = str6;
        this.f31006m = z3;
        this.f31007n = str7;
    }

    public final EnumC3301b a() {
        return this.f31005l != null ? EnumC3301b.f30994c : this.f31004i == null ? EnumC3301b.f30992a : EnumC3301b.f30993b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3302c)) {
            return false;
        }
        C3302c c3302c = (C3302c) obj;
        return this.f30996a == c3302c.f30996a && Intrinsics.areEqual(this.f30997b, c3302c.f30997b) && Intrinsics.areEqual(this.f30998c, c3302c.f30998c) && Intrinsics.areEqual(this.f30999d, c3302c.f30999d) && Intrinsics.areEqual(this.f31000e, c3302c.f31000e) && Intrinsics.areEqual(this.f31001f, c3302c.f31001f) && Intrinsics.areEqual(this.f31002g, c3302c.f31002g) && Intrinsics.areEqual(this.f31003h, c3302c.f31003h) && Intrinsics.areEqual(this.f31004i, c3302c.f31004i) && Intrinsics.areEqual(this.j, c3302c.j) && Intrinsics.areEqual(this.k, c3302c.k) && Intrinsics.areEqual(this.f31005l, c3302c.f31005l) && this.f31006m == c3302c.f31006m && Intrinsics.areEqual(this.f31007n, c3302c.f31007n);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f30996a) * 31;
        Long l9 = this.f30997b;
        int iHashCode2 = (iHashCode + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.f30998c;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f30999d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f31000e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f31001f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f31002g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f31003h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f31004i;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Long l11 = this.j;
        int iHashCode10 = (iHashCode9 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.k;
        int iHashCode11 = (iHashCode10 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str6 = this.f31005l;
        int iB = e.b((iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.f31006m);
        String str7 = this.f31007n;
        return iB + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HttpTransactionTuple(id=");
        sb2.append(this.f30996a);
        sb2.append(", requestDate=");
        sb2.append(this.f30997b);
        sb2.append(", tookMs=");
        sb2.append(this.f30998c);
        sb2.append(", protocol=");
        sb2.append(this.f30999d);
        sb2.append(", method=");
        sb2.append(this.f31000e);
        sb2.append(", host=");
        sb2.append(this.f31001f);
        sb2.append(", path=");
        sb2.append(this.f31002g);
        sb2.append(", scheme=");
        sb2.append(this.f31003h);
        sb2.append(", responseCode=");
        sb2.append(this.f31004i);
        sb2.append(", requestPayloadSize=");
        sb2.append(this.j);
        sb2.append(", responsePayloadSize=");
        sb2.append(this.k);
        sb2.append(", error=");
        sb2.append(this.f31005l);
        sb2.append(", graphQlDetected=");
        sb2.append(this.f31006m);
        sb2.append(", graphQlOperationName=");
        return e.i(sb2, this.f31007n, ")");
    }
}
