package C0;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class D implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0.c f648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f650d;

    public D(j jVar, D0.c cVar) {
        jVar.getClass();
        this.f647a = jVar;
        cVar.getClass();
        this.f648b = cVar;
    }

    @Override // C0.j
    public final long a(m mVar) throws D0.b {
        m mVar2 = mVar;
        long jA = this.f647a.a(mVar2);
        this.f650d = jA;
        if (jA == 0) {
            return 0L;
        }
        long j = mVar2.f693g;
        if (j == -1 && jA != -1 && j != jA) {
            mVar2 = new m(mVar2.f687a, mVar2.f688b, mVar2.f689c, mVar2.f690d, mVar2.f691e, mVar2.f692f, jA, mVar2.f694h, mVar2.f695i);
        }
        this.f649c = true;
        D0.c cVar = this.f648b;
        cVar.getClass();
        mVar2.f694h.getClass();
        long j9 = mVar2.f693g;
        int i7 = mVar2.f695i;
        if (j9 == -1 && (i7 & 2) == 2) {
            cVar.f1147d = null;
        } else {
            cVar.f1147d = mVar2;
            cVar.f1148e = (i7 & 4) == 4 ? cVar.f1145b : Long.MAX_VALUE;
            cVar.f1152i = 0L;
            try {
                cVar.b(mVar2);
            } catch (IOException e2) {
                throw new D0.b(e2);
            }
        }
        return this.f650d;
    }

    @Override // C0.j
    public final void b(E e2) {
        e2.getClass();
        this.f647a.b(e2);
    }

    @Override // C0.j
    public final void close() throws D0.b {
        D0.c cVar = this.f648b;
        try {
            this.f647a.close();
            if (this.f649c) {
                this.f649c = false;
                if (cVar.f1147d == null) {
                    return;
                }
                try {
                    cVar.a();
                } catch (IOException e2) {
                    throw new D0.b(e2);
                }
            }
        } catch (Throwable th) {
            if (this.f649c) {
                this.f649c = false;
                if (cVar.f1147d != null) {
                    try {
                        cVar.a();
                    } catch (IOException e10) {
                        throw new D0.b(e10);
                    }
                }
            }
            throw th;
        }
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        return this.f647a.getResponseHeaders();
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f647a.getUri();
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws D0.b {
        if (this.f650d == 0) {
            return -1;
        }
        int i10 = this.f647a.read(bArr, i7, i9);
        if (i10 > 0) {
            D0.c cVar = this.f648b;
            m mVar = cVar.f1147d;
            if (mVar != null) {
                int i11 = 0;
                while (i11 < i10) {
                    try {
                        if (cVar.f1151h == cVar.f1148e) {
                            cVar.a();
                            cVar.b(mVar);
                        }
                        int iMin = (int) Math.min(i10 - i11, cVar.f1148e - cVar.f1151h);
                        OutputStream outputStream = cVar.f1150g;
                        int i12 = A0.A.f7a;
                        outputStream.write(bArr, i7 + i11, iMin);
                        i11 += iMin;
                        long j = iMin;
                        cVar.f1151h += j;
                        cVar.f1152i += j;
                    } catch (IOException e2) {
                        throw new D0.b(e2);
                    }
                }
            }
            long j9 = this.f650d;
            if (j9 != -1) {
                this.f650d = j9 - ((long) i10);
            }
        }
        return i10;
    }
}
