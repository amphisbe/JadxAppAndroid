package X2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8285a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8286b = 1073741824;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8287c;

    public a(InputStream inputStream) {
        this.f8287c = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f8285a) {
            case 0:
                return ((ByteBuffer) this.f8287c).remaining();
            default:
                return this.f8286b;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f8285a) {
            case 1:
                ((InputStream) this.f8287c).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i7) {
        switch (this.f8285a) {
            case 0:
                synchronized (this) {
                    this.f8286b = ((ByteBuffer) this.f8287c).position();
                }
                return;
            default:
                super.mark(i7);
                return;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.f8285a) {
            case 0:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f8285a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f8287c;
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer.get() & 255;
                }
                return -1;
            default:
                int i7 = ((InputStream) this.f8287c).read();
                if (i7 == -1) {
                    this.f8286b = 0;
                }
                return i7;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f8285a) {
            case 0:
                synchronized (this) {
                    int i7 = this.f8286b;
                    if (i7 == -1) {
                        throw new IOException("Cannot reset to unset mark position");
                    }
                    ((ByteBuffer) this.f8287c).position(i7);
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        switch (this.f8285a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f8287c;
                if (!byteBuffer.hasRemaining()) {
                    return -1L;
                }
                long jMin = Math.min(j, byteBuffer.remaining());
                byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
                return jMin;
            default:
                return ((InputStream) this.f8287c).skip(j);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f8287c = byteBuffer;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        switch (this.f8285a) {
            case 1:
                int i7 = ((InputStream) this.f8287c).read(bArr);
                if (i7 == -1) {
                    this.f8286b = 0;
                }
                return i7;
            default:
                return super.read(bArr);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        switch (this.f8285a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f8287c;
                if (!byteBuffer.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i9, byteBuffer.remaining());
                byteBuffer.get(bArr, i7, iMin);
                return iMin;
            default:
                int i10 = ((InputStream) this.f8287c).read(bArr, i7, i9);
                if (i10 == -1) {
                    this.f8286b = 0;
                }
                return i10;
        }
    }
}
