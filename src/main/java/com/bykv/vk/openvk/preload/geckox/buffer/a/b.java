package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class b implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f16989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f16990b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f16991c;

    public b(File file) throws IOException {
        this.f16991c = file;
        file.getParentFile().mkdirs();
        try {
            this.f16989a = new RandomAccessFile(file, "rw");
        } catch (Exception e2) {
            CloseableUtils.close(this.f16989a);
            throw new IOException("create raf mSwap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f16990b.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() throws IOException {
        return this.f16989a.length();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f16990b.get()) {
            throw new IOException("released!");
        }
        return this.f16989a.getFilePointer();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) <= 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f16990b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f16989a);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f16991c;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long j) throws IOException {
        if (this.f16990b.get()) {
            throw new IOException("released!");
        }
        if (j < 0) {
            j = 0;
        }
        this.f16989a.seek(j);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(int i7) throws IOException {
        a(new byte[]{(byte) i7});
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final synchronized long a(long j) throws IOException {
        if (this.f16990b.get()) {
            throw new IOException("released!");
        }
        if (((int) j) == j) {
        } else {
            throw new IOException("too large:".concat(String.valueOf(j)));
        }
        return this.f16989a.skipBytes(r0);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr) throws IOException {
        return b(bArr, 0, bArr.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr, int i7, int i9) throws IOException {
        int i10;
        if (!this.f16990b.get()) {
            if (bArr == null || i9 <= 0 || i7 < 0 || i7 >= bArr.length) {
                return 0;
            }
            if (i7 + i9 > bArr.length) {
                i9 = bArr.length - i7;
            }
            synchronized (this) {
                i10 = this.f16989a.read(bArr, i7, i9);
            }
            return i10;
        }
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.f16990b.get()) {
            if (bArr == null || bArr.length == 0 || i9 <= 0 || i7 < 0 || i7 >= bArr.length) {
                return 0;
            }
            if (i7 + i9 > bArr.length) {
                i9 = bArr.length - i7;
            }
            synchronized (this) {
                this.f16989a.write(bArr, i7, i9);
            }
            return i9;
        }
        throw new IOException("released!");
    }
}
