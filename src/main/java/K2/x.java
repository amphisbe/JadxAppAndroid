package K2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class x extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f4675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E2.f f4680f;

    public x(InputStream inputStream, E2.f fVar) {
        super(inputStream);
        this.f4678d = -1;
        this.f4680f = fVar;
        this.f4675a = (byte[]) fVar.c(byte[].class, 65536);
    }

    public static void d() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i7 = this.f4678d;
        if (i7 != -1) {
            int i9 = this.f4679e - i7;
            int i10 = this.f4677c;
            if (i9 < i10) {
                if (i7 == 0 && i10 > bArr.length && this.f4676b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i10) {
                        i10 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f4680f.c(byte[].class, i10);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f4675a = bArr2;
                    this.f4680f.g(bArr);
                    bArr = bArr2;
                } else if (i7 > 0) {
                    System.arraycopy(bArr, i7, bArr, 0, bArr.length - i7);
                }
                int i11 = this.f4679e - this.f4678d;
                this.f4679e = i11;
                this.f4678d = 0;
                this.f4676b = 0;
                int i12 = inputStream.read(bArr, i11, bArr.length - i11);
                int i13 = this.f4679e;
                if (i12 > 0) {
                    i13 += i12;
                }
                this.f4676b = i13;
                return i12;
            }
        }
        int i14 = inputStream.read(bArr);
        if (i14 > 0) {
            this.f4678d = -1;
            this.f4679e = 0;
            this.f4676b = i14;
        }
        return i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f4675a == null || inputStream == null) {
            d();
            throw null;
        }
        return (this.f4676b - this.f4679e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f4675a != null) {
            this.f4680f.g(this.f4675a);
            this.f4675a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i7) {
        this.f4677c = Math.max(this.f4677c, i7);
        this.f4678d = this.f4679e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f4675a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            d();
            throw null;
        }
        if (this.f4679e >= this.f4676b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f4675a && (bArr = this.f4675a) == null) {
            d();
            throw null;
        }
        int i7 = this.f4676b;
        int i9 = this.f4679e;
        if (i7 - i9 <= 0) {
            return -1;
        }
        this.f4679e = i9 + 1;
        return bArr[i9] & 255;
    }

    public final synchronized void release() {
        if (this.f4675a != null) {
            this.f4680f.g(this.f4675a);
            this.f4675a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f4675a == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.f4678d;
        if (-1 == i7) {
            throw new w("Mark has been invalidated, pos: " + this.f4679e + " markLimit: " + this.f4677c);
        }
        this.f4679e = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f4675a;
        if (bArr == null) {
            d();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            d();
            throw null;
        }
        int i7 = this.f4676b;
        int i9 = this.f4679e;
        if (i7 - i9 >= j) {
            this.f4679e = (int) (((long) i9) + j);
            return j;
        }
        long j9 = ((long) i7) - ((long) i9);
        this.f4679e = i7;
        if (this.f4678d == -1 || j > this.f4677c) {
            long jSkip = inputStream.skip(j - j9);
            if (jSkip > 0) {
                this.f4678d = -1;
            }
            return j9 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j9;
        }
        int i10 = this.f4676b;
        int i11 = this.f4679e;
        if (i10 - i11 >= j - j9) {
            this.f4679e = (int) ((((long) i11) + j) - j9);
            return j;
        }
        long j10 = (j9 + ((long) i10)) - ((long) i11);
        this.f4679e = i10;
        return j10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i7, int i9) {
        int i10;
        int i11;
        byte[] bArr2 = this.f4675a;
        if (bArr2 == null) {
            d();
            throw null;
        }
        if (i9 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i12 = this.f4679e;
            int i13 = this.f4676b;
            if (i12 < i13) {
                int i14 = i13 - i12;
                if (i14 >= i9) {
                    i14 = i9;
                }
                System.arraycopy(bArr2, i12, bArr, i7, i14);
                this.f4679e += i14;
                if (i14 == i9 || inputStream.available() == 0) {
                    return i14;
                }
                i7 += i14;
                i10 = i9 - i14;
            } else {
                i10 = i9;
            }
            while (true) {
                if (this.f4678d == -1 && i10 >= bArr2.length) {
                    i11 = inputStream.read(bArr, i7, i10);
                    if (i11 == -1) {
                        return i10 != i9 ? i9 - i10 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i10 != i9 ? i9 - i10 : -1;
                    }
                    if (bArr2 != this.f4675a && (bArr2 = this.f4675a) == null) {
                        d();
                        throw null;
                    }
                    int i15 = this.f4676b;
                    int i16 = this.f4679e;
                    i11 = i15 - i16;
                    if (i11 >= i10) {
                        i11 = i10;
                    }
                    System.arraycopy(bArr2, i16, bArr, i7, i11);
                    this.f4679e += i11;
                }
                i10 -= i11;
                if (i10 == 0) {
                    return i9;
                }
                if (inputStream.available() == 0) {
                    return i9 - i10;
                }
                i7 += i11;
            }
        } else {
            d();
            throw null;
        }
    }
}
