package com.kwai.network.a;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class fb extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f22069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22070b;

    public fb(InputStream inputStream, int i7) {
        this.f22069a = inputStream;
        this.f22070b = i7;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f22070b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f22069a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.f22069a.mark(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f22069a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f22069a.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f22069a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return this.f22069a.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f22069a.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i9) {
        return this.f22069a.read(bArr, i7, i9);
    }
}
