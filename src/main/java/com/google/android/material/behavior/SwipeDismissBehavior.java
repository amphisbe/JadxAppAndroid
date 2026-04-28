package com.google.android.material.behavior;

import G5.b;
import M.AbstractC0561e0;
import N.d;
import R1.q;
import Z6.a;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.C3498e;
import java.util.WeakHashMap;
import z.AbstractC4735c;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC4735c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3498e f20087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f20088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20091e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f20092f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f20093g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f20094h = new b(this);

    @Override // z.AbstractC4735c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.f20089c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f20089c = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f20089c = false;
        }
        if (!zO) {
            return false;
        }
        if (this.f20087a == null) {
            this.f20087a = new C3498e(coordinatorLayout.getContext(), coordinatorLayout, this.f20094h);
        }
        return !this.f20090d && this.f20087a.p(motionEvent);
    }

    @Override // z.AbstractC4735c
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            AbstractC0561e0.l(1048576, view);
            AbstractC0561e0.i(0, view);
            if (w(view)) {
                AbstractC0561e0.n(view, d.j, new q(this, 11));
            }
        }
        return false;
    }

    @Override // z.AbstractC4735c
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f20087a == null) {
            return false;
        }
        if (this.f20090d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f20087a.j(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
