package b2;

import a2.C0698c;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: renamed from: b2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0841f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase f10501a;

    public /* synthetic */ C0841f(WorkDatabase workDatabase) {
        this.f10501a = workDatabase;
    }

    public int a(int i7) {
        WorkDatabase workDatabase;
        int i9;
        synchronized (C0841f.class) {
            try {
                workDatabase = this.f10501a;
                workDatabase.c();
                Long lU = workDatabase.q().u("next_job_scheduler_id");
                i9 = 0;
                int iIntValue = lU != null ? lU.intValue() : 0;
                workDatabase.q().y(new C0698c("next_job_scheduler_id", iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
                workDatabase.n();
                workDatabase.j();
                if (iIntValue < 0 || iIntValue > i7) {
                    this.f10501a.q().y(new C0698c("next_job_scheduler_id", 1));
                } else {
                    i9 = iIntValue;
                }
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            } finally {
            }
        }
        return i9;
    }
}
