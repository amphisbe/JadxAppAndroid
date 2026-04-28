package com.google.android.material.snackbar;

import R0.G;
import Y1.h;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b6.AbstractC0979e;
import b6.C0978d;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes3.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f20317i;

    public BaseTransientBottomBar$Behavior() {
        G g10 = new G(8, false);
        this.f20092f = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f20093g = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f20091e = 0;
        this.f20317i = g10;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, z.AbstractC4735c
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        G g10 = this.f20317i;
        g10.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                h.v().F((C0978d) g10.f6803b);
            }
        } else if (coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            h.v().D((C0978d) g10.f6803b);
        }
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean w(View view) {
        this.f20317i.getClass();
        return view instanceof AbstractC0979e;
    }
}
