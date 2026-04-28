package com.applovin.impl;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f16007a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f16011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f16012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WeakReference f16013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f16014h;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f16016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f16017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f16018n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f16008b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f16009c = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference f16015i = new WeakReference(null);
    private WeakReference j = new WeakReference(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f16019o = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f16010d = new Handler(Looper.getMainLooper());

    public interface a {
        void onLogVisibilityImpression();
    }

    public t7(final View view, com.applovin.impl.sdk.k kVar, a aVar) {
        this.f16007a = kVar.O();
        this.f16014h = ((Long) kVar.a(l4.f14606w1)).longValue();
        this.f16013g = new WeakReference(view);
        this.f16011e = new E(21, this, new WeakReference(aVar));
        this.f16012f = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.O0
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f13432a.a(view);
            }
        };
    }

    private void c(View view) {
        View viewB = r7.b((View) this.f16013g.get());
        if (viewB == null) {
            viewB = r7.b(view);
        }
        if (viewB == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16007a.a("VisibilityTracker", "Unable to set view tree observer due to no root view.");
                return;
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f16015i = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnPreDrawListener(this.f16012f);
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f16007a.k("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(WeakReference weakReference) {
        View view = (View) this.f16013g.get();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View view2 = (View) this.j.get();
        if (viewGroup == null || view2 == null) {
            return;
        }
        if (!a(viewGroup, view2)) {
            a();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16007a.a("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
        }
        b();
        a aVar = (a) weakReference.get();
        if (aVar != null) {
            aVar.onLogVisibilityImpression();
        }
    }

    public void b() {
        synchronized (this.f16008b) {
            this.f16010d.removeMessages(0);
            b((View) this.f16013g.get());
            this.f16019o = Long.MIN_VALUE;
            this.j.clear();
        }
    }

    private boolean b(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || !view2.getGlobalVisibleRect(this.f16009c)) {
            return false;
        }
        long jPxToDp = AppLovinSdkUtils.pxToDp(view2.getContext(), this.f16009c.height()) * AppLovinSdkUtils.pxToDp(view2.getContext(), this.f16009c.width());
        if (jPxToDp < this.k) {
            return false;
        }
        if ((jPxToDp / (AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getHeight()) * AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getWidth()))) * 100.0f < this.f16016l) {
            return false;
        }
        return (((float) ((long) (this.f16009c.height() * this.f16009c.width()))) / ((float) ((long) (view2.getHeight() * view2.getWidth())))) * 100.0f >= this.f16017m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        a();
        b(view);
        return true;
    }

    public void a(y2 y2Var) {
        View viewL0;
        if (y2Var instanceof s2) {
            viewL0 = y2Var.y();
        } else if (!(y2Var instanceof u2)) {
            return;
        } else {
            viewL0 = ((u2) y2Var).l0();
        }
        a(y2Var.d0(), y2Var.f0(), y2Var.g0(), y2Var.h0(), viewL0);
    }

    private void b(View view) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f16015i.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f16012f);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.f16012f);
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f16007a.a("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f16007a.a("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.f16015i.clear();
    }

    public void a(int i7, float f5, float f10, long j, View view) {
        synchronized (this.f16008b) {
            try {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16007a.a("VisibilityTracker", "Tracking visibility for " + view);
                }
                b();
                WeakReference weakReference = new WeakReference(view);
                this.j = weakReference;
                this.k = i7;
                this.f16016l = f5;
                this.f16017m = f10;
                this.f16018n = j;
                c((View) weakReference.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a() {
        this.f16010d.postDelayed(this.f16011e, this.f16014h);
    }

    private boolean a(View view, View view2) {
        if (!b(view, view2)) {
            return false;
        }
        if (this.f16019o == Long.MIN_VALUE) {
            this.f16019o = SystemClock.uptimeMillis();
        }
        return SystemClock.uptimeMillis() - this.f16019o >= this.f16018n;
    }
}
