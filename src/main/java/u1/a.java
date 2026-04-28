package U1;

import S1.l;
import a2.C0698c;
import a2.C0699d;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
import androidx.work.r;
import b2.C0841f;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7723a = r.e("Alarms");

    public static void a(Context context, int i7, String str) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service = PendingIntent.getService(context, i7, b.a(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        r.c().a(f7723a, "Cancelling existing alarm with (workSpecId, systemId) (" + str + ", " + i7 + ")", new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void b(Context context, l lVar, String str, long j) {
        int iIntValue;
        WorkDatabase workDatabase = lVar.f7215c;
        a2.f fVarR = workDatabase.r();
        C0699d c0699dV = fVarR.v(str);
        if (c0699dV != null) {
            a(context, c0699dV.f9072b, str);
            int i7 = c0699dV.f9072b;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            PendingIntent service = PendingIntent.getService(context, i7, b.a(context, str), 201326592);
            if (alarmManager != null) {
                alarmManager.setExact(0, j, service);
                return;
            }
            return;
        }
        synchronized (C0841f.class) {
            workDatabase.c();
            try {
                Long lU = workDatabase.q().u("next_alarm_manager_id");
                iIntValue = lU != null ? lU.intValue() : 0;
                workDatabase.q().y(new C0698c("next_alarm_manager_id", iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
                workDatabase.n();
                workDatabase.j();
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            }
        }
        fVarR.w(new C0699d(str, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, b.a(context, str), 201326592);
        if (alarmManager2 != null) {
            alarmManager2.setExact(0, j, service2);
        }
    }
}
