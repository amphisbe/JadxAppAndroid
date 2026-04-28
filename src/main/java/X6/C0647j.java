package X6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0647j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0646i f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC0646i f8443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f8444c;

    public C0647j(EnumC0646i performance, EnumC0646i crashlytics, double d9) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f8442a = performance;
        this.f8443b = crashlytics;
        this.f8444c = d9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0647j)) {
            return false;
        }
        C0647j c0647j = (C0647j) obj;
        return this.f8442a == c0647j.f8442a && this.f8443b == c0647j.f8443b && Double.compare(this.f8444c, c0647j.f8444c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f8444c) + ((this.f8443b.hashCode() + (this.f8442a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f8442a + ", crashlytics=" + this.f8443b + ", sessionSamplingRate=" + this.f8444c + ')';
    }
}
