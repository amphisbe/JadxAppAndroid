package b2;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f10543e = androidx.work.r.e("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f10544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10547d;

    public u() {
        r rVar = new r();
        rVar.f10540a = 0;
        this.f10545b = new HashMap();
        this.f10546c = new HashMap();
        this.f10547d = new Object();
        this.f10544a = Executors.newSingleThreadScheduledExecutor(rVar);
    }

    public final void a(String str, U1.e eVar) {
        synchronized (this.f10547d) {
            androidx.work.r.c().a(f10543e, "Starting timer for " + str, new Throwable[0]);
            b(str);
            t tVar = new t(this, str);
            this.f10545b.put(str, tVar);
            this.f10546c.put(str, eVar);
            this.f10544a.schedule(tVar, TTAdConstant.AD_MAX_EVENT_TIME, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.f10547d) {
            try {
                if (((t) this.f10545b.remove(str)) != null) {
                    androidx.work.r.c().a(f10543e, "Stopping timer for " + str, new Throwable[0]);
                    this.f10546c.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
