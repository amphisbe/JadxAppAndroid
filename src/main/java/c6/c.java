package C6;

import E4.C0412j;
import E5.e;
import I7.g;
import M.t0;
import M.x0;
import R0.G;
import S1.l;
import S1.m;
import a2.j;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.q;
import androidx.work.r;
import b2.AbstractC0842g;
import b9.f;
import c2.k;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.appbar.AppBarLayout;
import f9.C3476c;
import io.objectbox.BoxStore;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import v6.C4526a;
import y7.h;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f962d;

    public /* synthetic */ c(int i7) {
        this.f959a = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar;
        OverScroller overScroller;
        Object objCall = null;
        boolean zBooleanValue = true;
        switch (this.f959a) {
            case 0:
                d dVar = (d) this.f962d;
                C4526a c4526a = (C4526a) this.f960b;
                dVar.b(c4526a, (TaskCompletionSource) this.f961c);
                ((AtomicInteger) dVar.f971i.f8936b).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(dVar.f964b, dVar.a()) * (60000.0d / dVar.f963a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + c4526a.f38209b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 1:
                synchronized (((ArrayDeque) this.f962d)) {
                    break;
                }
                return;
            case 2:
                View view = (View) this.f961c;
                if (view == null || (overScroller = (eVar = (e) this.f962d).f2351d) == null) {
                    return;
                }
                boolean zComputeScrollOffset = overScroller.computeScrollOffset();
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f960b;
                if (zComputeScrollOffset) {
                    eVar.A(coordinatorLayout, view, eVar.f2351d.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) eVar).G(coordinatorLayout, appBarLayout);
                if (appBarLayout.f20045l) {
                    appBarLayout.g(appBarLayout.h(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                    return;
                }
                return;
            case 3:
                ((g) this.f962d).getClass();
                g.b((WebView) this.f960b, (String) this.f961c);
                return;
            case 4:
                try {
                    objCall = ((J.c) this.f960b).call();
                    break;
                } catch (Exception unused2) {
                }
                ((Handler) this.f962d).post(new j6.b(5, (J.d) this.f961c, objCall));
                return;
            case 5:
                t0.h((View) this.f960b, (qc.c) this.f961c);
                ((ValueAnimator) this.f962d).start();
                return;
            case 6:
                try {
                    zBooleanValue = ((Boolean) ((k) this.f962d).get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused3) {
                }
                ((S1.b) this.f960b).e((String) this.f961c, zBooleanValue);
                return;
            case 7:
                k kVar = (k) this.f961c;
                m mVar = (m) this.f962d;
                try {
                    ((k) this.f960b).get();
                    r.c().a(m.f7222t, "Starting work for " + mVar.f7227e.f9086c, new Throwable[0]);
                    j6.c cVarStartWork = mVar.f7228f.startWork();
                    mVar.f7238r = cVarStartWork;
                    kVar.k(cVarStartWork);
                    return;
                } catch (Throwable th) {
                    kVar.j(th);
                    return;
                }
            case 8:
                String str2 = (String) this.f961c;
                m mVar2 = (m) this.f962d;
                try {
                    try {
                        q qVar = (q) ((k) this.f960b).get();
                        if (qVar == null) {
                            r.c().b(m.f7222t, mVar2.f7227e.f9086c + " returned a null result. Treating it as a failure.", new Throwable[0]);
                        } else {
                            r.c().a(m.f7222t, String.format("%s returned a %s result.", mVar2.f7227e.f9086c, qVar), new Throwable[0]);
                            mVar2.f7230h = qVar;
                        }
                        break;
                    } catch (InterruptedException e2) {
                        e = e2;
                        r.c().b(m.f7222t, str2 + " failed because it threw an exception/error", e);
                    } catch (CancellationException e10) {
                        r.c().d(m.f7222t, str2 + " was cancelled", e10);
                    } catch (ExecutionException e11) {
                        e = e11;
                        r.c().b(m.f7222t, str2 + " failed because it threw an exception/error", e);
                    }
                    mVar2.b();
                    return;
                } catch (Throwable th2) {
                    mVar2.b();
                    throw th2;
                }
            case 9:
                ((S7.g) this.f962d).getClass();
                S7.g.b((WebView) this.f960b, (String) this.f961c);
                return;
            case 10:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f962d;
                Context context = (Context) this.f961c;
                Intent intent = (Intent) this.f960b;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    r.c().a(ConstraintProxyUpdateReceiver.f10397a, "Updating proxies: BatteryNotLowProxy enabled (" + booleanExtra + "), BatteryChargingProxy enabled (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy enabled (" + booleanExtra4 + ")", new Throwable[0]);
                    AbstractC0842g.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    AbstractC0842g.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    AbstractC0842g.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    AbstractC0842g.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 11:
                j jVarL = ((WorkDatabase) this.f960b).u().l((String) this.f961c);
                if (jVarL == null || !jVarL.b()) {
                    return;
                }
                synchronized (((Z1.b) this.f962d).f8739d) {
                    ((Z1.b) this.f962d).f8742g.put((String) this.f961c, jVarL);
                    ((Z1.b) this.f962d).f8743h.add(jVarL);
                    Z1.b bVar = (Z1.b) this.f962d;
                    bVar.f8744i.b(bVar.f8743h);
                    break;
                }
                return;
            case 12:
                ((f) this.f960b).a(new G(this, 6));
                return;
            case 13:
                ((f) this.f960b).a(new V6.c(this, 22));
                return;
            case 14:
                ((l) this.f960b).f7218f.g((String) this.f961c, (a2.f) this.f962d);
                return;
            case 15:
                if (Y4.a.b(this)) {
                    return;
                }
                try {
                    com.facebook.applinks.a.x((Context) this.f960b, (String) this.f961c, (C0412j) this.f962d);
                    return;
                } catch (Throwable th3) {
                    Y4.a.a(this, th3);
                    return;
                }
            case 16:
                ((C3476c) this.f960b).a(new Z6.a(this, 9));
                return;
            case 17:
                ((C3476c) this.f960b).a(new G(this, 13));
                return;
            default:
                ((h) this.f962d).getClass();
                h.b((WebView) this.f960b, (String) this.f961c);
                return;
        }
    }

    public /* synthetic */ c(int i7, Object obj, Object obj2, Object obj3) {
        this.f959a = i7;
        this.f962d = obj;
        this.f960b = obj2;
        this.f961c = obj3;
    }

    public /* synthetic */ c(int i7, Object obj, Object obj2, Object obj3, boolean z3) {
        this.f959a = i7;
        this.f960b = obj;
        this.f961c = obj2;
        this.f962d = obj3;
    }

    public c(BoxStore boxStore) {
        this.f959a = 1;
        HashMap map = new HashMap();
        ic.b bVar = new ic.b();
        bVar.f33265a = map;
        this.f961c = bVar;
        this.f962d = new ArrayDeque();
        this.f960b = boxStore;
    }

    public c(View view, x0 x0Var, qc.c cVar, ValueAnimator valueAnimator) {
        this.f959a = 5;
        this.f960b = view;
        this.f961c = cVar;
        this.f962d = valueAnimator;
    }
}
