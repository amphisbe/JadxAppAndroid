package U1;

import S1.l;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.r;
import b2.AbstractC0846k;
import b2.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class g implements S1.a {
    public static final String k = r.e("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a2.f f7745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f7746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S1.b f7747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f7748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f7749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f7750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f7751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Intent f7752i;
    public SystemAlarmService j;

    public g(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f7744a = applicationContext;
        this.f7749f = new b(applicationContext);
        this.f7746c = new u();
        l lVarB = l.b(systemAlarmService);
        this.f7748e = lVarB;
        S1.b bVar = lVarB.f7218f;
        this.f7747d = bVar;
        this.f7745b = lVarB.f7216d;
        bVar.a(this);
        this.f7751h = new ArrayList();
        this.f7752i = null;
        this.f7750g = new Handler(Looper.getMainLooper());
    }

    public final void a(int i7, Intent intent) {
        r rVarC = r.c();
        String str = k;
        rVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i7)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            r.c().f(str, "Unknown command. Ignoring", new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.f7751h) {
                try {
                    Iterator it = this.f7751h.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i7);
        synchronized (this.f7751h) {
            try {
                boolean zIsEmpty = this.f7751h.isEmpty();
                this.f7751h.add(intent);
                if (zIsEmpty) {
                    f();
                }
            } finally {
            }
        }
    }

    public final void b() {
        if (this.f7750g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void c() {
        r.c().a(k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f7747d.d(this);
        ScheduledExecutorService scheduledExecutorService = this.f7746c.f10544a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.j = null;
    }

    public final void d(Runnable runnable) {
        this.f7750g.post(runnable);
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        String str2 = b.f7724d;
        Intent intent = new Intent(this.f7744a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z3);
        d(new I5.a(this, 0, 1, intent));
    }

    public final void f() {
        b();
        PowerManager.WakeLock wakeLockA = AbstractC0846k.a(this.f7744a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f7748e.f7216d.p(new f(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
