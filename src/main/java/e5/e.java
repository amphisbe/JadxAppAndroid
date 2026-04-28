package E5;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C6.c f2350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f2351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f2356i;

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i7) {
        z(coordinatorLayout, view, i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // z.AbstractC4735c
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        View view2;
        int iFindPointerIndex;
        if (this.f2355h < 0) {
            this.f2355h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f2352e) {
            int i7 = this.f2353f;
            if (i7 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i7)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f2354g) > this.f2355h) {
                this.f2354g = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f2353f = -1;
            int x3 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).f20061n;
            boolean z3 = (weakReference == null || !((view2 = (View) weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.o(view, x3, y11);
            this.f2352e = z3;
            if (z3) {
                this.f2354g = y11;
                this.f2353f = motionEvent.getPointerId(0);
                if (this.f2356i == null) {
                    this.f2356i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f2351d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f2351d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f2356i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // z.AbstractC4735c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(androidx.coordinatorlayout.widget.CoordinatorLayout r22, android.view.View r23, android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E5.e.v(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract int y();

    public abstract int z(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10);
}
