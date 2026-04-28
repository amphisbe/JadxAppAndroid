package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f28748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28750d;

    public k(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f28747a = eVar;
        this.f28748b = inflater;
    }

    private void h() throws IOException {
        int i7 = this.f28749c;
        if (i7 == 0) {
            return;
        }
        int remaining = i7 - this.f28748b.getRemaining();
        this.f28749c -= remaining;
        this.f28747a.skip(remaining);
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j) throws IOException {
        boolean zD;
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: "));
        }
        if (this.f28750d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zD = d();
            try {
                o oVarB = cVar.b(1);
                int iInflate = this.f28748b.inflate(oVarB.f28763a, oVarB.f28765c, (int) Math.min(j, 8192 - oVarB.f28765c));
                if (iInflate > 0) {
                    oVarB.f28765c += iInflate;
                    long j9 = iInflate;
                    cVar.f28732b += j9;
                    return j9;
                }
                if (!this.f28748b.finished() && !this.f28748b.needsDictionary()) {
                }
                h();
                if (oVarB.f28764b != oVarB.f28765c) {
                    return -1L;
                }
                cVar.f28731a = oVarB.b();
                p.a(oVarB);
                return -1L;
            } catch (DataFormatException e2) {
                throw new IOException(e2);
            }
        } while (!zD);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f28750d) {
            return;
        }
        this.f28748b.end();
        this.f28750d = true;
        this.f28747a.close();
    }

    public final boolean d() throws IOException {
        if (!this.f28748b.needsInput()) {
            return false;
        }
        h();
        if (this.f28748b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f28747a.f()) {
            return true;
        }
        o oVar = this.f28747a.a().f28731a;
        int i7 = oVar.f28765c;
        int i9 = oVar.f28764b;
        int i10 = i7 - i9;
        this.f28749c = i10;
        this.f28748b.setInput(oVar.f28763a, i9, i10);
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f28747a.b();
    }
}
