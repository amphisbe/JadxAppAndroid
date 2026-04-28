package c4;

import h0.AbstractC3562a;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC3562a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12120b;

    public r(int i7) {
        this.f12119a = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f12119a == ((r) obj).f12119a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12119a);
    }

    public final String toString() {
        return AbstractC3879d.p(new StringBuilder("StarModel(index="), this.f12119a, ")");
    }
}
