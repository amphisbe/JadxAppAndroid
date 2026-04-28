package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.http2.d;
import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class h implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Logger f28480e = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.e f28481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f28482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final d.a f28484d;

    public interface b {
        void a();

        void a(int i7, int i9, int i10, boolean z3);

        void a(int i7, int i9, List<c> list) throws IOException;

        void a(int i7, long j);

        void a(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar);

        void a(int i7, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okio.f fVar);

        void a(boolean z3, int i7, int i9);

        void a(boolean z3, int i7, int i9, List<c> list);

        void a(boolean z3, int i7, com.mbridge.msdk.thrid.okio.e eVar, int i9) throws IOException;

        void a(boolean z3, m mVar);
    }

    public h(com.mbridge.msdk.thrid.okio.e eVar, boolean z3) {
        this.f28481a = eVar;
        this.f28483c = z3;
        a aVar = new a(eVar);
        this.f28482b = aVar;
        this.f28484d = new d.a(4096, aVar);
    }

    private void b(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i7 < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i7));
        }
        if (i9 != 0) {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i10 = this.f28481a.readInt();
        int i11 = this.f28481a.readInt();
        int i12 = i7 - 8;
        com.mbridge.msdk.thrid.okhttp.internal.http2.b bVarA = com.mbridge.msdk.thrid.okhttp.internal.http2.b.a(i11);
        if (bVarA == null) {
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i11));
        }
        com.mbridge.msdk.thrid.okio.f fVarB = com.mbridge.msdk.thrid.okio.f.f28735e;
        if (i12 > 0) {
            fVarB = this.f28481a.b(i12);
        }
        bVar.a(i10, bVarA, fVarB);
    }

    private void c(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z3 = (b8 & 1) != 0;
        short s3 = (b8 & 8) != 0 ? (short) (this.f28481a.readByte() & 255) : (short) 0;
        if ((b8 & 32) != 0) {
            a(bVar, i9);
            i7 -= 5;
        }
        bVar.a(z3, i9, -1, a(a(i7, b8, s3), s3, b8, i9));
    }

    private void d(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i7 != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i7));
        }
        if (i9 != 0) {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.a((b8 & 1) != 0, this.f28481a.readInt(), this.f28481a.readInt());
    }

    private void e(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i7 != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i7));
        }
        if (i9 == 0) {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar, i9);
    }

    private void f(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s3 = (b8 & 8) != 0 ? (short) (this.f28481a.readByte() & 255) : (short) 0;
        bVar.a(i9, this.f28481a.readInt() & Integer.MAX_VALUE, a(a(i7 - 4, b8, s3), s3, b8, i9));
    }

    private void g(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i7 != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i7));
        }
        if (i9 == 0) {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i10 = this.f28481a.readInt();
        com.mbridge.msdk.thrid.okhttp.internal.http2.b bVarA = com.mbridge.msdk.thrid.okhttp.internal.http2.b.a(i10);
        if (bVarA == null) {
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i10));
        }
        bVar.a(i9, bVarA);
    }

    private void h(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i9 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b8 & 1) != 0) {
            if (i7 != 0) {
                throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i7 % 6 != 0) {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i7));
        }
        m mVar = new m();
        for (int i10 = 0; i10 < i7; i10 += 6) {
            int i11 = this.f28481a.readShort() & 65535;
            int i12 = this.f28481a.readInt();
            if (i11 == 2) {
                if (i12 != 0 && i12 != 1) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i11 == 3) {
                i11 = 4;
            } else if (i11 != 4) {
                if (i11 == 5 && (i12 < 16384 || i12 > 16777215)) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i12));
                }
            } else {
                if (i12 < 0) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i11 = 7;
            }
            mVar.a(i11, i12);
        }
        bVar.a(false, mVar);
    }

    private void i(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i7 != 4) {
            throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i7));
        }
        long j = ((long) this.f28481a.readInt()) & 2147483647L;
        if (j == 0) {
            throw e.b("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.a(i9, j);
    }

    public void a(b bVar) throws IOException {
        if (this.f28483c) {
            if (!a(true, bVar)) {
                throw e.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.mbridge.msdk.thrid.okio.e eVar = this.f28481a;
        com.mbridge.msdk.thrid.okio.f fVar = e.f28397a;
        com.mbridge.msdk.thrid.okio.f fVarB = eVar.b(fVar.e());
        Logger logger = f28480e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a("<< CONNECTION %s", fVarB.b()));
        }
        if (!fVar.equals(fVarB)) {
            throw e.b("Expected a connection header but was %s", fVarB.h());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f28481a.close();
    }

    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.e f28485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f28486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte f28487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f28488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        short f28490f;

        public a(com.mbridge.msdk.thrid.okio.e eVar) {
            this.f28485a = eVar;
        }

        private void d() throws IOException {
            int i7 = this.f28488d;
            int iA = h.a(this.f28485a);
            this.f28489e = iA;
            this.f28486b = iA;
            byte b8 = (byte) (this.f28485a.readByte() & 255);
            this.f28487c = (byte) (this.f28485a.readByte() & 255);
            Logger logger = h.f28480e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, this.f28488d, this.f28486b, b8, this.f28487c));
            }
            int i9 = this.f28485a.readInt() & Integer.MAX_VALUE;
            this.f28488d = i9;
            if (b8 != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(b8));
            }
            if (i9 != i7) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            while (true) {
                int i7 = this.f28489e;
                if (i7 != 0) {
                    long jB = this.f28485a.b(cVar, Math.min(j, i7));
                    if (jB == -1) {
                        return -1L;
                    }
                    this.f28489e = (int) (((long) this.f28489e) - jB);
                    return jB;
                }
                this.f28485a.skip(this.f28490f);
                this.f28490f = (short) 0;
                if ((this.f28487c & 4) != 0) {
                    return -1L;
                }
                d();
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return this.f28485a.b();
        }
    }

    public boolean a(boolean z3, b bVar) throws IOException {
        try {
            this.f28481a.e(9L);
            int iA = a(this.f28481a);
            if (iA >= 0 && iA <= 16384) {
                byte b8 = (byte) (this.f28481a.readByte() & 255);
                if (z3 && b8 != 4) {
                    throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(b8));
                }
                byte b10 = (byte) (this.f28481a.readByte() & 255);
                int i7 = this.f28481a.readInt() & Integer.MAX_VALUE;
                Logger logger = f28480e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(e.a(true, i7, iA, b8, b10));
                }
                switch (b8) {
                    case 0:
                        a(bVar, iA, b10, i7);
                        return true;
                    case 1:
                        c(bVar, iA, b10, i7);
                        return true;
                    case 2:
                        e(bVar, iA, b10, i7);
                        return true;
                    case 3:
                        g(bVar, iA, b10, i7);
                        return true;
                    case 4:
                        h(bVar, iA, b10, i7);
                        return true;
                    case 5:
                        f(bVar, iA, b10, i7);
                        return true;
                    case 6:
                        d(bVar, iA, b10, i7);
                        return true;
                    case 7:
                        b(bVar, iA, b10, i7);
                        return true;
                    case 8:
                        i(bVar, iA, b10, i7);
                        return true;
                    default:
                        this.f28481a.skip(iA);
                        return true;
                }
            }
            throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
        } catch (IOException unused) {
            return false;
        }
    }

    private List<c> a(int i7, short s3, byte b8, int i9) throws IOException {
        a aVar = this.f28482b;
        aVar.f28489e = i7;
        aVar.f28486b = i7;
        aVar.f28490f = s3;
        aVar.f28487c = b8;
        aVar.f28488d = i9;
        this.f28484d.f();
        return this.f28484d.c();
    }

    private void a(b bVar, int i7, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z3 = (b8 & 1) != 0;
        if ((b8 & 32) == 0) {
            short s3 = (b8 & 8) != 0 ? (short) (this.f28481a.readByte() & 255) : (short) 0;
            bVar.a(z3, i9, this.f28481a, a(i7, b8, s3));
            this.f28481a.skip(s3);
            return;
        }
        throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
    }

    private void a(b bVar, int i7) throws IOException {
        int i9 = this.f28481a.readInt();
        bVar.a(i7, i9 & Integer.MAX_VALUE, (this.f28481a.readByte() & 255) + 1, (Integer.MIN_VALUE & i9) != 0);
    }

    public static int a(com.mbridge.msdk.thrid.okio.e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    public static int a(int i7, byte b8, short s3) throws IOException {
        if ((b8 & 8) != 0) {
            i7--;
        }
        if (s3 <= i7) {
            return (short) (i7 - s3);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s3), Integer.valueOf(i7));
    }
}
