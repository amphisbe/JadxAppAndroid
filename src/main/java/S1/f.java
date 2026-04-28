package S1;

import androidx.work.impl.WorkDatabase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static void a(H1.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.d();
        try {
            int i7 = WorkDatabase.f10388n;
            db2.l("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + (System.currentTimeMillis() - WorkDatabase.f10387m) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.s();
        } finally {
            db2.k();
        }
    }
}
