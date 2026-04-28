package Ja;

import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: Ja.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0494a extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4536a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4537b;

    public C0494a(X2.e eVar) {
        super(eVar);
        this.f4537b = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.f4536a) {
            case 0:
                return Math.min(super.available(), this.f4537b);
            default:
                int i7 = this.f4537b;
                return i7 == Integer.MIN_VALUE ? super.available() : Math.min(i7, super.available());
        }
    }

    public long f(long j) {
        int i7 = this.f4537b;
        if (i7 == 0) {
            return -1L;
        }
        return (i7 == Integer.MIN_VALUE || j <= ((long) i7)) ? j : i7;
    }

    public void h(long j) {
        int i7 = this.f4537b;
        if (i7 == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f4537b = (int) (((long) i7) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i7) {
        switch (this.f4536a) {
            case 1:
                synchronized (this) {
                    super.mark(i7);
                    this.f4537b = i7;
                }
                return;
            default:
                super.mark(i7);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.f4536a) {
            case 0:
                if (this.f4537b <= 0) {
                    return -1;
                }
                int i7 = super.read();
                if (i7 < 0) {
                    return i7;
                }
                this.f4537b--;
                return i7;
            default:
                if (f(1L) == -1) {
                    return -1;
                }
                int i9 = super.read();
                h(1L);
                return i9;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f4536a) {
            case 1:
                synchronized (this) {
                    super.reset();
                    this.f4537b = Integer.MIN_VALUE;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        switch (this.f4536a) {
            case 0:
                long jSkip = super.skip(Math.min(j, this.f4537b));
                if (jSkip >= 0) {
                    this.f4537b = (int) (((long) this.f4537b) - jSkip);
                }
                return jSkip;
            default:
                long jF = f(j);
                if (jF == -1) {
                    return 0L;
                }
                long jSkip2 = super.skip(jF);
                h(jSkip2);
                return jSkip2;
        }
    }

    public C0494a(ByteArrayInputStream byteArrayInputStream, int i7) {
        super(byteArrayInputStream);
        this.f4537b = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        switch (this.f4536a) {
            case 0:
                int i10 = this.f4537b;
                if (i10 <= 0) {
                    return -1;
                }
                int i11 = super.read(bArr, i7, Math.min(i9, i10));
                if (i11 < 0) {
                    return i11;
                }
                this.f4537b -= i11;
                return i11;
            default:
                int iF = (int) f(i9);
                if (iF == -1) {
                    return -1;
                }
                int i12 = super.read(bArr, i7, iF);
                h(i12);
                return i12;
        }
    }
}
