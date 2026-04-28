package dc;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f31259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f31260d;

    public u(RandomAccessFile randomAccessFile) {
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.f31259c = new ReentrantLock();
        this.f31260d = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f31259c;
        reentrantLock.lock();
        try {
            if (this.f31257a) {
                return;
            }
            this.f31257a = true;
            if (this.f31258b != 0) {
                return;
            }
            synchronized (this) {
                this.f31260d.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long d() {
        long length;
        ReentrantLock reentrantLock = this.f31259c;
        reentrantLock.lock();
        try {
            if (this.f31257a) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.f31260d.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final C3341l f(long j) {
        ReentrantLock reentrantLock = this.f31259c;
        reentrantLock.lock();
        try {
            if (this.f31257a) {
                throw new IllegalStateException("closed");
            }
            this.f31258b++;
            reentrantLock.unlock();
            return new C3341l(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
