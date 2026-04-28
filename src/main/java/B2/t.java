package b2;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f10541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10542b;

    public t(u uVar, String str) {
        this.f10541a = uVar;
        this.f10542b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f10541a.f10547d) {
            try {
                if (((t) this.f10541a.f10545b.remove(this.f10542b)) != null) {
                    s sVar = (s) this.f10541a.f10546c.remove(this.f10542b);
                    if (sVar != null) {
                        String str = this.f10542b;
                        androidx.work.r.c().a(U1.e.j, "Exceeded time limits on execution for " + str, new Throwable[0]);
                        ((U1.e) sVar).d();
                    }
                } else {
                    androidx.work.r.c().a("WrkTimerRunnable", "Timer with " + this.f10542b + " is already marked as complete.", new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
