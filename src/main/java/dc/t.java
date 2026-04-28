package dc;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f31253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inflater f31254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31256d;

    public t(D source, Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f31253a = source;
        this.f31254b = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f31256d) {
            return;
        }
        this.f31254b.end();
        this.f31256d = true;
        this.f31253a.close();
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) throws IOException {
        D d9;
        long j9;
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
            }
            if (this.f31256d) {
                throw new IllegalStateException("closed");
            }
            d9 = this.f31253a;
            Inflater inflater = this.f31254b;
            if (j == 0) {
                j9 = 0;
            } else {
                try {
                    E eK = sink.K(1);
                    int iMin = (int) Math.min(j, 8192 - eK.f31189c);
                    if (inflater.needsInput() && !d9.d()) {
                        E e2 = d9.f31185b.f31222a;
                        Intrinsics.checkNotNull(e2);
                        int i7 = e2.f31189c;
                        int i9 = e2.f31188b;
                        int i10 = i7 - i9;
                        this.f31255c = i10;
                        inflater.setInput(e2.f31187a, i9, i10);
                    }
                    int iInflate = inflater.inflate(eK.f31187a, eK.f31189c, iMin);
                    int i11 = this.f31255c;
                    if (i11 != 0) {
                        int remaining = i11 - inflater.getRemaining();
                        this.f31255c -= remaining;
                        d9.skip(remaining);
                    }
                    if (iInflate > 0) {
                        eK.f31189c += iInflate;
                        j9 = iInflate;
                        sink.f31223b += j9;
                    } else {
                        if (eK.f31188b == eK.f31189c) {
                            sink.f31222a = eK.a();
                            F.a(eK);
                        }
                        j9 = 0;
                    }
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            if (j9 > 0) {
                return j9;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!d9.d());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // dc.J
    public final L timeout() {
        return this.f31253a.f31184a.timeout();
    }
}
