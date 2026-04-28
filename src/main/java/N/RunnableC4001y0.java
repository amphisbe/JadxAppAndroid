package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: n.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4001y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC4003z0 f34843b;

    public /* synthetic */ RunnableC4001y0(AbstractViewOnTouchListenerC4003z0 abstractViewOnTouchListenerC4003z0, int i7) {
        this.f34842a = i7;
        this.f34843b = abstractViewOnTouchListenerC4003z0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34842a) {
            case 0:
                ViewParent parent = this.f34843b.f34850d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                AbstractViewOnTouchListenerC4003z0 abstractViewOnTouchListenerC4003z0 = this.f34843b;
                abstractViewOnTouchListenerC4003z0.a();
                View view = abstractViewOnTouchListenerC4003z0.f34850d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC4003z0.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC4003z0.f34853g = true;
                    break;
                }
                break;
        }
    }
}
