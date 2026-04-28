package I7;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4088d;

    private void b(boolean z3) {
    }

    private void c(boolean z3) {
    }

    private void d(boolean z3) {
    }

    private final void f(Activity activity, Bundle bundle) {
    }

    private final void g(Activity activity, Bundle bundle) {
    }

    private final void h(Activity activity, Bundle bundle) {
    }

    private final void i(Activity activity) {
    }

    private final void j(Activity activity) {
    }

    private final void k(Activity activity) {
    }

    private final void l(Activity activity) {
    }

    private final void m(Activity activity) {
    }

    private final void n(Activity activity) {
    }

    private final void o(Activity activity) {
    }

    private final void p(Activity activity) {
    }

    private final void q(Activity activity) {
    }

    private final void r(Activity activity, Bundle bundle) {
    }

    private final void s(Activity activity, Bundle bundle) {
    }

    private final void t(Activity activity, Bundle bundle) {
    }

    public void a(boolean z3) {
        int i7 = this.f4085a;
    }

    public boolean e() {
        switch (this.f4085a) {
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i7 = this.f4085a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i7 = this.f4085a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i7 = this.f4085a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i7 = this.f4085a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i7 = this.f4085a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f4085a) {
            case 0:
                if (!this.f4087c) {
                    this.f4087c = true;
                    if (this.f4086b) {
                        a(true);
                        d dVar = (d) this.f4088d;
                        if (dVar != null) {
                            dVar.a(true);
                        }
                    }
                }
                break;
            case 1:
                if (!this.f4087c) {
                    this.f4087c = true;
                    if (this.f4086b) {
                        a(true);
                        S7.d dVar2 = (S7.d) this.f4088d;
                        if (dVar2 != null) {
                            dVar2.a(true);
                        }
                    }
                }
                break;
            default:
                if (!this.f4087c) {
                    this.f4087c = true;
                    if (this.f4086b) {
                        a(true);
                        y7.d dVar3 = (y7.d) this.f4088d;
                        if (dVar3 != null) {
                            dVar3.a(true);
                        }
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f4085a) {
            case 0:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                boolean z3 = runningAppProcessInfo.importance == 100 || e();
                if (this.f4087c != z3) {
                    this.f4087c = z3;
                    if (this.f4086b) {
                        a(z3);
                        d dVar = (d) this.f4088d;
                        if (dVar != null) {
                            dVar.a(z3);
                        }
                    }
                }
                break;
            case 1:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo2);
                boolean z7 = runningAppProcessInfo2.importance == 100 || e();
                if (this.f4087c != z7) {
                    this.f4087c = z7;
                    if (this.f4086b) {
                        a(z7);
                        S7.d dVar2 = (S7.d) this.f4088d;
                        if (dVar2 != null) {
                            dVar2.a(z7);
                        }
                    }
                }
                break;
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo3 = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo3);
                boolean z10 = runningAppProcessInfo3.importance == 100 || e();
                if (this.f4087c != z10) {
                    this.f4087c = z10;
                    if (this.f4086b) {
                        a(z10);
                        y7.d dVar3 = (y7.d) this.f4088d;
                        if (dVar3 != null) {
                            dVar3.a(z10);
                        }
                    }
                }
                break;
        }
    }
}
