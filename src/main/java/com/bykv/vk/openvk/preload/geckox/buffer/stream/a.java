package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.buffer.a f16997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16998b;

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a aVar) {
        this.f16997a = aVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jB = this.f16997a.b() - this.f16997a.c();
        if (jB > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jB;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i7) {
        this.f16998b = i7;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return this.f16997a.b(bArr);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f16997a.b(this.f16998b);
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        return this.f16997a.a(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        return this.f16997a.b(bArr, i7, i9);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f16997a.d();
    }
}
