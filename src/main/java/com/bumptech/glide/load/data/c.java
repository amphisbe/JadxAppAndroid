package com.bumptech.glide.load.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f16618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f16619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E2.f f16620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16621d;

    public c(FileOutputStream fileOutputStream, E2.f fVar) {
        this.f16618a = fileOutputStream;
        this.f16620c = fVar;
        this.f16619b = (byte[]) fVar.c(byte[].class, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f16618a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f16619b;
            if (bArr != null) {
                this.f16620c.g(bArr);
                this.f16619b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i7 = this.f16621d;
        FileOutputStream fileOutputStream = this.f16618a;
        if (i7 > 0) {
            fileOutputStream.write(this.f16619b, 0, i7);
            this.f16621d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        byte[] bArr = this.f16619b;
        int i9 = this.f16621d;
        int i10 = i9 + 1;
        this.f16621d = i10;
        bArr[i9] = (byte) i7;
        if (i10 != bArr.length || i10 <= 0) {
            return;
        }
        this.f16618a.write(bArr, 0, i10);
        this.f16621d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        do {
            int i11 = i9 - i10;
            int i12 = i7 + i10;
            int i13 = this.f16621d;
            FileOutputStream fileOutputStream = this.f16618a;
            if (i13 == 0 && i11 >= this.f16619b.length) {
                fileOutputStream.write(bArr, i12, i11);
                return;
            }
            int iMin = Math.min(i11, this.f16619b.length - i13);
            System.arraycopy(bArr, i12, this.f16619b, this.f16621d, iMin);
            int i14 = this.f16621d + iMin;
            this.f16621d = i14;
            i10 += iMin;
            byte[] bArr2 = this.f16619b;
            if (i14 == bArr2.length && i14 > 0) {
                fileOutputStream.write(bArr2, 0, i14);
                this.f16621d = 0;
            }
        } while (i10 < i9);
    }
}
