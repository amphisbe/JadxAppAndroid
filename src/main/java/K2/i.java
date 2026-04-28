package K2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l, B2.f, com.bumptech.glide.load.data.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f4641a;

    public i() {
        this.f4641a = ByteBuffer.allocate(8);
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
    }

    @Override // B2.f
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l9 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.f4641a) {
            this.f4641a.position(0);
            messageDigest.update(this.f4641a.putLong(l9.longValue()).array());
        }
    }

    @Override // K2.l
    public int c() {
        return (h() << 8) | h();
    }

    @Override // com.bumptech.glide.load.data.g
    public Object d() {
        ByteBuffer byteBuffer = this.f4641a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // K2.l
    public short h() throws k {
        ByteBuffer byteBuffer = this.f4641a;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new k();
    }

    @Override // K2.l
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f4641a;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public i(ByteBuffer byteBuffer, int i7) {
        switch (i7) {
            case 2:
                this.f4641a = byteBuffer;
                break;
            default:
                this.f4641a = byteBuffer;
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                break;
        }
    }
}
