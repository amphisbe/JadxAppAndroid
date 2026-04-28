package B;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: B.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330g implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f391d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f392e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f393f = false;

    public C0330g(Activity activity) {
        this.f389b = activity;
        this.f390c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f389b == activity) {
            this.f389b = null;
            this.f392e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f392e || this.f393f || this.f391d) {
            return;
        }
        Object obj = this.f388a;
        try {
            Object obj2 = AbstractC0331h.f396c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f390c) {
                AbstractC0331h.f400g.postAtFrontOfQueue(new j6.b(3, AbstractC0331h.f395b.get(activity), obj2));
                this.f393f = true;
                this.f388a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f389b == activity) {
            this.f391d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
