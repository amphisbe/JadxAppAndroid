package R0;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import y0.AbstractC4638A;

/* JADX INFO: loaded from: classes.dex */
public final class k implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.j f6867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6869d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6872g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6870e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6866a = new byte[4096];

    static {
        AbstractC4638A.a("media3.extractor");
    }

    public k(C0.j jVar, long j, long j9) {
        this.f6867b = jVar;
        this.f6869d = j;
        this.f6868c = j9;
    }

    @Override // R0.o
    public final void advancePeekPosition(int i7) {
        c(i7, false);
    }

    public final boolean c(int i7, boolean z3) {
        d(i7);
        int iF = this.f6872g - this.f6871f;
        while (iF < i7) {
            iF = f(this.f6870e, this.f6871f, i7, iF, z3);
            if (iF == -1) {
                return false;
            }
            this.f6872g = this.f6871f + iF;
        }
        this.f6871f += i7;
        return true;
    }

    public final void d(int i7) {
        int i9 = this.f6871f + i7;
        byte[] bArr = this.f6870e;
        if (i9 > bArr.length) {
            this.f6870e = Arrays.copyOf(this.f6870e, A0.A.j(bArr.length * 2, 65536 + i9, i9 + 524288));
        }
    }

    public final int e(int i7, int i9, byte[] bArr) throws EOFException, InterruptedIOException {
        int iMin;
        d(i9);
        int i10 = this.f6872g;
        int i11 = this.f6871f;
        int i12 = i10 - i11;
        if (i12 == 0) {
            iMin = f(this.f6870e, i11, i9, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f6872g += iMin;
        } else {
            iMin = Math.min(i9, i12);
        }
        System.arraycopy(this.f6870e, this.f6871f, bArr, i7, iMin);
        this.f6871f += iMin;
        return iMin;
    }

    public final int f(byte[] bArr, int i7, int i9, int i10, boolean z3) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i11 = this.f6867b.read(bArr, i7 + i10, i9 - i10);
        if (i11 != -1) {
            return i10 + i11;
        }
        if (i10 == 0 && z3) {
            return -1;
        }
        throw new EOFException();
    }

    public final void g(int i7) {
        int i9 = this.f6872g - i7;
        this.f6872g = i9;
        this.f6871f = 0;
        byte[] bArr = this.f6870e;
        byte[] bArr2 = i9 < bArr.length - 524288 ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        this.f6870e = bArr2;
    }

    @Override // R0.o
    public final long getLength() {
        return this.f6868c;
    }

    @Override // R0.o
    public final long getPeekPosition() {
        return this.f6869d + ((long) this.f6871f);
    }

    @Override // R0.o
    public final long getPosition() {
        return this.f6869d;
    }

    @Override // R0.o
    public final boolean peekFully(byte[] bArr, int i7, int i9, boolean z3) {
        if (!c(i9, z3)) {
            return false;
        }
        System.arraycopy(this.f6870e, this.f6871f - i9, bArr, i7, i9);
        return true;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws EOFException, InterruptedIOException {
        int i10 = this.f6872g;
        int iF = 0;
        if (i10 != 0) {
            int iMin = Math.min(i10, i9);
            System.arraycopy(this.f6870e, 0, bArr, i7, iMin);
            g(iMin);
            iF = iMin;
        }
        if (iF == 0) {
            iF = f(bArr, i7, i9, 0, true);
        }
        if (iF != -1) {
            this.f6869d += (long) iF;
        }
        return iF;
    }

    @Override // R0.o
    public final void readFully(byte[] bArr, int i7, int i9) throws EOFException, InterruptedIOException {
        readFully(bArr, i7, i9, false);
    }

    @Override // R0.o
    public final void resetPeekPosition() {
        this.f6871f = 0;
    }

    @Override // R0.o
    public final void skipFully(int i7) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f6872g, i7);
        g(iMin);
        int iF = iMin;
        while (iF < i7 && iF != -1) {
            byte[] bArr = this.f6866a;
            iF = f(bArr, -iF, Math.min(i7, bArr.length + iF), iF, false);
        }
        if (iF != -1) {
            this.f6869d += (long) iF;
        }
    }

    @Override // R0.o
    public final boolean readFully(byte[] bArr, int i7, int i9, boolean z3) throws EOFException, InterruptedIOException {
        int iMin;
        int i10 = this.f6872g;
        if (i10 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i10, i9);
            System.arraycopy(this.f6870e, 0, bArr, i7, iMin);
            g(iMin);
        }
        int iF = iMin;
        while (iF < i9 && iF != -1) {
            iF = f(bArr, i7, i9, iF, z3);
        }
        if (iF != -1) {
            this.f6869d += (long) iF;
        }
        return iF != -1;
    }

    @Override // R0.o
    public final void peekFully(byte[] bArr, int i7, int i9) {
        peekFully(bArr, i7, i9, false);
    }
}
