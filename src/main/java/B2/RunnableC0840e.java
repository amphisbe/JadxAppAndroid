package b2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: b2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0840e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f10496d = androidx.work.r.e("ForceStopRunnable");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f10497e = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S1.l f10499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10500c = 0;

    public RunnableC0840e(Context context, S1.l lVar) {
        this.f10498a = context.getApplicationContext();
        this.f10499b = lVar;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i7 = I.b.b() ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i7);
        long jCurrentTimeMillis = System.currentTimeMillis() + f10497e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.RunnableC0840e.a():void");
    }

    public final boolean b() {
        androidx.work.b bVar = this.f10499b.f7214b;
        bVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f10496d;
        if (zIsEmpty) {
            androidx.work.r.c().a(str, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zA = AbstractC0843h.a(this.f10498a, bVar);
        androidx.work.r.c().a(str, "Is default app process = " + zA, new Throwable[0]);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = f10496d;
        S1.l lVar = this.f10499b;
        try {
            if (!b()) {
                return;
            }
            while (true) {
                S1.j.a(this.f10498a);
                androidx.work.r.c().a(str, "Performing cleanup operations.", new Throwable[0]);
                try {
                    a();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                    int i7 = this.f10500c + 1;
                    this.f10500c = i7;
                    if (i7 >= 3) {
                        androidx.work.r.c().b(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        lVar.f7214b.getClass();
                        throw illegalStateException;
                    }
                    androidx.work.r.c().a(str, "Retrying after " + (((long) i7) * 300), e2);
                    try {
                        Thread.sleep(((long) this.f10500c) * 300);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } finally {
            lVar.d();
        }
    }
}
