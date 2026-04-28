package Vb;

import dc.C;
import dc.C3337h;
import dc.E;
import dc.F;
import dc.H;
import dc.L;
import dc.q;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8071a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8074d;

    public e(C sink, Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.f8073c = sink;
        this.f8074d = deflater;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) throws IOException {
        Object obj = this.f8074d;
        int i7 = this.f8071a;
        Intrinsics.checkNotNullParameter(source, "source");
        switch (i7) {
            case 0:
                if (this.f8072b) {
                    throw new IllegalStateException("closed");
                }
                long j9 = source.f31223b;
                byte[] bArr = Qb.c.f6778a;
                if (j < 0 || 0 > j9 || j9 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((C) ((Ca.b) obj).f1044g).S(source, j);
                return;
            default:
                P4.f.i(source.f31223b, 0L, j);
                while (j > 0) {
                    E e2 = source.f31222a;
                    Intrinsics.checkNotNull(e2);
                    int iMin = (int) Math.min(j, e2.f31189c - e2.f31188b);
                    ((Deflater) obj).setInput(e2.f31187a, e2.f31188b, iMin);
                    a(false);
                    long j10 = iMin;
                    source.f31223b -= j10;
                    int i9 = e2.f31188b + iMin;
                    e2.f31188b = i9;
                    if (i9 == e2.f31189c) {
                        source.f31222a = e2.a();
                        F.a(e2);
                    }
                    j -= j10;
                }
                return;
        }
    }

    public void a(boolean z3) throws IOException {
        E eK;
        int iDeflate;
        C c5 = (C) this.f8073c;
        C3337h c3337h = c5.f31182b;
        while (true) {
            eK = c3337h.K(1);
            Deflater deflater = (Deflater) this.f8074d;
            byte[] bArr = eK.f31187a;
            if (z3) {
                try {
                    int i7 = eK.f31189c;
                    iDeflate = deflater.deflate(bArr, i7, 8192 - i7, 2);
                } catch (NullPointerException e2) {
                    throw new IOException("Deflater already closed", e2);
                }
            } else {
                int i9 = eK.f31189c;
                iDeflate = deflater.deflate(bArr, i9, 8192 - i9);
            }
            if (iDeflate > 0) {
                eK.f31189c += iDeflate;
                c3337h.f31223b += (long) iDeflate;
                c5.h();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (eK.f31188b == eK.f31189c) {
            c3337h.f31222a = eK.a();
            F.a(eK);
        }
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.f8071a) {
            case 0:
                if (this.f8072b) {
                    return;
                }
                this.f8072b = true;
                Ca.b bVar = (Ca.b) this.f8074d;
                Ca.b.i(bVar, (q) this.f8073c);
                bVar.f1040c = 3;
                return;
            default:
                Deflater deflater = (Deflater) this.f8074d;
                if (this.f8072b) {
                    return;
                }
                try {
                    deflater.finish();
                    a(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((C) this.f8073c).close();
                    break;
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.f8072b = true;
                if (th != null) {
                    throw th;
                }
                return;
        }
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f8071a) {
            case 0:
                if (!this.f8072b) {
                    ((C) ((Ca.b) this.f8074d).f1044g).flush();
                    break;
                }
                break;
            default:
                a(true);
                ((C) this.f8073c).flush();
                break;
        }
    }

    @Override // dc.H
    public final L timeout() {
        switch (this.f8071a) {
            case 0:
                return (q) this.f8073c;
            default:
                return ((C) this.f8073c).f31181a.timeout();
        }
    }

    public String toString() {
        switch (this.f8071a) {
            case 1:
                return "DeflaterSink(" + ((C) this.f8073c) + ')';
            default:
                return super.toString();
        }
    }

    public e(Ca.b bVar) {
        this.f8074d = bVar;
        this.f8073c = new q(((C) bVar.f1044g).f31181a.timeout());
    }
}
