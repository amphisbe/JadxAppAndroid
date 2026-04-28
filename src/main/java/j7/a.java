package j7;

import k7.C3782a;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f33426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f33427d;

    public a(f fVar, int i7, int i9) {
        super(fVar);
        this.f33426c = (short) i7;
        this.f33427d = (short) i9;
    }

    @Override // j7.f
    public final void a(C3782a c3782a, byte[] bArr) {
        int i7 = 0;
        while (true) {
            short s3 = this.f33427d;
            if (i7 >= s3) {
                return;
            }
            if (i7 == 0 || (i7 == 31 && s3 <= 62)) {
                c3782a.b(31, 5);
                if (s3 > 62) {
                    c3782a.b(s3 - 31, 16);
                } else if (i7 == 0) {
                    c3782a.b(Math.min((int) s3, 31), 5);
                } else {
                    c3782a.b(s3 - 31, 5);
                }
            }
            c3782a.b(bArr[this.f33426c + i7], 8);
            i7++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f33426c);
        sb2.append("::");
        sb2.append((r1 + this.f33427d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
