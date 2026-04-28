package R0;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6795a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6801g;

    public final void a(E e2, D d9) {
        if (this.f6797c > 0) {
            e2.d(this.f6798d, this.f6799e, this.f6800f, this.f6801g, d9);
            this.f6797c = 0;
        }
    }

    public final void b(E e2, long j, int i7, int i9, int i10, D d9) {
        if (!(this.f6801g <= i9 + i10)) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.f6796b) {
            int i11 = this.f6797c;
            int i12 = i11 + 1;
            this.f6797c = i12;
            if (i11 == 0) {
                this.f6798d = j;
                this.f6799e = i7;
                this.f6800f = 0;
            }
            this.f6800f += i9;
            this.f6801g = i10;
            if (i12 >= 16) {
                a(e2, d9);
            }
        }
    }

    public final void c(o oVar) {
        if (this.f6796b) {
            return;
        }
        byte[] bArr = this.f6795a;
        int i7 = 0;
        oVar.peekFully(bArr, 0, 10);
        oVar.resetPeekPosition();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b8 = bArr[7];
            if ((b8 & 254) == 186) {
                i7 = 40 << ((bArr[(b8 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i7 == 0) {
            return;
        }
        this.f6796b = true;
    }
}
