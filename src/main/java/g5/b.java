package G5;

import M.AbstractC0561e0;
import Y1.h;
import android.view.View;
import android.view.ViewParent;
import b6.f;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g0.AbstractC3497d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC3497d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3253b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f3254c;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f3254c = swipeDismissBehavior;
    }

    @Override // g0.AbstractC3497d
    public final int clampViewPositionHorizontal(View view, int i7, int i9) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean z3 = view.getLayoutDirection() == 1;
        int i10 = this.f3254c.f20091e;
        if (i10 == 0) {
            if (z3) {
                width = this.f3252a - view.getWidth();
                width2 = this.f3252a;
            } else {
                width = this.f3252a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i10 != 1) {
            width = this.f3252a - view.getWidth();
            width2 = view.getWidth() + this.f3252a;
        } else if (z3) {
            width = this.f3252a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f3252a - view.getWidth();
            width2 = this.f3252a;
        }
        return Math.min(Math.max(width, i7), width2);
    }

    @Override // g0.AbstractC3497d
    public final int clampViewPositionVertical(View view, int i7, int i9) {
        return view.getTop();
    }

    @Override // g0.AbstractC3497d
    public final int getViewHorizontalDragRange(View view) {
        return view.getWidth();
    }

    @Override // g0.AbstractC3497d
    public final void onViewCaptured(View view, int i7) {
        this.f3253b = i7;
        this.f3252a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f3254c;
            swipeDismissBehavior.f20090d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f20090d = false;
        }
    }

    @Override // g0.AbstractC3497d
    public final void onViewDragStateChanged(int i7) {
        Z6.a aVar = this.f3254c.f20088b;
        if (aVar != null) {
            f fVar = (f) aVar.f8862b;
            if (i7 == 0) {
                h.v().F(fVar.f11784t);
            } else if (i7 == 1 || i7 == 2) {
                h.v().D(fVar.f11784t);
            }
        }
    }

    @Override // g0.AbstractC3497d
    public final void onViewPositionChanged(View view, int i7, int i9, int i10, int i11) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f3254c;
        float f5 = width * swipeDismissBehavior.f20092f;
        float width2 = view.getWidth() * swipeDismissBehavior.f20093g;
        float fAbs = Math.abs(i7 - this.f3252a);
        if (fAbs <= f5) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f5) / (width2 - f5))), 1.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    @Override // g0.AbstractC3497d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewReleased(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f3253b = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 1
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.f3254c
            r4 = 0
            if (r1 == 0) goto L39
            java.util.WeakHashMap r5 = M.AbstractC0561e0.f5514a
            int r5 = r9.getLayoutDirection()
            if (r5 != r2) goto L1a
            r5 = r2
            goto L1b
        L1a:
            r5 = r4
        L1b:
            int r6 = r3.f20091e
            r7 = 2
            if (r6 != r7) goto L21
            goto L55
        L21:
            if (r6 != 0) goto L2d
            if (r5 == 0) goto L2a
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L69
            goto L55
        L2a:
            if (r1 <= 0) goto L69
            goto L55
        L2d:
            if (r6 != r2) goto L69
            if (r5 == 0) goto L34
            if (r1 <= 0) goto L69
            goto L55
        L34:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L69
            goto L55
        L39:
            int r1 = r9.getLeft()
            int r5 = r8.f3252a
            int r1 = r1 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            r3.getClass()
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r1 = java.lang.Math.abs(r1)
            if (r1 < r5) goto L69
        L55:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L64
            int r10 = r9.getLeft()
            int r0 = r8.f3252a
            if (r10 >= r0) goto L62
            goto L64
        L62:
            int r0 = r0 + r11
            goto L6c
        L64:
            int r10 = r8.f3252a
            int r0 = r10 - r11
            goto L6c
        L69:
            int r0 = r8.f3252a
            r2 = r4
        L6c:
            g0.e r10 = r3.f20087a
            int r11 = r9.getTop()
            boolean r10 = r10.o(r0, r11)
            if (r10 == 0) goto L83
            G5.c r10 = new G5.c
            r10.<init>(r3, r9, r2)
            java.util.WeakHashMap r11 = M.AbstractC0561e0.f5514a
            r9.postOnAnimation(r10)
            goto L8c
        L83:
            if (r2 == 0) goto L8c
            Z6.a r10 = r3.f20088b
            if (r10 == 0) goto L8c
            r10.J(r9)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.b.onViewReleased(android.view.View, float, float):void");
    }

    @Override // g0.AbstractC3497d
    public final boolean tryCaptureView(View view, int i7) {
        int i9 = this.f3253b;
        return (i9 == -1 || i9 == i7) && this.f3254c.w(view);
    }
}
