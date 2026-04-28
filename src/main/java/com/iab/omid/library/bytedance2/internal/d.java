package com.iab.omid.library.bytedance2.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f20912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f20913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f20914c;

    public interface a {
        void a(boolean z3);
    }

    public void a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    public ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    public boolean c() {
        return this.f20913b;
    }

    public boolean d() {
        return false;
    }

    public void e() {
        this.f20912a = true;
        boolean zA = a();
        this.f20913b = zA;
        b(zA);
    }

    public void f() {
        this.f20912a = false;
        this.f20914c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        a(a());
    }

    public void a(a aVar) {
        this.f20914c = aVar;
    }

    public void b(boolean z3) {
    }

    private void a(boolean z3) {
        if (this.f20913b != z3) {
            this.f20913b = z3;
            if (this.f20912a) {
                b(z3);
                a aVar = this.f20914c;
                if (aVar != null) {
                    aVar.a(z3);
                }
            }
        }
    }

    private boolean a() {
        return b().importance == 100 || d();
    }
}
