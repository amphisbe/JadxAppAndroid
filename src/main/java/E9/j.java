package E9;

/* JADX INFO: loaded from: classes4.dex */
public class j extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f2402e = new j(1, 1, k.f2403a);

    @Override // E9.f
    public StringBuilder a(StringBuilder sb2) {
        sb2.append("[ ");
        int i7 = 0;
        while (true) {
            int i9 = this.f2400d;
            if (i7 >= i9) {
                sb2.append(" ]");
                return sb2;
            }
            b(i7).k(sb2);
            if (i7 != i9 - 1) {
                sb2.append(", ");
            }
            i7++;
        }
    }

    public g b(int i7) {
        long j = this.f2400d;
        long j9 = i7;
        if (j9 >= j) {
            return g.f2394f;
        }
        int i9 = this.f2392b;
        int i10 = this.f2393c;
        int i11 = (int) ((j * ((long) i10)) + ((long) i9) + j9);
        a aVar = this.f2391a;
        return new g(aVar, (i7 * i10) + i9, i10, aVar.f2375a[i11] & 255);
    }
}
