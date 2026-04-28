package b2;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: renamed from: b2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0845j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f10508d = androidx.work.r.e("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S1.l f10509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10511c;

    public RunnableC0845j(S1.l lVar, String str, boolean z3) {
        this.f10509a = lVar;
        this.f10510b = str;
        this.f10511c = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContainsKey;
        boolean zJ;
        S1.l lVar = this.f10509a;
        WorkDatabase workDatabase = lVar.f7215c;
        S1.b bVar = lVar.f7218f;
        D6.e eVarU = workDatabase.u();
        workDatabase.c();
        try {
            String str = this.f10510b;
            synchronized (bVar.k) {
                zContainsKey = bVar.f7187f.containsKey(str);
            }
            if (this.f10511c) {
                zJ = this.f10509a.f7218f.i(this.f10510b);
            } else {
                if (!zContainsKey && eVarU.i(this.f10510b) == 2) {
                    eVarU.q(1, this.f10510b);
                }
                zJ = this.f10509a.f7218f.j(this.f10510b);
            }
            androidx.work.r.c().a(f10508d, "StopWorkRunnable for " + this.f10510b + "; Processor.stopWork = " + zJ, new Throwable[0]);
            workDatabase.n();
            workDatabase.j();
        } catch (Throwable th) {
            workDatabase.j();
            throw th;
        }
    }
}
