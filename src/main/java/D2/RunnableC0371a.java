package D2;

import android.os.Process;

/* JADX INFO: renamed from: D2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0371a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f1264b;

    public /* synthetic */ RunnableC0371a(Runnable runnable, int i7) {
        this.f1263a = i7;
        this.f1264b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1263a) {
            case 0:
                Process.setThreadPriority(10);
                this.f1264b.run();
                break;
            case 1:
                try {
                    this.f1264b.run();
                } catch (Exception e2) {
                    com.facebook.appevents.i.e("Executor", "Background execution failure.", e2);
                    return;
                }
                break;
            default:
                this.f1264b.run();
                break;
        }
    }

    public String toString() {
        switch (this.f1263a) {
            case 2:
                return this.f1264b.toString();
            default:
                return super.toString();
        }
    }
}
