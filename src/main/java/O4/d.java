package O4;

import android.app.Application;
import com.facebook.internal.C3012t;
import com.facebook.internal.r;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f6126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile ScheduledFuture f6127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f6128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f6129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile m f6130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f6131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f6132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f6133i;
    public static int j;
    public static WeakReference k;

    static {
        String canonicalName = d.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f6125a = canonicalName;
        f6126b = Executors.newSingleThreadScheduledExecutor();
        f6128d = new Object();
        f6129e = new AtomicInteger(0);
        f6131g = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (f6128d) {
            try {
                if (f6127c != null && (scheduledFuture = f6127c) != null) {
                    scheduledFuture.cancel(false);
                }
                f6127c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final UUID b() {
        m mVar;
        if (f6130f == null || (mVar = f6130f) == null) {
            return null;
        }
        return mVar.f6149c;
    }

    public static final void c(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (f6131g.compareAndSet(false, true)) {
            C3012t c3012t = C3012t.f19738a;
            C3012t.a(new B4.b(12), r.CodelessEvents);
            f6132h = str;
            application.registerActivityLifecycleCallbacks(new c());
        }
    }
}
