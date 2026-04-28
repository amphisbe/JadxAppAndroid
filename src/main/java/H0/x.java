package H0;

import L0.K;
import android.os.SystemClock;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class x implements R0.o, R0.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3697b;

    public /* synthetic */ x(long j, Object obj) {
        this.f3696a = j;
        this.f3697b = obj;
    }

    @Override // R0.o
    public void advancePeekPosition(int i7) {
        ((R0.k) this.f3697b).c(i7, false);
    }

    public void c(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f3697b) == null) {
            this.f3697b = exc;
            this.f3696a = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.f3696a) {
            Exception exc2 = (Exception) this.f3697b;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.f3697b;
            this.f3697b = null;
            throw exc3;
        }
    }

    @Override // R0.p
    public void endTracks() {
        ((K) this.f3697b).endTracks();
    }

    @Override // R0.o
    public long getLength() {
        return ((R0.k) this.f3697b).f6868c - this.f3696a;
    }

    @Override // R0.o
    public long getPeekPosition() {
        return ((R0.k) this.f3697b).getPeekPosition() - this.f3696a;
    }

    @Override // R0.o
    public long getPosition() {
        return ((R0.k) this.f3697b).f6869d - this.f3696a;
    }

    @Override // R0.p
    public void h(R0.B b8) {
        ((K) this.f3697b).h(new V0.c(this, b8));
    }

    @Override // R0.o
    public boolean peekFully(byte[] bArr, int i7, int i9, boolean z3) {
        return ((R0.k) this.f3697b).peekFully(bArr, 0, i9, z3);
    }

    @Override // y0.InterfaceC4647i
    public int read(byte[] bArr, int i7, int i9) {
        return ((R0.k) this.f3697b).read(bArr, i7, i9);
    }

    @Override // R0.o
    public boolean readFully(byte[] bArr, int i7, int i9, boolean z3) {
        return ((R0.k) this.f3697b).readFully(bArr, 0, i9, z3);
    }

    @Override // R0.o
    public void resetPeekPosition() {
        ((R0.k) this.f3697b).f6871f = 0;
    }

    @Override // R0.o
    public void skipFully(int i7) throws EOFException, InterruptedIOException {
        ((R0.k) this.f3697b).skipFully(i7);
    }

    @Override // R0.p
    public R0.E track(int i7, int i9) {
        return ((K) this.f3697b).track(i7, i9);
    }

    public x(R0.k kVar, long j) {
        this.f3697b = kVar;
        A0.b.e(kVar.f6869d >= j);
        this.f3696a = j;
    }

    @Override // R0.o
    public void peekFully(byte[] bArr, int i7, int i9) {
        ((R0.k) this.f3697b).peekFully(bArr, i7, i9, false);
    }

    @Override // R0.o
    public void readFully(byte[] bArr, int i7, int i9) throws EOFException, InterruptedIOException {
        ((R0.k) this.f3697b).readFully(bArr, i7, i9, false);
    }
}
