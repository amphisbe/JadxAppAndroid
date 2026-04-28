package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f28743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f28744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f28745d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28742a = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CRC32 f28746e = new CRC32();

    public j(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f28744c = inflater;
        e eVarA = l.a(sVar);
        this.f28743b = eVarA;
        this.f28745d = new k(eVarA, inflater);
    }

    private void a(c cVar, long j, long j9) {
        o oVar = cVar.f28731a;
        while (true) {
            long j10 = oVar.f28765c - oVar.f28764b;
            if (j < j10) {
                break;
            }
            j -= j10;
            oVar = oVar.f28768f;
        }
        while (j9 > 0) {
            int i7 = (int) (((long) oVar.f28764b) + j);
            int iMin = (int) Math.min(oVar.f28765c - i7, j9);
            this.f28746e.update(oVar.f28763a, i7, iMin);
            j9 -= (long) iMin;
            oVar = oVar.f28768f;
            j = 0;
        }
    }

    private void d() throws IOException {
        this.f28743b.e(10L);
        byte bF = this.f28743b.a().f(3L);
        boolean z3 = ((bF >> 1) & 1) == 1;
        if (z3) {
            a(this.f28743b.a(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.f28743b.readShort());
        this.f28743b.skip(8L);
        if (((bF >> 2) & 1) == 1) {
            this.f28743b.e(2L);
            if (z3) {
                a(this.f28743b.a(), 0L, 2L);
            }
            long jG = this.f28743b.a().g();
            this.f28743b.e(jG);
            if (z3) {
                a(this.f28743b.a(), 0L, jG);
            }
            this.f28743b.skip(jG);
        }
        if (((bF >> 3) & 1) == 1) {
            long jA = this.f28743b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z3) {
                a(this.f28743b.a(), 0L, jA + 1);
            }
            this.f28743b.skip(jA + 1);
        }
        if (((bF >> 4) & 1) == 1) {
            long jA2 = this.f28743b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z3) {
                a(this.f28743b.a(), 0L, jA2 + 1);
            }
            this.f28743b.skip(jA2 + 1);
        }
        if (z3) {
            a("FHCRC", this.f28743b.g(), (short) this.f28746e.getValue());
            this.f28746e.reset();
        }
    }

    private void h() throws IOException {
        a("CRC", this.f28743b.e(), (int) this.f28746e.getValue());
        a("ISIZE", this.f28743b.e(), (int) this.f28744c.getBytesWritten());
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f28742a == 0) {
            d();
            this.f28742a = 1;
        }
        if (this.f28742a == 1) {
            long j9 = cVar.f28732b;
            long jB = this.f28745d.b(cVar, j);
            if (jB != -1) {
                a(cVar, j9, jB);
                return jB;
            }
            this.f28742a = 2;
        }
        if (this.f28742a == 2) {
            h();
            this.f28742a = 3;
            if (!this.f28743b.f()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f28745d.close();
    }

    private void a(String str, int i7, int i9) throws IOException {
        if (i9 != i7) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i9), Integer.valueOf(i7)));
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f28743b.b();
    }
}
