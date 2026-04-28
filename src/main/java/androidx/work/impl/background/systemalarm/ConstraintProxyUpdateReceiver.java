package androidx.work.impl.background.systemalarm;

import C6.c;
import S1.l;
import Z1.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10397a = r.e("ConstrntProxyUpdtRecvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            l.b(context).f7216d.p(new c(10, intent, context, goAsync(), false));
        } else {
            r.c().a(f10397a, a.l("Ignoring unknown action ", action), new Throwable[0]);
        }
    }
}
