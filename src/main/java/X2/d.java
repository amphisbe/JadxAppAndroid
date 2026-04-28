package X2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8290b;

    public d(InputStream inputStream, long j) {
        super(inputStream);
        this.f8289a = j;
    }

    public final void a(int i7) throws IOException {
        if (i7 >= 0) {
            this.f8290b += i7;
            return;
        }
        long j = this.f8290b;
        long j9 = this.f8289a;
        if (j9 - j <= 0) {
            return;
        }
        StringBuilder sbR = AbstractC3879d.r(j9, "Failed to read all expected data, expected: ", ", but read: ");
        sbR.append(this.f8290b);
        throw new IOException(sbR.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f8289a - ((long) this.f8290b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i7;
        i7 = super.read();
        a(i7 >= 0 ? 1 : -1);
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i7, int i9) {
        int i10;
        i10 = super.read(bArr, i7, i9);
        a(i10);
        return i10;
    }
}
