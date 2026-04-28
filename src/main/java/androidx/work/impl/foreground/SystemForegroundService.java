package androidx.work.impl.foreground;

import C6.c;
import S1.l;
import Z1.b;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.view.LifecycleService;
import androidx.work.r;
import b2.C0836a;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f10406e = r.e("SystemFgService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f10407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f10409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NotificationManager f10410d;

    public final void a() {
        this.f10407a = new Handler(Looper.getMainLooper());
        this.f10410d = (NotificationManager) getApplicationContext().getSystemService("notification");
        b bVar = new b(getApplicationContext());
        this.f10409c = bVar;
        if (bVar.j == null) {
            bVar.j = this;
        } else {
            r.c().b(b.k, "A callback already exists.", new Throwable[0]);
        }
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f10409c.g();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i9) {
        super.onStartCommand(intent, i7, i9);
        boolean z3 = this.f10408b;
        String str = f10406e;
        if (z3) {
            r.c().d(str, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f10409c.g();
            a();
            this.f10408b = false;
        }
        if (intent == null) {
            return 3;
        }
        b bVar = this.f10409c;
        bVar.getClass();
        String action = intent.getAction();
        boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = b.k;
        l lVar = bVar.f8737b;
        if (zEquals) {
            r.c().d(str2, String.format("Started foreground service %s", intent), new Throwable[0]);
            int i10 = 11;
            bVar.f8738c.p(new c(i10, bVar, lVar.f7215c, intent.getStringExtra("KEY_WORKSPEC_ID")));
            bVar.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            bVar.d(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            r.c().d(str2, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            UUID uuidFromString = UUID.fromString(stringExtra);
            lVar.getClass();
            lVar.f7216d.p(new C0836a(lVar, uuidFromString));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        r.c().d(str2, "Stopping foreground service", new Throwable[0]);
        SystemForegroundService systemForegroundService = bVar.j;
        if (systemForegroundService == null) {
            return 3;
        }
        systemForegroundService.f10408b = true;
        r.c().a(str, "All commands completed.", new Throwable[0]);
        systemForegroundService.stopForeground(true);
        systemForegroundService.stopSelf();
        return 3;
    }
}
