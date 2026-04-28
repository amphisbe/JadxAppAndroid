package com.applovin.adview;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import com.applovin.impl.h2;
import com.applovin.impl.r1;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinFullscreenAdViewObserver implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lifecycle f13354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h2 f13355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f13356c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r1 f13357d;

    public AppLovinFullscreenAdViewObserver(Lifecycle lifecycle, h2 h2Var) {
        this.f13354a = lifecycle;
        this.f13355b = h2Var;
        lifecycle.addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f13354a.removeObserver(this);
        h2 h2Var = this.f13355b;
        if (h2Var != null) {
            h2Var.a();
            this.f13355b = null;
        }
        r1 r1Var = this.f13357d;
        if (r1Var != null) {
            r1Var.a("lifecycle_on_destroy");
            this.f13357d.s();
            this.f13357d = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        r1 r1Var = this.f13357d;
        if (r1Var != null) {
            r1Var.t();
            this.f13357d.w();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        r1 r1Var;
        if (this.f13356c.getAndSet(false) || (r1Var = this.f13357d) == null) {
            return;
        }
        r1Var.u();
        this.f13357d.b(0L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        r1 r1Var = this.f13357d;
        if (r1Var != null) {
            r1Var.v();
        }
    }

    public void setPresenter(r1 r1Var) {
        this.f13357d = r1Var;
    }
}
