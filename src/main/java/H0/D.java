package H0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class D extends t {
    @Override // H0.t
    public final C0482c b(C0482c c0482c) throws C0483d {
        int i7 = c0482c.f3602c;
        if (i7 == 3 || i7 == 2 || i7 == 268435456 || i7 == 536870912 || i7 == 805306368 || i7 == 4) {
            return i7 != 2 ? new C0482c(c0482c.f3600a, c0482c.f3601b, 2) : C0482c.f3599e;
        }
        throw new C0483d(c0482c);
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i7 = iLimit - iPosition;
        int i9 = this.f3675b.f3602c;
        if (i9 == 3) {
            i7 *= 2;
        } else if (i9 == 4) {
            i7 /= 2;
        } else if (i9 != 268435456) {
            if (i9 != 536870912) {
                if (i9 != 805306368) {
                    throw new IllegalStateException();
                }
                i7 /= 2;
            } else {
                i7 /= 3;
                i7 *= 2;
            }
        }
        ByteBuffer byteBufferF = f(i7);
        int i10 = this.f3675b.f3602c;
        if (i10 == 3) {
            while (iPosition < iLimit) {
                byteBufferF.put((byte) 0);
                byteBufferF.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i10 == 4) {
            while (iPosition < iLimit) {
                short sI = (short) (A0.A.i(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferF.put((byte) (sI & 255));
                byteBufferF.put((byte) ((sI >> 8) & 255));
                iPosition += 4;
            }
        } else if (i10 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferF.put(byteBuffer.get(iPosition + 1));
                byteBufferF.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i10 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferF.put(byteBuffer.get(iPosition + 1));
                byteBufferF.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i10 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferF.put(byteBuffer.get(iPosition + 2));
                byteBufferF.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferF.flip();
    }
}
