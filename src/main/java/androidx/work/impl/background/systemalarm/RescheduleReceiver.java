package androidx.work.impl.background.systemalarm;

import S1.l;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10398a = r.e("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r.c().a(f10398a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            l lVarB = l.b(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (l.f7212l) {
                try {
                    lVarB.f7221i = pendingResultGoAsync;
                    if (lVarB.f7220h) {
                        pendingResultGoAsync.finish();
                        lVarB.f7221i = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException e2) {
            r.c().b(f10398a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
        }
    }
}
