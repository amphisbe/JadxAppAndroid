package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.d1;
import com.mbridge.msdk.foundation.tools.p0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f26509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<View> f26510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f26511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f26512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f26513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26515g;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            c.this.b();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.c$c, reason: collision with other inner class name */
    public class RunnableC0237c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f26518a;

        public RunnableC0237c(View view) {
            this.f26518a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewTreeObserver viewTreeObserver = this.f26518a.getViewTreeObserver();
            if (viewTreeObserver == null || viewTreeObserver.isAlive()) {
                c.this.f26509a = new WeakReference(viewTreeObserver);
                if (c.this.f26511c != null) {
                    viewTreeObserver.addOnPreDrawListener(c.this.f26511c);
                }
            }
        }
    }

    public interface d {
        void a(ArrayList<View> arrayList, ArrayList<View> arrayList2);
    }

    public c(List<View> list, d dVar, Handler handler, int i7) {
        ArrayList arrayList = new ArrayList();
        this.f26510b = arrayList;
        this.f26511c = null;
        this.f26512d = dVar;
        this.f26513e = handler;
        this.f26515g = i7;
        if (list != null) {
            this.f26510b = list;
        } else {
            arrayList.clear();
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f26514f = false;
            List<View> list = this.f26510b;
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            for (int i7 = 0; i7 < this.f26510b.size(); i7++) {
                View view = this.f26510b.get(i7);
                if (b(view)) {
                    arrayList.add(view);
                } else {
                    arrayList2.add(view);
                }
            }
            d dVar = this.f26512d;
            if (dVar != null) {
                dVar.a(arrayList, arrayList2);
            }
            if (arrayList.size() > 0) {
                a();
            }
            arrayList.clear();
            arrayList2.clear();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f26514f) {
            return;
        }
        Handler handler = this.f26513e;
        if (handler != null) {
            if (this.f26515g == 1) {
                d();
            } else {
                handler.postDelayed(new b(), 100L);
            }
        }
        this.f26514f = true;
    }

    private void c() {
        try {
            b();
        } catch (Throwable th) {
            p0.b("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.f26511c = new a();
        } catch (Throwable th2) {
            p0.b("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    public void a(View view) {
        View viewA;
        View view2;
        if (view != null) {
            viewA = f.a(view.getContext(), view);
            this.f26510b.add(view);
        } else {
            List<View> list = this.f26510b;
            viewA = null;
            if (list != null && list.size() > 0) {
                for (int i7 = 0; i7 < this.f26510b.size() && ((view2 = this.f26510b.get(i7)) == null || (viewA = f.a(view2.getContext(), view2)) == null); i7++) {
                }
            }
        }
        if (viewA == null) {
            return;
        }
        viewA.post(new RunnableC0237c(viewA));
    }

    private boolean b(View view) {
        return !d1.a(view, this.f26515g);
    }

    public void a() {
        try {
            this.f26514f = false;
            WeakReference<ViewTreeObserver> weakReference = this.f26509a;
            if (weakReference != null && weakReference.get() != null) {
                ViewTreeObserver viewTreeObserver = this.f26509a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f26511c);
                }
                this.f26509a.clear();
            }
            this.f26512d = null;
            this.f26511c = null;
            List<View> list = this.f26510b;
            if (list != null) {
                list.clear();
            }
            this.f26510b = null;
        } catch (Throwable unused) {
        }
    }
}
