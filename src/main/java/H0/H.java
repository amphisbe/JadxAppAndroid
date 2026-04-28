package H0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class H extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3589i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f3591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3593o;

    @Override // H0.t
    public final C0482c b(C0482c c0482c) throws C0483d {
        if (c0482c.f3602c != 2) {
            throw new C0483d(c0482c);
        }
        this.k = true;
        return (this.f3589i == 0 && this.j == 0) ? C0482c.f3599e : c0482c;
    }

    @Override // H0.t
    public final void c() {
        if (this.k) {
            this.k = false;
            int i7 = this.j;
            int i9 = this.f3675b.f3603d;
            this.f3591m = new byte[i7 * i9];
            this.f3590l = this.f3589i * i9;
        }
        this.f3592n = 0;
    }

    @Override // H0.t
    public final void d() {
        if (this.k) {
            int i7 = this.f3592n;
            if (i7 > 0) {
                this.f3593o += (long) (i7 / this.f3675b.f3603d);
            }
            this.f3592n = 0;
        }
    }

    @Override // H0.t
    public final void e() {
        this.f3591m = A0.A.f12f;
    }

    @Override // H0.t, H0.InterfaceC0484e
    public final ByteBuffer getOutput() {
        int i7;
        if (super.isEnded() && (i7 = this.f3592n) > 0) {
            f(i7).put(this.f3591m, 0, this.f3592n).flip();
            this.f3592n = 0;
        }
        return super.getOutput();
    }

    @Override // H0.t, H0.InterfaceC0484e
    public final boolean isEnded() {
        return super.isEnded() && this.f3592n == 0;
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i7 = iLimit - iPosition;
        if (i7 == 0) {
            return;
        }
        int iMin = Math.min(i7, this.f3590l);
        this.f3593o += (long) (iMin / this.f3675b.f3603d);
        this.f3590l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f3590l > 0) {
            return;
        }
        int i9 = i7 - iMin;
        int length = (this.f3592n + i9) - this.f3591m.length;
        ByteBuffer byteBufferF = f(length);
        int iJ = A0.A.j(length, 0, this.f3592n);
        byteBufferF.put(this.f3591m, 0, iJ);
        int iJ2 = A0.A.j(length - iJ, 0, i9);
        byteBuffer.limit(byteBuffer.position() + iJ2);
        byteBufferF.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i10 = i9 - iJ2;
        int i11 = this.f3592n - iJ;
        this.f3592n = i11;
        byte[] bArr = this.f3591m;
        System.arraycopy(bArr, iJ, bArr, 0, i11);
        byteBuffer.get(this.f3591m, this.f3592n, i10);
        this.f3592n += i10;
        byteBufferF.flip();
    }
}
