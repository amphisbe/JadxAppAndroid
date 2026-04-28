package com.applovin.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1087c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13726a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f13727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference f13728c;

    public C1087c(Context context) {
        this.f13727b = new WeakReference(null);
        this.f13728c = new WeakReference(null);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.f13727b = new WeakReference(activity);
            if (activity.hasWindowFocus()) {
                this.f13728c = this.f13727b;
            }
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    public Activity a() {
        return (Activity) this.f13728c.get();
    }

    public Activity b() {
        return (Activity) this.f13727b.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f13728c = new WeakReference(null);
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        this.f13727b = weakReference;
        this.f13728c = weakReference;
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityStarted(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Iterator it = new ArrayList(this.f13726a).iterator();
        while (it.hasNext()) {
            ((AbstractC1085b) it.next()).onActivityStopped(activity);
        }
    }

    public void a(AbstractC1085b abstractC1085b) {
        this.f13726a.add(abstractC1085b);
    }

    public void b(AbstractC1085b abstractC1085b) {
        this.f13726a.remove(abstractC1085b);
    }
}
