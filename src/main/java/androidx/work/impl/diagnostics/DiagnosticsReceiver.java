package androidx.work.impl.diagnostics;

import S1.l;
import a2.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10405a = r.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String str = f10405a;
        r.c().a(str, "Requesting diagnostics", new Throwable[0]);
        try {
            l.b(context).a(new f(DiagnosticsWorker.class).h());
        } catch (IllegalStateException e2) {
            r.c().b(str, "WorkManager is not initialized", e2);
        }
    }
}
