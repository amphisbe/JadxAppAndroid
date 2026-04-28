package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class i extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f16625c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16626d = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f16627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16628b;

    public i(InputStream inputStream, int i7) {
        super(inputStream);
        if (i7 < -1 || i7 > 8) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Cannot add invalid orientation: "));
        }
        this.f16627a = (byte) i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int i7;
        int i9 = this.f16628b;
        int i10 = (i9 < 2 || i9 > (i7 = f16626d)) ? super.read() : i9 == i7 ? this.f16627a : f16625c[i9 - 2] & 255;
        if (i10 != -1) {
            this.f16628b++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f16628b = (int) (((long) this.f16628b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10;
        int i11 = this.f16628b;
        int i12 = f16626d;
        if (i11 > i12) {
            i10 = super.read(bArr, i7, i9);
        } else if (i11 == i12) {
            bArr[i7] = this.f16627a;
            i10 = 1;
        } else if (i11 < 2) {
            i10 = super.read(bArr, i7, 2 - i11);
        } else {
            int iMin = Math.min(i12 - i11, i9);
            System.arraycopy(f16625c, this.f16628b - 2, bArr, i7, iMin);
            i10 = iMin;
        }
        if (i10 > 0) {
            this.f16628b += i10;
        }
        return i10;
    }
}
