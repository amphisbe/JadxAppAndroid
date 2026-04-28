package O4;

import D2.y;
import F0.C0470q;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.H;
import com.facebook.internal.A;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivityCreated");
        d.f6126b.execute(new H4.a(5));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivityDestroyed");
        J4.d dVar = J4.d.f4355a;
        if (Y4.a.b(J4.d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            J4.g gVarA = J4.g.f4369f.a();
            if (!Y4.a.b(gVarA)) {
                try {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    gVarA.f4375e.remove(Integer.valueOf(activity.hashCode()));
                } catch (Throwable th) {
                    Y4.a.a(gVarA, th);
                }
            }
        } catch (Throwable th2) {
            Y4.a.a(J4.d.class, th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i7 = 0;
        Intrinsics.checkNotNullParameter(activity, "activity");
        B8.c cVar = E.f19623c;
        H h9 = H.f19426d;
        String str = d.f6125a;
        B8.c.o(h9, str, "onActivityPaused");
        AtomicInteger atomicInteger = d.f6129e;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        d.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM = L.m(activity);
        J4.d dVar = J4.d.f4355a;
        if (!Y4.a.b(J4.d.class)) {
            try {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (J4.d.f4360f.get()) {
                    J4.g.f4369f.a().c(activity);
                    J4.l lVar = J4.d.f4358d;
                    if (lVar != null && !Y4.a.b(lVar)) {
                        try {
                            if (((Activity) lVar.f4392b.get()) != null) {
                                try {
                                    Timer timer = lVar.f4393c;
                                    if (timer != null) {
                                        timer.cancel();
                                    }
                                    lVar.f4393c = null;
                                } catch (Exception e2) {
                                    Log.e(J4.l.f4390e, "Error unscheduling indexing job", e2);
                                }
                            }
                        } catch (Throwable th) {
                            Y4.a.a(lVar, th);
                        }
                    }
                    SensorManager sensorManager = J4.d.f4357c;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(J4.d.f4356b);
                    }
                }
            } catch (Throwable th2) {
                Y4.a.a(J4.d.class, th2);
            }
        }
        d.f6126b.execute(new b(jCurrentTimeMillis, strM, i7));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivityResumed");
        Intrinsics.checkNotNullParameter(activity, "activity");
        d.k = new WeakReference(activity);
        d.f6129e.incrementAndGet();
        d.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d.f6133i = jCurrentTimeMillis;
        String strM = L.m(activity);
        J4.d dVar = J4.d.f4355a;
        if (!Y4.a.b(J4.d.class)) {
            try {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (J4.d.f4360f.get()) {
                    J4.g.f4369f.a().a(activity);
                    Context applicationContext = activity.getApplicationContext();
                    String strB = v.b();
                    x xVarB = A.b(strB);
                    boolean zAreEqual = Intrinsics.areEqual(xVarB == null ? null : Boolean.valueOf(xVarB.f19758g), Boolean.TRUE);
                    J4.d dVar2 = J4.d.f4355a;
                    if (zAreEqual) {
                        SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                        if (sensorManager != null) {
                            J4.d.f4357c = sensorManager;
                            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                            J4.l lVar = new J4.l(activity);
                            J4.d.f4358d = lVar;
                            J4.m mVar = J4.d.f4356b;
                            C0470q c0470q = new C0470q(10, xVarB, strB);
                            if (!Y4.a.b(mVar)) {
                                try {
                                    mVar.f4395a = c0470q;
                                } catch (Throwable th) {
                                    Y4.a.a(mVar, th);
                                }
                            }
                            sensorManager.registerListener(mVar, defaultSensor, 2);
                            if (xVarB != null && xVarB.f19758g) {
                                lVar.c();
                            }
                        }
                    } else {
                        Y4.a.b(dVar2);
                    }
                    Y4.a.b(dVar2);
                }
            } catch (Throwable th2) {
                Y4.a.a(J4.d.class, th2);
            }
        }
        if (!Y4.a.b(H4.b.class)) {
            try {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    if (H4.b.f3831b) {
                        CopyOnWriteArraySet copyOnWriteArraySet = H4.d.f3833d;
                        if (!new HashSet(H4.d.a()).isEmpty()) {
                            HashMap map = H4.e.f3837e;
                            H4.b.c(activity);
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                Y4.a.a(H4.b.class, th3);
            }
        }
        S4.d.d(activity);
        M4.j.a();
        d.f6126b.execute(new a(activity.getApplicationContext(), strM, jCurrentTimeMillis));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        d.j++;
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivityStarted");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        B8.c cVar = E.f19623c;
        B8.c.o(H.f19426d, d.f6125a, "onActivityStopped");
        y yVar = com.facebook.appevents.h.f19512a;
        if (!Y4.a.b(com.facebook.appevents.h.class)) {
            try {
                com.facebook.appevents.h.f19513b.execute(new H4.a(15));
            } catch (Throwable th) {
                Y4.a.a(com.facebook.appevents.h.class, th);
            }
        }
        d.j--;
    }
}
