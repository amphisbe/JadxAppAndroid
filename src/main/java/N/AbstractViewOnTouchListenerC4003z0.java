package n;

import android.view.View;
import android.view.ViewConfiguration;
import m.InterfaceC3873D;

/* JADX INFO: renamed from: n.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC4003z0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f34850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RunnableC4001y0 f34851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC4001y0 f34852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f34855i = new int[2];

    public AbstractViewOnTouchListenerC4003z0(View view) {
        this.f34850d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f34847a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f34848b = tapTimeout;
        this.f34849c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC4001y0 runnableC4001y0 = this.f34852f;
        View view = this.f34850d;
        if (runnableC4001y0 != null) {
            view.removeCallbacks(runnableC4001y0);
        }
        RunnableC4001y0 runnableC4001y02 = this.f34851e;
        if (runnableC4001y02 != null) {
            view.removeCallbacks(runnableC4001y02);
        }
    }

    public abstract InterfaceC3873D b();

    public abstract boolean c();

    public boolean d() {
        InterfaceC3873D interfaceC3873DB = b();
        if (interfaceC3873DB == null || !interfaceC3873DB.b()) {
            return true;
        }
        interfaceC3873DB.dismiss();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.AbstractViewOnTouchListenerC4003z0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f34853g = false;
        this.f34854h = -1;
        RunnableC4001y0 runnableC4001y0 = this.f34851e;
        if (runnableC4001y0 != null) {
            this.f34850d.removeCallbacks(runnableC4001y0);
        }
    }
}
