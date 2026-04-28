package androidx.work.impl.background.systemalarm;

import U1.g;
import android.content.Intent;
import android.os.PowerManager;
import androidx.view.LifecycleService;
import androidx.work.r;
import b2.AbstractC0846k;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f10399c = r.e("SystemAlarmService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f10400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10401b;

    public final void a() {
        this.f10401b = true;
        r.c().a(f10399c, "All commands completed in dispatcher", new Throwable[0]);
        String str = AbstractC0846k.f10512a;
        HashMap map = new HashMap();
        WeakHashMap weakHashMap = AbstractC0846k.f10513b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                r.c().f(AbstractC0846k.f10512a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        g gVar = new g(this);
        this.f10400a = gVar;
        if (gVar.j != null) {
            r.c().b(g.k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            gVar.j = this;
        }
        this.f10401b = false;
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f10401b = true;
        this.f10400a.c();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i9) {
        super.onStartCommand(intent, i7, i9);
        if (this.f10401b) {
            r.c().d(f10399c, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f10400a.c();
            g gVar = new g(this);
            this.f10400a = gVar;
            if (gVar.j != null) {
                r.c().b(g.k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
            } else {
                gVar.j = this;
            }
            this.f10401b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f10400a.a(i9, intent);
        return 3;
    }
}
