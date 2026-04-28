package com.kwai.network.a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public class r6 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f23174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f23175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f23176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23178e;

    public class a extends ByteArrayOutputStream {
        public a(int i7) {
            super(i7);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i7 = ((ByteArrayOutputStream) this).count;
            if (i7 > 0) {
                int i9 = i7 - 1;
                if (((ByteArrayOutputStream) this).buf[i9] == 13) {
                    i7 = i9;
                }
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i7, r6.this.f23175b.name());
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public r6(InputStream inputStream, int i7, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(e7.f21988a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f23174a = inputStream;
        this.f23175b = charset;
        this.f23176c = new byte[i7];
    }

    public final void a() throws IOException {
        InputStream inputStream = this.f23174a;
        byte[] bArr = this.f23176c;
        int i7 = inputStream.read(bArr, 0, bArr.length);
        if (i7 == -1) {
            throw new EOFException();
        }
        this.f23177d = 0;
        this.f23178e = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b() {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.f23174a
            monitor-enter(r0)
            byte[] r1 = r7.f23176c     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L83
            int r1 = r7.f23177d     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f23178e     // Catch: java.lang.Throwable -> L11
            if (r1 < r2) goto L14
            r7.a()     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r1 = move-exception
            goto L8b
        L14:
            int r1 = r7.f23177d     // Catch: java.lang.Throwable -> L11
        L16:
            int r2 = r7.f23178e     // Catch: java.lang.Throwable -> L11
            r3 = 10
            if (r1 == r2) goto L45
            byte[] r2 = r7.f23176c     // Catch: java.lang.Throwable -> L11
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L11
            if (r4 != r3) goto L42
            int r3 = r7.f23177d     // Catch: java.lang.Throwable -> L11
            if (r1 == r3) goto L2f
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L11
            r6 = 13
            if (r5 != r6) goto L2f
            goto L30
        L2f:
            r4 = r1
        L30:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L11
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r7.f23175b     // Catch: java.lang.Throwable -> L11
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L11
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L11
            int r1 = r1 + 1
            r7.f23177d = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r5
        L42:
            int r1 = r1 + 1
            goto L16
        L45:
            com.kwai.network.a.r6$a r1 = new com.kwai.network.a.r6$a     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f23178e     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f23177d     // Catch: java.lang.Throwable -> L11
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
        L51:
            byte[] r2 = r7.f23176c     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f23177d     // Catch: java.lang.Throwable -> L11
            int r5 = r7.f23178e     // Catch: java.lang.Throwable -> L11
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L11
            r2 = -1
            r7.f23178e = r2     // Catch: java.lang.Throwable -> L11
            r7.a()     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f23177d     // Catch: java.lang.Throwable -> L11
        L63:
            int r4 = r7.f23178e     // Catch: java.lang.Throwable -> L11
            if (r2 == r4) goto L51
            byte[] r4 = r7.f23176c     // Catch: java.lang.Throwable -> L11
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L11
            if (r5 != r3) goto L80
            int r3 = r7.f23177d     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L76
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L11
        L76:
            int r2 = r2 + 1
            r7.f23177d = r2     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r1
        L80:
            int r2 = r2 + 1
            goto L63
        L83:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L11
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
            throw r1     // Catch: java.lang.Throwable -> L11
        L8b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.r6.b():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f23174a) {
            try {
                if (this.f23176c != null) {
                    this.f23176c = null;
                    C3139f.a(this.f23174a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
