package D5;

import android.animation.TimeInterpolator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f1474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1476e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f1474c;
        return timeInterpolator != null ? timeInterpolator : a.f1466b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1472a == dVar.f1472a && this.f1473b == dVar.f1473b && this.f1475d == dVar.f1475d && this.f1476e == dVar.f1476e) {
            return a().getClass().equals(dVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f1472a;
        long j9 = this.f1473b;
        return ((((a().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j9 >>> 32) ^ j9))) * 31)) * 31) + this.f1475d) * 31) + this.f1476e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(d.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f1472a);
        sb2.append(" duration: ");
        sb2.append(this.f1473b);
        sb2.append(" interpolator: ");
        sb2.append(a().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f1475d);
        sb2.append(" repeatMode: ");
        return AbstractC3879d.p(sb2, this.f1476e, "}\n");
    }
}
