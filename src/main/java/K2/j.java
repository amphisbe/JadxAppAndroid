package K2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class j implements B2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f4642a;

    public j() {
        this.f4642a = ByteBuffer.allocate(4);
    }

    public short a(int i7) {
        ByteBuffer byteBuffer = this.f4642a;
        if (byteBuffer.remaining() - i7 >= 2) {
            return byteBuffer.getShort(i7);
        }
        return (short) -1;
    }

    @Override // B2.f
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.f4642a) {
            this.f4642a.position(0);
            messageDigest.update(this.f4642a.putInt(num.intValue()).array());
        }
    }

    public j(byte[] bArr, int i7) {
        this.f4642a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i7);
    }
}
