package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.http2.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class j implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f28513g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.d f28514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.c f28516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f28517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final d.b f28519f;

    public j(com.mbridge.msdk.thrid.okio.d dVar, boolean z3) {
        this.f28514a = dVar;
        this.f28515b = z3;
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        this.f28516c = cVar;
        this.f28519f = new d.b(cVar);
        this.f28517d = 16384;
    }

    public synchronized void a(m mVar) throws IOException {
        try {
            if (this.f28518e) {
                throw new IOException("closed");
            }
            this.f28517d = mVar.c(this.f28517d);
            if (mVar.b() != -1) {
                this.f28519f.b(mVar.b());
            }
            a(0, 0, (byte) 4, (byte) 1);
            this.f28514a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(m mVar) throws IOException {
        try {
            if (this.f28518e) {
                throw new IOException("closed");
            }
            int i7 = 0;
            a(0, mVar.d() * 6, (byte) 4, (byte) 0);
            while (i7 < 10) {
                if (mVar.d(i7)) {
                    this.f28514a.writeShort(i7 == 4 ? 3 : i7 == 7 ? 4 : i7);
                    this.f28514a.writeInt(mVar.a(i7));
                }
                i7++;
            }
            this.f28514a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f28518e = true;
        this.f28514a.close();
    }

    public synchronized void d() throws IOException {
        try {
            if (this.f28518e) {
                throw new IOException("closed");
            }
            if (this.f28515b) {
                Logger logger = f28513g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a(">> CONNECTION %s", e.f28397a.b()));
                }
                this.f28514a.write(e.f28397a.g());
                this.f28514a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (this.f28518e) {
            throw new IOException("closed");
        }
        this.f28514a.flush();
    }

    public int h() {
        return this.f28517d;
    }

    public synchronized void a(int i7, int i9, List<c> list) throws IOException {
        if (!this.f28518e) {
            this.f28519f.a(list);
            long size = this.f28516c.size();
            int iMin = (int) Math.min(this.f28517d - 4, size);
            long j = iMin;
            a(i7, iMin + 4, (byte) 5, size == j ? (byte) 4 : (byte) 0);
            this.f28514a.writeInt(i9 & Integer.MAX_VALUE);
            this.f28514a.a(this.f28516c, j);
            if (size > j) {
                b(i7, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void b(int i7, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.f28517d, j);
            long j9 = iMin;
            j -= j9;
            a(i7, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f28514a.a(this.f28516c, j9);
        }
    }

    public synchronized void a(boolean z3, int i7, int i9, List<c> list) throws IOException {
        if (!this.f28518e) {
            a(z3, i7, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i7, b bVar) throws IOException {
        if (!this.f28518e) {
            if (bVar.f28368a != -1) {
                a(i7, 4, (byte) 3, (byte) 0);
                this.f28514a.writeInt(bVar.f28368a);
                this.f28514a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z3, int i7, com.mbridge.msdk.thrid.okio.c cVar, int i9) throws IOException {
        if (!this.f28518e) {
            a(i7, z3 ? (byte) 1 : (byte) 0, cVar, i9);
        } else {
            throw new IOException("closed");
        }
    }

    public void a(int i7, byte b8, com.mbridge.msdk.thrid.okio.c cVar, int i9) throws IOException {
        a(i7, i9, (byte) 0, b8);
        if (i9 > 0) {
            this.f28514a.a(cVar, i9);
        }
    }

    public synchronized void a(boolean z3, int i7, int i9) throws IOException {
        if (!this.f28518e) {
            a(0, 8, (byte) 6, z3 ? (byte) 1 : (byte) 0);
            this.f28514a.writeInt(i7);
            this.f28514a.writeInt(i9);
            this.f28514a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i7, b bVar, byte[] bArr) throws IOException {
        try {
            if (!this.f28518e) {
                if (bVar.f28368a != -1) {
                    a(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.f28514a.writeInt(i7);
                    this.f28514a.writeInt(bVar.f28368a);
                    if (bArr.length > 0) {
                        this.f28514a.write(bArr);
                    }
                    this.f28514a.flush();
                } else {
                    throw e.a("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(int i7, long j) throws IOException {
        if (this.f28518e) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            a(i7, 4, (byte) 8, (byte) 0);
            this.f28514a.writeInt((int) j);
            this.f28514a.flush();
        } else {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
    }

    public void a(int i7, int i9, byte b8, byte b10) throws IOException {
        Logger logger = f28513g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i7, i9, b8, b10));
        }
        int i10 = this.f28517d;
        if (i9 > i10) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i10), Integer.valueOf(i9));
        }
        if ((Integer.MIN_VALUE & i7) == 0) {
            a(this.f28514a, i9);
            this.f28514a.writeByte(b8 & 255);
            this.f28514a.writeByte(b10 & 255);
            this.f28514a.writeInt(i7 & Integer.MAX_VALUE);
            return;
        }
        throw e.a("reserved bit set: %s", Integer.valueOf(i7));
    }

    private static void a(com.mbridge.msdk.thrid.okio.d dVar, int i7) throws IOException {
        dVar.writeByte((i7 >>> 16) & 255);
        dVar.writeByte((i7 >>> 8) & 255);
        dVar.writeByte(i7 & 255);
    }

    public void a(boolean z3, int i7, List<c> list) throws IOException {
        if (!this.f28518e) {
            this.f28519f.a(list);
            long size = this.f28516c.size();
            int iMin = (int) Math.min(this.f28517d, size);
            long j = iMin;
            byte b8 = size == j ? (byte) 4 : (byte) 0;
            if (z3) {
                b8 = (byte) (b8 | 1);
            }
            a(i7, iMin, (byte) 1, b8);
            this.f28514a.a(this.f28516c, j);
            if (size > j) {
                b(i7, size - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
