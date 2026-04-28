package J;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4182a;

    public h(Runnable runnable, String str, int i7) {
        super(runnable, str);
        this.f4182a = i7;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f4182a);
        super.run();
    }
}
