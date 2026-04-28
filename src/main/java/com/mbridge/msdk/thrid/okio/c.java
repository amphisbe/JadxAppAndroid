package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e, d, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f28730c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    o f28731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f28732b;

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.f28732b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.f28732b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i9) {
            return c.this.read(bArr, i7, i9);
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e, com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public f b(long j) throws EOFException {
        return new f(c(j));
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String c() throws EOFException {
        return d(Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String d(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "limit < 0: "));
        }
        long j9 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j9);
        if (jA != -1) {
            return h(jA);
        }
        if (j9 < size() && f(j9 - 1) == 13 && f(j9) == 10) {
            return h(j9);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + cVar.o().b() + (char) 8230);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void e(long j) throws EOFException {
        if (this.f28732b < j) {
            throw new EOFException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.f28732b;
        if (j != cVar.f28732b) {
            return false;
        }
        long j9 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.f28731a;
        o oVar2 = cVar.f28731a;
        int i7 = oVar.f28764b;
        int i9 = oVar2.f28764b;
        while (j9 < this.f28732b) {
            long jMin = Math.min(oVar.f28765c - i7, oVar2.f28765c - i9);
            int i10 = 0;
            while (i10 < jMin) {
                int i11 = i7 + 1;
                int i12 = i9 + 1;
                if (oVar.f28763a[i7] != oVar2.f28763a[i9]) {
                    return false;
                }
                i10++;
                i7 = i11;
                i9 = i12;
            }
            if (i7 == oVar.f28765c) {
                oVar = oVar.f28768f;
                i7 = oVar.f28764b;
            }
            if (i9 == oVar2.f28765c) {
                oVar2 = oVar2.f28768f;
                i9 = oVar2.f28764b;
            }
            j9 += jMin;
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean f() {
        return this.f28732b == 0;
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short g() {
        return u.a(readShort());
    }

    public String h(long j) throws EOFException {
        if (j > 0) {
            long j9 = j - 1;
            if (f(j9) == 13) {
                String strG = g(j9);
                skip(2L);
                return strG;
            }
        }
        String strG2 = g(j);
        skip(1L);
        return strG2;
    }

    public int hashCode() {
        o oVar = this.f28731a;
        if (oVar == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i9 = oVar.f28765c;
            for (int i10 = oVar.f28764b; i10 < i9; i10++) {
                i7 = (i7 * 31) + oVar.f28763a[i10];
            }
            oVar = oVar.f28768f;
        } while (oVar != this.f28731a);
        return i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[EDGE_INSN: B:43:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.mbridge.msdk.thrid.okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long i() {
        /*
            r14 = this;
            long r0 = r14.f28732b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La3
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.mbridge.msdk.thrid.okio.o r6 = r14.f28731a
            byte[] r7 = r6.f28763a
            int r8 = r6.f28764b
            int r9 = r6.f28765c
        L13:
            if (r8 >= r9) goto L88
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.mbridge.msdk.thrid.okio.c r0 = new com.mbridge.msdk.thrid.okio.c
            r0.<init>()
            com.mbridge.msdk.thrid.okio.c r0 = r0.a(r4)
            com.mbridge.msdk.thrid.okio.c r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.p()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L88
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L88:
            if (r8 != r9) goto L94
            com.mbridge.msdk.thrid.okio.o r7 = r6.b()
            r14.f28731a = r7
            com.mbridge.msdk.thrid.okio.p.a(r6)
            goto L96
        L94:
            r6.f28764b = r8
        L96:
            if (r1 != 0) goto L9c
            com.mbridge.msdk.thrid.okio.o r6 = r14.f28731a
            if (r6 != 0) goto Lb
        L9c:
            long r1 = r14.f28732b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.f28732b = r1
            return r4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.c.i():long");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public InputStream j() {
        return new a();
    }

    public final void k() {
        try {
            skip(this.f28732b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.f28732b == 0) {
            return cVar;
        }
        o oVarC = this.f28731a.c();
        cVar.f28731a = oVarC;
        oVarC.f28769g = oVarC;
        oVarC.f28768f = oVarC;
        for (o oVar = this.f28731a.f28768f; oVar != this.f28731a; oVar = oVar.f28768f) {
            cVar.f28731a.f28769g.a(oVar.c());
        }
        cVar.f28732b = this.f28732b;
        return cVar;
    }

    public final long m() {
        long j = this.f28732b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.f28731a.f28769g;
        int i7 = oVar.f28765c;
        return (i7 >= 8192 || !oVar.f28767e) ? j : j - ((long) (i7 - oVar.f28764b));
    }

    public byte[] n() {
        try {
            return c(this.f28732b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public f o() {
        return new f(n());
    }

    public String p() {
        try {
            return a(this.f28732b, u.f28778a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public final f q() {
        long j = this.f28732b;
        if (j <= 2147483647L) {
            return a((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f28732b);
    }

    public int read(byte[] bArr, int i7, int i9) {
        u.a(bArr.length, i7, i9);
        o oVar = this.f28731a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i9, oVar.f28765c - oVar.f28764b);
        System.arraycopy(oVar.f28763a, oVar.f28764b, bArr, i7, iMin);
        int i10 = oVar.f28764b + iMin;
        oVar.f28764b = i10;
        this.f28732b -= (long) iMin;
        if (i10 == oVar.f28765c) {
            this.f28731a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte readByte() {
        long j = this.f28732b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.f28731a;
        int i7 = oVar.f28764b;
        int i9 = oVar.f28765c;
        int i10 = i7 + 1;
        byte b8 = oVar.f28763a[i7];
        this.f28732b = j - 1;
        if (i10 == i9) {
            this.f28731a = oVar.b();
            p.a(oVar);
        } else {
            oVar.f28764b = i10;
        }
        return b8;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void readFully(byte[] bArr) throws EOFException {
        int i7 = 0;
        while (i7 < bArr.length) {
            int i9 = read(bArr, i7, bArr.length - i7);
            if (i9 == -1) {
                throw new EOFException();
            }
            i7 += i9;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int readInt() {
        long j = this.f28732b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f28732b);
        }
        o oVar = this.f28731a;
        int i7 = oVar.f28764b;
        int i9 = oVar.f28765c;
        if (i9 - i7 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = oVar.f28763a;
        int i10 = i7 + 3;
        int i11 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i12 = i7 + 4;
        int i13 = (bArr[i10] & 255) | i11;
        this.f28732b = j - 4;
        if (i12 == i9) {
            this.f28731a = oVar.b();
            p.a(oVar);
        } else {
            oVar.f28764b = i12;
        }
        return i13;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short readShort() {
        long j = this.f28732b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f28732b);
        }
        o oVar = this.f28731a;
        int i7 = oVar.f28764b;
        int i9 = oVar.f28765c;
        if (i9 - i7 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = oVar.f28763a;
        int i10 = i7 + 1;
        int i11 = (bArr[i7] & 255) << 8;
        int i12 = i7 + 2;
        int i13 = (bArr[i10] & 255) | i11;
        this.f28732b = j - 2;
        if (i12 == i9) {
            this.f28731a = oVar.b();
            p.a(oVar);
        } else {
            oVar.f28764b = i12;
        }
        return (short) i13;
    }

    public final long size() {
        return this.f28732b;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void skip(long j) throws EOFException {
        while (j > 0) {
            if (this.f28731a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.f28765c - r0.f28764b);
            long j9 = iMin;
            this.f28732b -= j9;
            j -= j9;
            o oVar = this.f28731a;
            int i7 = oVar.f28764b + iMin;
            oVar.f28764b = i7;
            if (i7 == oVar.f28765c) {
                this.f28731a = oVar.b();
                p.a(oVar);
            }
        }
    }

    public String toString() {
        return q().toString();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(String str) {
        return a(str, 0, str.length());
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte[] c(long j) throws EOFException {
        u.a(this.f28732b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount > Integer.MAX_VALUE: "));
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int e() {
        return u.a(readInt());
    }

    public final byte f(long j) {
        u.a(this.f28732b, j, 1L);
        long j9 = this.f28732b;
        if (j9 - j > j) {
            o oVar = this.f28731a;
            while (true) {
                int i7 = oVar.f28765c;
                int i9 = oVar.f28764b;
                long j10 = i7 - i9;
                if (j < j10) {
                    return oVar.f28763a[i9 + ((int) j)];
                }
                j -= j10;
                oVar = oVar.f28768f;
            }
        } else {
            long j11 = j - j9;
            o oVar2 = this.f28731a.f28769g;
            while (true) {
                int i10 = oVar2.f28765c;
                int i11 = oVar2.f28764b;
                j11 += (long) (i10 - i11);
                if (j11 >= 0) {
                    return oVar2.f28763a[i11 + ((int) j11)];
                }
                oVar2 = oVar2.f28769g;
            }
        }
    }

    public String g(long j) throws EOFException {
        return a(j, u.f28778a);
    }

    public o b(int i7) {
        if (i7 >= 1 && i7 <= 8192) {
            o oVar = this.f28731a;
            if (oVar == null) {
                o oVarA = p.a();
                this.f28731a = oVarA;
                oVarA.f28769g = oVarA;
                oVarA.f28768f = oVarA;
                return oVarA;
            }
            o oVar2 = oVar.f28769g;
            return (oVar2.f28765c + i7 > 8192 || !oVar2.f28767e) ? oVar2.a(p.a()) : oVar2;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c writeShort(int i7) {
        o oVarB = b(2);
        byte[] bArr = oVarB.f28763a;
        int i9 = oVarB.f28765c;
        bArr[i9] = (byte) ((i7 >>> 8) & 255);
        bArr[i9 + 1] = (byte) (i7 & 255);
        oVarB.f28765c = i9 + 2;
        this.f28732b += 2;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i7 = iRemaining;
            while (i7 > 0) {
                o oVarB = b(1);
                int iMin = Math.min(i7, 8192 - oVarB.f28765c);
                byteBuffer.get(oVarB.f28763a, oVarB.f28765c, iMin);
                i7 -= iMin;
                oVarB.f28765c += iMin;
            }
            this.f28732b += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final c a(c cVar, long j, long j9) {
        if (cVar != null) {
            u.a(this.f28732b, j, j9);
            if (j9 == 0) {
                return this;
            }
            cVar.f28732b += j9;
            o oVar = this.f28731a;
            while (true) {
                long j10 = oVar.f28765c - oVar.f28764b;
                if (j < j10) {
                    break;
                }
                j -= j10;
                oVar = oVar.f28768f;
            }
            while (j9 > 0) {
                o oVarC = oVar.c();
                int i7 = (int) (((long) oVarC.f28764b) + j);
                oVarC.f28764b = i7;
                oVarC.f28765c = Math.min(i7 + ((int) j9), oVarC.f28765c);
                o oVar2 = cVar.f28731a;
                if (oVar2 == null) {
                    oVarC.f28769g = oVarC;
                    oVarC.f28768f = oVarC;
                    cVar.f28731a = oVarC;
                } else {
                    oVar2.f28769g.a(oVarC);
                }
                j9 -= (long) (oVarC.f28765c - oVarC.f28764b);
                oVar = oVar.f28768f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j9 = this.f28732b;
            if (j9 == 0) {
                return -1L;
            }
            if (j > j9) {
                j = j9;
            }
            cVar.a(this, j);
            return j;
        }
        throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.f28731a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.f28765c - oVar.f28764b);
        byteBuffer.put(oVar.f28763a, oVar.f28764b, iMin);
        int i7 = oVar.f28764b + iMin;
        oVar.f28764b = i7;
        this.f28732b -= (long) iMin;
        if (i7 == oVar.f28765c) {
            this.f28731a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c writeByte(int i7) {
        o oVarB = b(1);
        byte[] bArr = oVarB.f28763a;
        int i9 = oVarB.f28765c;
        oVarB.f28765c = i9 + 1;
        bArr[i9] = (byte) i7;
        this.f28732b++;
        return this;
    }

    public c f(int i7) {
        if (i7 < 128) {
            writeByte(i7);
        } else if (i7 < 2048) {
            writeByte((i7 >> 6) | 192);
            writeByte((i7 & 63) | 128);
        } else if (i7 < 65536) {
            if (i7 >= 55296 && i7 <= 57343) {
                writeByte(63);
            } else {
                writeByte((i7 >> 12) | 224);
                writeByte(((i7 >> 6) & 63) | 128);
                writeByte((i7 & 63) | 128);
            }
        } else if (i7 <= 1114111) {
            writeByte((i7 >> 18) | 240);
            writeByte(((i7 >> 12) & 63) | 128);
            writeByte(((i7 >> 6) & 63) | 128);
            writeByte((i7 & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i7));
        }
        return this;
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.f28732b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount > Integer.MAX_VALUE: "));
        }
        if (j == 0) {
            return "";
        }
        o oVar = this.f28731a;
        int i7 = oVar.f28764b;
        if (((long) i7) + j > oVar.f28765c) {
            return new String(c(j), charset);
        }
        String str = new String(oVar.f28763a, i7, (int) j, charset);
        int i9 = (int) (((long) oVar.f28764b) + j);
        oVar.f28764b = i9;
        this.f28732b -= j;
        if (i9 == oVar.f28765c) {
            this.f28731a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c writeInt(int i7) {
        o oVarB = b(4);
        byte[] bArr = oVarB.f28763a;
        int i9 = oVarB.f28765c;
        bArr[i9] = (byte) ((i7 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i9 + 3] = (byte) (i7 & 255);
        oVarB.f28765c = i9 + 4;
        this.f28732b += 4;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c a(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o oVarB = b(iNumberOfTrailingZeros);
        byte[] bArr = oVarB.f28763a;
        int i7 = oVarB.f28765c;
        for (int i9 = (i7 + iNumberOfTrailingZeros) - 1; i9 >= i7; i9--) {
            bArr[i9] = f28730c[(int) (15 & j)];
            j >>>= 4;
        }
        oVarB.f28765c += iNumberOfTrailingZeros;
        this.f28732b += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return t.f28774d;
    }

    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public c a(String str, int i7, int i9) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "beginIndex < 0: "));
        }
        if (i9 >= i7) {
            if (i9 > str.length()) {
                StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
                sbQ.append(str.length());
                throw new IllegalArgumentException(sbQ.toString());
            }
            while (i7 < i9) {
                char cCharAt2 = str.charAt(i7);
                if (cCharAt2 < 128) {
                    o oVarB = b(1);
                    byte[] bArr = oVarB.f28763a;
                    int i10 = oVarB.f28765c - i7;
                    int iMin = Math.min(i9, 8192 - i10);
                    int i11 = i7 + 1;
                    bArr[i7 + i10] = (byte) cCharAt2;
                    while (true) {
                        i7 = i11;
                        if (i7 >= iMin || (cCharAt = str.charAt(i7)) >= 128) {
                            break;
                        }
                        i11 = i7 + 1;
                        bArr[i7 + i10] = (byte) cCharAt;
                    }
                    int i12 = oVarB.f28765c;
                    int i13 = (i10 + i7) - i12;
                    oVarB.f28765c = i12 + i13;
                    this.f28732b += (long) i13;
                } else {
                    if (cCharAt2 < 2048) {
                        writeByte((cCharAt2 >> 6) | 192);
                        writeByte((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i14 = i7 + 1;
                        char cCharAt3 = i14 < i9 ? str.charAt(i14) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i15 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            writeByte((i15 >> 18) | 240);
                            writeByte(((i15 >> 12) & 63) | 128);
                            writeByte(((i15 >> 6) & 63) | 128);
                            writeByte((i15 & 63) | 128);
                            i7 += 2;
                        } else {
                            writeByte(63);
                            i7 = i14;
                        }
                    } else {
                        writeByte((cCharAt2 >> '\f') | 224);
                        writeByte(((cCharAt2 >> 6) & 63) | 128);
                        writeByte((cCharAt2 & '?') | 128);
                    }
                    i7++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex < beginIndex: ", " < "));
    }

    public c a(String str, int i7, int i9, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i7 < 0) {
            throw new IllegalAccessError(AbstractC3879d.k(i7, "beginIndex < 0: "));
        }
        if (i9 >= i7) {
            if (i9 > str.length()) {
                StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
                sbQ.append(str.length());
                throw new IllegalArgumentException(sbQ.toString());
            }
            if (charset != null) {
                if (charset.equals(u.f28778a)) {
                    return a(str, i7, i9);
                }
                byte[] bytes = str.substring(i7, i9).getBytes(charset);
                return write(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex < beginIndex: ", " < "));
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c write(byte[] bArr, int i7, int i9) {
        if (bArr != null) {
            long j = i9;
            u.a(bArr.length, i7, j);
            int i10 = i9 + i7;
            while (i7 < i10) {
                o oVarB = b(1);
                int iMin = Math.min(i10 - i7, 8192 - oVarB.f28765c);
                System.arraycopy(bArr, i7, oVarB.f28763a, oVarB.f28765c, iMin);
                i7 += iMin;
                oVarB.f28765c += iMin;
            }
            this.f28732b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public long a(s sVar) throws IOException {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jB = sVar.b(this, 8192L);
            if (jB == -1) {
                return j;
            }
            j += jB;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar != this) {
            u.a(cVar.f28732b, 0L, j);
            while (j > 0) {
                o oVar = cVar.f28731a;
                if (j < oVar.f28765c - oVar.f28764b) {
                    o oVar2 = this.f28731a;
                    o oVar3 = oVar2 != null ? oVar2.f28769g : null;
                    if (oVar3 != null && oVar3.f28767e) {
                        if ((((long) oVar3.f28765c) + j) - ((long) (oVar3.f28766d ? 0 : oVar3.f28764b)) <= 8192) {
                            oVar.a(oVar3, (int) j);
                            cVar.f28732b -= j;
                            this.f28732b += j;
                            return;
                        }
                    }
                    cVar.f28731a = oVar.a((int) j);
                }
                o oVar4 = cVar.f28731a;
                long j9 = oVar4.f28765c - oVar4.f28764b;
                cVar.f28731a = oVar4.b();
                o oVar5 = this.f28731a;
                if (oVar5 == null) {
                    this.f28731a = oVar4;
                    oVar4.f28769g = oVar4;
                    oVar4.f28768f = oVar4;
                } else {
                    oVar5.f28769g.a(oVar4).a();
                }
                cVar.f28732b -= j9;
                this.f28732b += j9;
                j -= j9;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long a(byte b8) {
        return a(b8, 0L, Long.MAX_VALUE);
    }

    public long a(byte b8, long j, long j9) {
        o oVar;
        long j10 = j;
        long j11 = j9;
        long j12 = 0;
        if (j10 >= 0 && j11 >= j10) {
            long j13 = this.f28732b;
            if (j11 > j13) {
                j11 = j13;
            }
            if (j10 == j11 || (oVar = this.f28731a) == null) {
                return -1L;
            }
            if (j13 - j10 < j10) {
                while (j13 > j10) {
                    oVar = oVar.f28769g;
                    j13 -= (long) (oVar.f28765c - oVar.f28764b);
                }
            } else {
                while (true) {
                    long j14 = ((long) (oVar.f28765c - oVar.f28764b)) + j12;
                    if (j14 >= j10) {
                        break;
                    }
                    oVar = oVar.f28768f;
                    j12 = j14;
                }
                j13 = j12;
            }
            while (j13 < j11) {
                byte[] bArr = oVar.f28763a;
                int iMin = (int) Math.min(oVar.f28765c, (((long) oVar.f28764b) + j11) - j13);
                for (int i7 = (int) ((((long) oVar.f28764b) + j10) - j13); i7 < iMin; i7++) {
                    if (bArr[i7] == b8) {
                        return ((long) (i7 - oVar.f28764b)) + j13;
                    }
                }
                j13 += (long) (oVar.f28765c - oVar.f28764b);
                oVar = oVar.f28768f;
                j10 = j13;
            }
            return -1L;
        }
        StringBuilder sbR = AbstractC3879d.r(this.f28732b, "size=", " fromIndex=");
        sbR.append(j10);
        sbR.append(" toIndex=");
        sbR.append(j11);
        throw new IllegalArgumentException(sbR.toString());
    }

    public final f a(int i7) {
        if (i7 == 0) {
            return f.f28735e;
        }
        return new q(this, i7);
    }
}
