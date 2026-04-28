package dc;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: dc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3331b extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C3334e c3334eC;
        while (true) {
            try {
                reentrantLock = C3334e.f31214h;
                reentrantLock.lock();
                try {
                    c3334eC = T8.a.c();
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused) {
            }
            if (c3334eC == C3334e.f31216l) {
                C3334e.f31216l = null;
                return;
            } else {
                reentrantLock.unlock();
                if (c3334eC != null) {
                    c3334eC.j();
                }
            }
        }
    }
}
