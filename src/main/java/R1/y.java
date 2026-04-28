package r1;

import L0.K;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class y implements R0.n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public T0.a f36872i;
    public K j;
    public boolean k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0.y f36864a = new A0.y(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f36866c = new A0.u(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f36865b = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4337w f36867d = new C4337w(0);

    /* JADX WARN: Removed duplicated region for block: B:103:0x0266  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r31, R0.q r32) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.y.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        byte[] bArr = new byte[14];
        R0.k kVar = (R0.k) oVar;
        kVar.peekFully(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        kVar.c(bArr[13] & 7, false);
        kVar.peekFully(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // R0.n
    public final void d(K k) {
        this.j = k;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        long j10;
        A0.y yVar = this.f36864a;
        synchronized (yVar) {
            j10 = yVar.f79b;
        }
        boolean z3 = j10 == -9223372036854775807L;
        if (!z3) {
            long jC = yVar.c();
            z3 = (jC == -9223372036854775807L || jC == 0 || jC == j9) ? false : true;
        }
        if (z3) {
            yVar.d(j9);
        }
        T0.a aVar = this.f36872i;
        if (aVar != null) {
            aVar.d(j9);
        }
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.f36865b;
            if (i7 >= sparseArray.size()) {
                return;
            }
            C4338x c4338x = (C4338x) sparseArray.valueAt(i7);
            c4338x.f36862f = false;
            c4338x.f36857a.seek();
            i7++;
        }
    }
}
