package E9;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f2389d = new d(0, 0, k.f2403a);

    @Override // E9.f
    public final StringBuilder a(StringBuilder sb2) {
        sb2.append(toString());
        return sb2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f2392b == this.f2392b && dVar.f2393c == this.f2393c;
    }

    public final int hashCode() {
        return this.f2392b ^ this.f2393c;
    }

    @Override // E9.f
    public final String toString() {
        int i7 = this.f2392b;
        int i9 = i7;
        while (true) {
            a aVar = this.f2391a;
            if (aVar.f2375a[i9] == 0) {
                return aVar.c(i7, i9 - i7);
            }
            i9++;
        }
    }
}
