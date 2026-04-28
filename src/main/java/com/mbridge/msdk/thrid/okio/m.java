package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28756a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f28757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f28758c;

    public m(r rVar) {
        if (rVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.f28757b = rVar;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this.f28756a;
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public t b() {
        return this.f28757b.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f28758c) {
            return;
        }
        try {
            c cVar = this.f28756a;
            long j = cVar.f28732b;
            if (j > 0) {
                this.f28757b.a(cVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f28757b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f28758c = true;
        if (th != null) {
            u.a(th);
        }
    }

    public d d() throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        long jM = this.f28756a.m();
        if (jM > 0) {
            this.f28757b.a(this.f28756a, jM);
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.f28756a;
        long j = cVar.f28732b;
        if (j > 0) {
            this.f28757b.a(cVar, j);
        }
        this.f28757b.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f28758c;
    }

    public String toString() {
        return "buffer(" + this.f28757b + ")";
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] bArr) throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        this.f28756a.write(bArr);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeByte(int i7) throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        this.f28756a.writeByte(i7);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeInt(int i7) throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        this.f28756a.writeInt(i7);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeShort(int i7) throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        this.f28756a.writeShort(i7);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c cVar, long j) throws IOException {
        if (this.f28758c) {
            throw new IllegalStateException("closed");
        }
        this.f28756a.a(cVar, j);
        d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.f28758c) {
            this.f28756a.write(bArr, i7, i9);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(String str) throws IOException {
        if (!this.f28758c) {
            this.f28756a.a(str);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f28758c) {
            int iWrite = this.f28756a.write(byteBuffer);
            d();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(long j) throws IOException {
        if (!this.f28758c) {
            this.f28756a.a(j);
            return d();
        }
        throw new IllegalStateException("closed");
    }
}
