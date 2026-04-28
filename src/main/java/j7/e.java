package j7;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f33436e = new e(f.f33441b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f33438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33440d;

    public e(f fVar, int i7, int i9, int i10) {
        this.f33438b = fVar;
        this.f33437a = i7;
        this.f33439c = i9;
        this.f33440d = i10;
    }

    public final e a(int i7) {
        f dVar = this.f33438b;
        int i9 = this.f33437a;
        int i10 = this.f33440d;
        if (i9 == 4 || i9 == 2) {
            int[] iArr = c.f33430c[i9];
            i9 = 0;
            int i11 = iArr[0];
            int i12 = 65535 & i11;
            int i13 = i11 >> 16;
            dVar.getClass();
            i10 += i13;
            dVar = new d(dVar, i12, i13);
        }
        int i14 = this.f33439c;
        int i15 = (i14 == 0 || i14 == 31) ? 18 : i14 == 62 ? 9 : 8;
        int i16 = i14 + 1;
        e eVar = new e(dVar, i9, i16, i10 + i15);
        return i16 == 2078 ? eVar.b(i7 + 1) : eVar;
    }

    public final e b(int i7) {
        int i9 = this.f33439c;
        if (i9 == 0) {
            return this;
        }
        f fVar = this.f33438b;
        fVar.getClass();
        return new e(new a(fVar, i7 - i9, i9), this.f33437a, 0, this.f33440d);
    }

    public final boolean c(e eVar) {
        int i7;
        int i9 = this.f33440d + (c.f33430c[this.f33437a][eVar.f33437a] >> 16);
        int i10 = eVar.f33439c;
        if (i10 > 0 && ((i7 = this.f33439c) == 0 || i7 > i10)) {
            i9 += 10;
        }
        return i9 <= eVar.f33440d;
    }

    public final e d(int i7, int i9) {
        int i10 = this.f33440d;
        f dVar = this.f33438b;
        int i11 = this.f33437a;
        if (i7 != i11) {
            int i12 = c.f33430c[i11][i7];
            int i13 = 65535 & i12;
            int i14 = i12 >> 16;
            dVar.getClass();
            i10 += i14;
            dVar = new d(dVar, i13, i14);
        }
        int i15 = i7 == 2 ? 4 : 5;
        dVar.getClass();
        return new e(new d(dVar, i9, i15), i7, 0, i10 + i15);
    }

    public final e e(int i7, int i9) {
        int i10 = this.f33437a;
        int i11 = i10 == 2 ? 4 : 5;
        int i12 = c.f33432e[i10][i7];
        f fVar = this.f33438b;
        fVar.getClass();
        return new e(new d(new d(fVar, i12, i11), i9, 5), i10, 0, this.f33440d + i11 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", c.f33429b[this.f33437a], Integer.valueOf(this.f33440d), Integer.valueOf(this.f33439c));
    }
}
