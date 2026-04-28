package n;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f34664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f34665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f34666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f34667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34669f;

    public a1(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f34668e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f34665b = rect3;
        Rect rect4 = new Rect();
        this.f34667d = rect4;
        Rect rect5 = new Rect();
        this.f34666c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i7 = -scaledTouchSlop;
        rect4.inset(i7, i7);
        rect5.set(rect2);
        this.f34664a = view;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z7;
        int x3 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z7 = this.f34669f;
                if (z7 && !this.f34667d.contains(x3, y10)) {
                    z10 = z7;
                    z3 = false;
                }
            } else {
                if (action == 3) {
                    z7 = this.f34669f;
                    this.f34669f = false;
                }
                z3 = true;
                z10 = false;
            }
            z10 = z7;
            z3 = true;
        } else if (this.f34665b.contains(x3, y10)) {
            this.f34669f = true;
            z3 = true;
        } else {
            z3 = true;
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        Rect rect = this.f34666c;
        View view = this.f34664a;
        if (!z3 || rect.contains(x3, y10)) {
            motionEvent.setLocation(x3 - rect.left, y10 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
