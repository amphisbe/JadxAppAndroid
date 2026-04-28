package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
final class n implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28759a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f28760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f28761c;

    public n(s sVar) {
        if (sVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f28760b = sVar;
    }

    @Override // com.mbridge.msdk.thrid.okio.e, com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this.f28759a;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
        }
        if (this.f28761c) {
            throw new IllegalStateException("closed");
        }
        c cVar2 = this.f28759a;
        if (cVar2.f28732b == 0 && this.f28760b.b(cVar2, 8192L) == -1) {
            return -1L;
        }
        return this.f28759a.b(cVar, Math.min(j, this.f28759a.f28732b));
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte[] c(long j) throws IOException {
        e(j);
        return this.f28759a.c(j);
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f28761c) {
            return;
        }
        this.f28761c = true;
        this.f28760b.close();
        this.f28759a.k();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String d(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "limit < 0: "));
        }
        long j9 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j9);
        if (jA != -1) {
            return this.f28759a.h(jA);
        }
        if (j9 < Long.MAX_VALUE && f(j9) && this.f28759a.f(j9 - 1) == 13 && f(1 + j9) && this.f28759a.f(j9) == 10) {
            return this.f28759a.h(j9);
        }
        c cVar = new c();
        c cVar2 = this.f28759a;
        cVar2.a(cVar, 0L, Math.min(32L, cVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f28759a.size(), j) + " content=" + cVar.o().b() + (char) 8230);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void e(long j) throws IOException {
        if (!f(j)) {
            throw new EOFException();
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean f() throws IOException {
        if (this.f28761c) {
            throw new IllegalStateException("closed");
        }
        return this.f28759a.f() && this.f28760b.b(this.f28759a, 8192L) == -1;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short g() throws IOException {
        e(2L);
        return this.f28759a.g();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long i() throws IOException {
        byte bF;
        e(1L);
        int i7 = 0;
        while (true) {
            int i9 = i7 + 1;
            if (!f(i9)) {
                break;
            }
            bF = this.f28759a.f(i7);
            if ((bF < 48 || bF > 57) && ((bF < 97 || bF > 102) && (bF < 65 || bF > 70))) {
                break;
            }
            i7 = i9;
        }
        if (i7 == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bF)));
        }
        return this.f28759a.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f28761c;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public InputStream j() {
        return new a();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.f28759a;
        if (cVar.f28732b == 0 && this.f28760b.b(cVar, 8192L) == -1) {
            return -1;
        }
        return this.f28759a.read(byteBuffer);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte readByte() throws IOException {
        e(1L);
        return this.f28759a.readByte();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            e(bArr.length);
            this.f28759a.readFully(bArr);
        } catch (EOFException e2) {
            int i7 = 0;
            while (true) {
                c cVar = this.f28759a;
                long j = cVar.f28732b;
                if (j <= 0) {
                    throw e2;
                }
                int i9 = cVar.read(bArr, i7, (int) j);
                if (i9 == -1) {
                    throw new AssertionError();
                }
                i7 += i9;
            }
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int readInt() throws IOException {
        e(4L);
        return this.f28759a.readInt();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short readShort() throws IOException {
        e(2L);
        return this.f28759a.readShort();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void skip(long j) throws IOException {
        if (this.f28761c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            c cVar = this.f28759a;
            if (cVar.f28732b == 0 && this.f28760b.b(cVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f28759a.size());
            this.f28759a.skip(jMin);
            j -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.f28760b + ")";
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long a(byte b8) throws IOException {
        return a(b8, 0L, Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int e() throws IOException {
        e(4L);
        return this.f28759a.e();
    }

    public long a(byte b8, long j, long j9) throws IOException {
        if (this.f28761c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j9 < j) {
            StringBuilder sbR = AbstractC3879d.r(j, "fromIndex=", " toIndex=");
            sbR.append(j9);
            throw new IllegalArgumentException(sbR.toString());
        }
        while (j < j9) {
            long jA = this.f28759a.a(b8, j, j9);
            if (jA != -1) {
                return jA;
            }
            c cVar = this.f28759a;
            long j10 = cVar.f28732b;
            if (j10 >= j9 || this.f28760b.b(cVar, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j10);
        }
        return -1L;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String c() throws IOException {
        return d(Long.MAX_VALUE);
    }

    public boolean f(long j) throws IOException {
        c cVar;
        if (j >= 0) {
            if (this.f28761c) {
                throw new IllegalStateException("closed");
            }
            do {
                cVar = this.f28759a;
                if (cVar.f28732b >= j) {
                    return true;
                }
            } while (this.f28760b.b(cVar, 8192L) != -1);
            return false;
        }
        throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
    }

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            n nVar = n.this;
            if (nVar.f28761c) {
                throw new IOException("closed");
            }
            return (int) Math.min(nVar.f28759a.f28732b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            n.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            n nVar = n.this;
            if (nVar.f28761c) {
                throw new IOException("closed");
            }
            c cVar = nVar.f28759a;
            if (cVar.f28732b == 0 && nVar.f28760b.b(cVar, 8192L) == -1) {
                return -1;
            }
            return n.this.f28759a.readByte() & 255;
        }

        public String toString() {
            return n.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i9) throws IOException {
            if (!n.this.f28761c) {
                u.a(bArr.length, i7, i9);
                n nVar = n.this;
                c cVar = nVar.f28759a;
                if (cVar.f28732b == 0 && nVar.f28760b.b(cVar, 8192L) == -1) {
                    return -1;
                }
                return n.this.f28759a.read(bArr, i7, i9);
            }
            throw new IOException("closed");
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public f b(long j) throws IOException {
        e(j);
        return this.f28759a.b(j);
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f28760b.b();
    }
}
