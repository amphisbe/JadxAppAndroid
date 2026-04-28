package E0;

import C1.w;
import java.nio.ByteBuffer;
import y0.AbstractC4638A;

/* JADX INFO: loaded from: classes.dex */
public class f extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f2058c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f2059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f2062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2063h;

    static {
        AbstractC4638A.a("media3.decoder");
    }

    public f(int i7) {
        this.f2063h = i7;
    }

    public void o() {
        this.f827b = 0;
        ByteBuffer byteBuffer = this.f2059d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f2062g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f2060e = false;
    }

    public final ByteBuffer p(int i7) {
        int i9 = this.f2063h;
        if (i9 == 1) {
            return ByteBuffer.allocate(i7);
        }
        if (i9 == 2) {
            return ByteBuffer.allocateDirect(i7);
        }
        ByteBuffer byteBuffer = this.f2059d;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        StringBuilder sb2 = new StringBuilder(44);
        sb2.append("Buffer too small (");
        sb2.append(iCapacity);
        sb2.append(" < ");
        sb2.append(i7);
        sb2.append(")");
        throw new e(sb2.toString());
    }

    public final void q(int i7) {
        ByteBuffer byteBuffer = this.f2059d;
        if (byteBuffer == null) {
            this.f2059d = p(i7);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i9 = i7 + iPosition;
        if (iCapacity >= i9) {
            this.f2059d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferP = p(i9);
        byteBufferP.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferP.put(byteBuffer);
        }
        this.f2059d = byteBufferP;
    }

    public final void r() {
        ByteBuffer byteBuffer = this.f2059d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f2062g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
