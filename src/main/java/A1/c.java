package A1;

import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f87b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88c;

    public c(long j, long j9, int i7) {
        this.f86a = j;
        this.f87b = j9;
        this.f88c = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f86a == cVar.f86a && this.f87b == cVar.f87b && this.f88c == cVar.f88c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f88c) + AbstractC4549a.c(this.f87b, Long.hashCode(this.f86a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TaxonomyVersion=");
        sb2.append(this.f86a);
        sb2.append(", ModelVersion=");
        sb2.append(this.f87b);
        sb2.append(", TopicCode=");
        return Z1.a.l("Topic { ", AbstractC3879d.p(sb2, this.f88c, " }"));
    }
}
