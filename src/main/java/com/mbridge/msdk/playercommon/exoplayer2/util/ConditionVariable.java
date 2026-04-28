package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes3.dex */
public final class ConditionVariable {
    private boolean isOpen;

    public synchronized void block() throws InterruptedException {
        while (!this.isOpen) {
            wait();
        }
    }

    public synchronized boolean close() {
        boolean z3;
        z3 = this.isOpen;
        this.isOpen = false;
        return z3;
    }

    public synchronized boolean open() {
        if (this.isOpen) {
            return false;
        }
        this.isOpen = true;
        notifyAll();
        return true;
    }

    public synchronized boolean block(long j) throws InterruptedException {
        boolean z3;
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        long j9 = j + jElapsedRealtime;
        while (true) {
            z3 = this.isOpen;
            if (z3 || jElapsedRealtime >= j9) {
                break;
            }
            wait(j9 - jElapsedRealtime);
            jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        }
        return z3;
    }
}
