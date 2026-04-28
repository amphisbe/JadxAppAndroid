package S1;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class h extends D1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7199c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f7200d;

    public h(Context context, int i7, int i9) {
        super(i7, i9);
        this.f7200d = context;
    }

    @Override // D1.a
    public final void a(H1.c cVar) {
        switch (this.f7199c) {
            case 0:
                if (this.f1229b >= 10) {
                    cVar.m(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f7200d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                cVar.l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f7200d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j9 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    cVar.d();
                    try {
                        cVar.m(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        cVar.m(new Object[]{"reschedule_needed", Long.valueOf(j9)});
                        sharedPreferences.edit().clear().apply();
                        cVar.s();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i7 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i9 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    cVar.d();
                    try {
                        cVar.m(new Object[]{"next_job_scheduler_id", Integer.valueOf(i7)});
                        cVar.m(new Object[]{"next_alarm_manager_id", Integer.valueOf(i9)});
                        sharedPreferences2.edit().clear().apply();
                        cVar.s();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public h(Context context) {
        super(9, 10);
        this.f7200d = context;
    }
}
