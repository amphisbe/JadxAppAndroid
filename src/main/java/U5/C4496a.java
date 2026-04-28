package u5;

import java.util.HashMap;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: u5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4496a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4591a f37817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f37818b;

    public C4496a(InterfaceC4591a interfaceC4591a, HashMap map) {
        this.f37817a = interfaceC4591a;
        this.f37818b = map;
    }

    public final long a(l5.c cVar, long j, int i7) {
        long time = j - this.f37817a.getTime();
        C4497b c4497b = (C4497b) this.f37818b.get(cVar);
        long j9 = c4497b.f37819a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i7 - 1) * j9 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j9 > 1 ? j9 : 2L) * ((long) r12)))), time), c4497b.f37820b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4496a)) {
            return false;
        }
        C4496a c4496a = (C4496a) obj;
        return this.f37817a.equals(c4496a.f37817a) && this.f37818b.equals(c4496a.f37818b);
    }

    public final int hashCode() {
        return ((this.f37817a.hashCode() ^ 1000003) * 1000003) ^ this.f37818b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f37817a + ", values=" + this.f37818b + "}";
    }
}
