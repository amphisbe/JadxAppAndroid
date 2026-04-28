package H0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class E extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3546i = 150000;
    public final long j = 20000;
    public final short k = 1024;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f3549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f3550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3555t;

    public E() {
        byte[] bArr = A0.A.f12f;
        this.f3549n = bArr;
        this.f3550o = bArr;
    }

    @Override // H0.t
    public final C0482c b(C0482c c0482c) throws C0483d {
        if (c0482c.f3602c == 2) {
            return this.f3548m ? c0482c : C0482c.f3599e;
        }
        throw new C0483d(c0482c);
    }

    @Override // H0.t
    public final void c() {
        if (this.f3548m) {
            C0482c c0482c = this.f3675b;
            int i7 = c0482c.f3603d;
            this.f3547l = i7;
            int i9 = c0482c.f3600a;
            int i10 = ((int) ((this.f3546i * ((long) i9)) / 1000000)) * i7;
            if (this.f3549n.length != i10) {
                this.f3549n = new byte[i10];
            }
            int i11 = ((int) ((this.j * ((long) i9)) / 1000000)) * i7;
            this.f3553r = i11;
            if (this.f3550o.length != i11) {
                this.f3550o = new byte[i11];
            }
        }
        this.f3551p = 0;
        this.f3555t = 0L;
        this.f3552q = 0;
        this.f3554s = false;
    }

    @Override // H0.t
    public final void d() {
        int i7 = this.f3552q;
        if (i7 > 0) {
            h(this.f3549n, i7);
        }
        if (this.f3554s) {
            return;
        }
        this.f3555t += (long) (this.f3553r / this.f3547l);
    }

    @Override // H0.t
    public final void e() {
        this.f3548m = false;
        this.f3553r = 0;
        byte[] bArr = A0.A.f12f;
        this.f3549n = bArr;
        this.f3550o = bArr;
    }

    public final int g(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.k) {
                int i7 = this.f3547l;
                return (iPosition / i7) * i7;
            }
        }
        return byteBuffer.limit();
    }

    public final void h(byte[] bArr, int i7) {
        f(i7).put(bArr, 0, i7).flip();
        if (i7 > 0) {
            this.f3554s = true;
        }
    }

    public final void i(ByteBuffer byteBuffer, byte[] bArr, int i7) {
        int iMin = Math.min(byteBuffer.remaining(), this.f3553r);
        int i9 = this.f3553r - iMin;
        System.arraycopy(bArr, i7 - i9, this.f3550o, 0, i9);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f3550o, i9, iMin);
    }

    @Override // H0.t, H0.InterfaceC0484e
    public final boolean isActive() {
        return this.f3548m;
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f3680g.hasRemaining()) {
            int i7 = this.f3551p;
            if (i7 == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f3549n.length));
                int iLimit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit2 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.k) {
                            int i9 = this.f3547l;
                            iPosition = ((iLimit2 / i9) * i9) + i9;
                            break;
                        }
                        iLimit2 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f3551p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    f(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.f3554s = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i7 == 1) {
                int iLimit3 = byteBuffer.limit();
                int iG = g(byteBuffer);
                int iPosition2 = iG - byteBuffer.position();
                byte[] bArr = this.f3549n;
                int length = bArr.length;
                int i10 = this.f3552q;
                int i11 = length - i10;
                if (iG >= iLimit3 || iPosition2 >= i11) {
                    int iMin = Math.min(iPosition2, i11);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.f3549n, this.f3552q, iMin);
                    int i12 = this.f3552q + iMin;
                    this.f3552q = i12;
                    byte[] bArr2 = this.f3549n;
                    if (i12 == bArr2.length) {
                        if (this.f3554s) {
                            h(bArr2, this.f3553r);
                            this.f3555t += (long) ((this.f3552q - (this.f3553r * 2)) / this.f3547l);
                        } else {
                            this.f3555t += (long) ((i12 - this.f3553r) / this.f3547l);
                        }
                        i(byteBuffer, this.f3549n, this.f3552q);
                        this.f3552q = 0;
                        this.f3551p = 2;
                    }
                    byteBuffer.limit(iLimit3);
                } else {
                    h(bArr, i10);
                    this.f3552q = 0;
                    this.f3551p = 0;
                }
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException();
                }
                int iLimit4 = byteBuffer.limit();
                int iG2 = g(byteBuffer);
                byteBuffer.limit(iG2);
                this.f3555t += (long) (byteBuffer.remaining() / this.f3547l);
                i(byteBuffer, this.f3550o, this.f3553r);
                if (iG2 < iLimit4) {
                    h(this.f3550o, this.f3553r);
                    this.f3551p = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }
}
