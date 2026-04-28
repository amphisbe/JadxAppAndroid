package com.google.android.material.behavior;

import D5.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k6.AbstractC3777b;
import z.AbstractC4735c;

/* JADX INFO: loaded from: classes3.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC4735c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f20082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f20083e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f20086h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f20079a = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20084f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20085g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // z.AbstractC4735c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        this.f20084f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f20080b = AbstractC3777b.x(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f20081c = AbstractC3777b.x(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f20082d = AbstractC3777b.y(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f1468d);
        this.f20083e = AbstractC3777b.y(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f1467c);
        return false;
    }

    @Override // z.AbstractC4735c
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f20079a;
        if (i7 > 0) {
            if (this.f20085g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f20086h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f20085g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw e.e(it);
            }
            this.f20086h = view.animate().translationY(this.f20084f).setInterpolator(this.f20083e).setDuration(this.f20081c).setListener(new G5.a(this, 0));
            return;
        }
        if (i7 >= 0 || this.f20085g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f20086h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f20085g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw e.e(it2);
        }
        this.f20086h = view.animate().translationY(0).setInterpolator(this.f20082d).setDuration(this.f20080b).setListener(new G5.a(this, 0));
    }

    @Override // z.AbstractC4735c
    public boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i9) {
        return i7 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
