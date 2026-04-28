package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap f15460a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15461b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f15462c = new Handler();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15463d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f15464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f15465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f15466g;

    public interface a {
        void a(int i7, int i9);
    }

    public s4(View view) {
        this.f15464e = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            this.f15465f = null;
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.N0
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f13429a.b();
            }
        };
        this.f15465f = onPreDrawListener;
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        synchronized (this.f15461b) {
            try {
                this.f15463d = false;
                int iMin = -1;
                int iMax = -1;
                for (Map.Entry entry : this.f15460a.entrySet()) {
                    if (a((View) entry.getKey())) {
                        Integer num = (Integer) entry.getValue();
                        if (iMin == -1 && iMax == -1) {
                            iMin = num.intValue();
                            iMax = num.intValue();
                        } else {
                            iMin = Math.min(iMin, ((Integer) entry.getValue()).intValue());
                            iMax = Math.max(iMax, ((Integer) entry.getValue()).intValue());
                        }
                    }
                }
                a aVar = this.f15466g;
                if (aVar != null) {
                    aVar.a(iMin, iMax);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        if (this.f15463d) {
            return;
        }
        this.f15463d = true;
        this.f15462c.postDelayed(new M(this, 8), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b() {
        d();
        return true;
    }

    public void a() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.f15466g = null;
        View view = (View) this.f15464e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f15465f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.f15464e.clear();
        }
    }

    public void b(View view) {
        synchronized (this.f15461b) {
            this.f15460a.remove(view);
        }
    }

    public void a(a aVar) {
        this.f15466g = aVar;
    }

    public void a(View view, int i7) {
        synchronized (this.f15461b) {
            this.f15460a.put(view, Integer.valueOf(i7));
            d();
        }
    }

    private boolean a(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
