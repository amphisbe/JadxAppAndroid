package E9;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f2388e = new c(1, 1, k.f2403a);

    @Override // E9.f
    public final StringBuilder a(StringBuilder sb2) {
        sb2.append('\"');
        sb2.append(this.f2391a.c(this.f2392b, this.f2400d));
        sb2.append('\"');
        return sb2;
    }

    public final byte[] b() {
        int i7 = this.f2400d;
        byte[] bArr = new byte[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = this.f2391a.f2375a[this.f2392b + i9];
        }
        return bArr;
    }

    @Override // E9.f
    public final String toString() {
        return this.f2391a.c(this.f2392b, this.f2400d);
    }
}
