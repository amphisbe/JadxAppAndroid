package j1;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i1.e implements Comparable {
    public long j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (f(4) == gVar.f(4)) {
            long j = this.f2061f - gVar.f2061f;
            if (j == 0) {
                j = this.j - gVar.j;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
        } else if (!f(4)) {
            return -1;
        }
        return 1;
    }
}
