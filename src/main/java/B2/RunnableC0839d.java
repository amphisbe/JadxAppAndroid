package b2;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.w;
import java.util.HashSet;

/* JADX INFO: renamed from: b2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0839d implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f10493c = androidx.work.r.e("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S1.e f10494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qc.c f10495b = new qc.c((byte) 0, 21);

    public RunnableC0839d(S1.e eVar) {
        this.f10494a = eVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(S1.e r20) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.RunnableC0839d.a(S1.e):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        qc.c cVar = this.f10495b;
        S1.e eVar = this.f10494a;
        try {
            if (S1.e.v(eVar, new HashSet())) {
                throw new IllegalStateException("WorkContinuation has cycles (" + eVar + ")");
            }
            S1.l lVar = eVar.f7193b;
            WorkDatabase workDatabase = lVar.f7215c;
            workDatabase.c();
            try {
                boolean zA = a(eVar);
                workDatabase.n();
                if (zA) {
                    AbstractC0842g.a(lVar.f7213a, RescheduleReceiver.class, true);
                    S1.d.a(lVar.f7214b, lVar.f7215c, lVar.f7217e);
                }
                cVar.x(w.f10434f8);
            } finally {
                workDatabase.j();
            }
        } catch (Throwable th) {
            cVar.x(new androidx.work.t(th));
        }
    }
}
