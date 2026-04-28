package dc;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3341l implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f31228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f31229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31230c;

    public C3341l(u fileHandle, long j) {
        Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
        this.f31228a = fileHandle;
        this.f31229b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f31230c) {
            return;
        }
        this.f31230c = true;
        u uVar = this.f31228a;
        ReentrantLock reentrantLock = uVar.f31259c;
        reentrantLock.lock();
        try {
            int i7 = uVar.f31258b - 1;
            uVar.f31258b = i7;
            if (i7 == 0) {
                if (uVar.f31257a) {
                    synchronized (uVar) {
                        uVar.f31260d.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) {
        long j9;
        long j10;
        int i7;
        int i9;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f31230c) {
            throw new IllegalStateException("closed");
        }
        u uVar = this.f31228a;
        long j11 = this.f31229b;
        uVar.getClass();
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        long j12 = j + j11;
        long j13 = j11;
        while (true) {
            if (j13 >= j12) {
                break;
            }
            E eK = sink.K(1);
            byte[] array = eK.f31187a;
            int i10 = eK.f31189c;
            int iMin = (int) Math.min(j12 - j13, 8192 - i10);
            synchronized (uVar) {
                Intrinsics.checkNotNullParameter(array, "array");
                uVar.f31260d.seek(j13);
                i7 = 0;
                while (true) {
                    if (i7 >= iMin) {
                        break;
                    }
                    int i11 = uVar.f31260d.read(array, i10, iMin - i7);
                    if (i11 != -1) {
                        i7 += i11;
                    } else if (i7 == 0) {
                        i9 = -1;
                        i7 = -1;
                    }
                }
                i9 = -1;
            }
            if (i7 == i9) {
                if (eK.f31188b == eK.f31189c) {
                    sink.f31222a = eK.a();
                    F.a(eK);
                }
                if (j11 == j13) {
                    j10 = -1;
                    j9 = -1;
                }
            } else {
                eK.f31189c += i7;
                long j14 = i7;
                j13 += j14;
                sink.f31223b += j14;
            }
        }
        j9 = j13 - j11;
        j10 = -1;
        if (j9 != j10) {
            this.f31229b += j9;
        }
        return j9;
    }

    @Override // dc.J
    public final L timeout() {
        return L.f31200d;
    }
}
