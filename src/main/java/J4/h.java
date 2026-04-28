package J4;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.c f4376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f4377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f4378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View.OnTouchListener f4379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4380e;

    public h(K4.c mapping, View rootView, View hostView) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.f4376a = mapping;
        this.f4377b = new WeakReference(hostView);
        this.f4378c = new WeakReference(rootView);
        this.f4379d = K4.g.f(hostView);
        this.f4380e = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        View view2 = (View) this.f4378c.get();
        View view3 = (View) this.f4377b.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            c.c(this.f4376a, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.f4379d;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
