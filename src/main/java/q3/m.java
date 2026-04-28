package q3;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36225b;

    public m(int i7, int i9) {
        this.f36224a = i7;
        this.f36225b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f36224a == mVar.f36224a && this.f36225b == mVar.f36225b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36225b) + (Integer.hashCode(this.f36224a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SearchItemBodyLine(indexBodyLine=");
        sb2.append(this.f36224a);
        sb2.append(", indexStartOfQuerySubString=");
        return AbstractC3879d.p(sb2, this.f36225b, ")");
    }
}
