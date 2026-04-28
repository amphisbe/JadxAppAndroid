package H0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class B extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3534i = Float.floatToIntBits(Float.NaN);

    @Override // H0.t
    public final C0482c b(C0482c c0482c) throws C0483d {
        int i7 = c0482c.f3602c;
        if (i7 == 536870912 || i7 == 805306368 || i7 == 4) {
            return i7 != 4 ? new C0482c(c0482c.f3600a, c0482c.f3601b, 4) : C0482c.f3599e;
        }
        throw new C0483d(c0482c);
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferF;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i7 = iLimit - iPosition;
        int i9 = this.f3675b.f3602c;
        int i10 = f3534i;
        if (i9 == 536870912) {
            byteBufferF = f((i7 / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits == i10) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBufferF.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else {
            if (i9 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferF = f(i7);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == i10) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBufferF.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferF.flip();
    }
}
