package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class c implements com.bykv.vk.openvk.preload.geckox.buffer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f16994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f16995d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f16996e;

    public c(long j, File file) throws IOException {
        this.f16992a = j;
        this.f16996e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f16994c = randomAccessFile;
            randomAccessFile.setLength(j);
        } catch (Exception e2) {
            CloseableUtils.close(this.f16994c);
            throw new IOException("create raf swap failed! path: " + file.getAbsolutePath() + " caused by: " + e2.getMessage(), e2);
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.f16995d.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() {
        return this.f16992a;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.f16995d.get()) {
            throw new IOException("released!");
        }
        return this.f16993b;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] bArr = new byte[1];
        if (b(bArr) == 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.f16995d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f16994c);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.f16996e;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e A[PHI: r0
  0x000e: PHI (r0v5 long) = (r0v2 long), (r0v3 long) binds: [B:5:0x000c, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r4) throws java.io.IOException {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f16995d
            boolean r0 = r0.get()
            if (r0 != 0) goto L1f
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L10
        Le:
            r4 = r0
            goto L17
        L10:
            long r0 = r3.f16992a
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L17
            goto Le
        L17:
            r3.f16993b = r4
            java.io.RandomAccessFile r0 = r3.f16994c
            r0.seek(r4)
            return
        L1f:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "released!"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.buffer.a.c.b(long):void");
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
        int iSkipBytes;
        if (this.f16995d.get()) {
            throw new IOException("released!");
        }
        int i7 = (int) j;
        if (i7 == j) {
            iSkipBytes = this.f16994c.skipBytes(i7);
            this.f16993b = this.f16994c.getFilePointer();
        } else {
            throw new IOException("too large:".concat(String.valueOf(j)));
        }
        return iSkipBytes;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr) throws IOException {
        return b(bArr, 0, bArr.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.f16995d.get()) {
            if (bArr == null || i9 <= 0 || i7 < 0 || i7 >= bArr.length) {
                return 0;
            }
            if (i7 + i9 > bArr.length) {
                i9 = bArr.length - i7;
            }
            synchronized (this) {
                try {
                    long j = this.f16993b;
                    long j9 = this.f16992a;
                    if (j == j9) {
                        return -1;
                    }
                    if (((long) i9) + j > j9) {
                        i9 = (int) (j9 - j);
                    }
                    int i10 = this.f16994c.read(bArr, i7, i9);
                    if (i10 == -1) {
                        return -1;
                    }
                    this.f16993b += (long) i10;
                    return i10;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.f16995d.get()) {
            if (bArr == null || bArr.length == 0 || i9 <= 0 || i7 < 0 || i7 >= bArr.length) {
                return 0;
            }
            if (i7 + i9 > bArr.length) {
                i9 = bArr.length - i7;
            }
            synchronized (this) {
                try {
                    long j = this.f16993b;
                    long j9 = this.f16992a;
                    if (j == j9) {
                        return 0;
                    }
                    if (((long) i9) + j > j9) {
                        i9 = (int) (j9 - j);
                    }
                    this.f16994c.write(bArr, i7, i9);
                    this.f16993b += (long) i9;
                    return i9;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IOException("released!");
    }
}
