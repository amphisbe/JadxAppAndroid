package H0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class u extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3682i;
    public int[] j;

    @Override // H0.t
    public final C0482c b(C0482c c0482c) throws C0483d {
        int[] iArr = this.f3682i;
        if (iArr == null) {
            return C0482c.f3599e;
        }
        if (c0482c.f3602c != 2) {
            throw new C0483d(c0482c);
        }
        int length = iArr.length;
        int i7 = c0482c.f3601b;
        boolean z3 = i7 != length;
        int i9 = 0;
        while (i9 < iArr.length) {
            int i10 = iArr[i9];
            if (i10 >= i7) {
                throw new C0483d(c0482c);
            }
            z3 |= i10 != i9;
            i9++;
        }
        return z3 ? new C0482c(c0482c.f3600a, iArr.length, 2) : C0482c.f3599e;
    }

    @Override // H0.t
    public final void c() {
        this.j = this.f3682i;
    }

    @Override // H0.t
    public final void e() {
        this.j = null;
        this.f3682i = null;
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferF = f(((iLimit - iPosition) / this.f3675b.f3603d) * this.f3676c.f3603d);
        while (iPosition < iLimit) {
            for (int i7 : iArr) {
                byteBufferF.putShort(byteBuffer.getShort((i7 * 2) + iPosition));
            }
            iPosition += this.f3675b.f3603d;
        }
        byteBuffer.position(iLimit);
        byteBufferF.flip();
    }
}
