package g0;

import C1.p;
import M.AbstractC0561e0;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: g0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3498e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final androidx.viewpager.widget.a f32008v = new androidx.viewpager.widget.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32010b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f32012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f32013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f32014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f32015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f32016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f32017i;
    public int[] j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f32018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f32019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f32020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f32021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OverScroller f32022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC3497d f32023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f32024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f32025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ViewGroup f32026t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32011c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p f32027u = new p(this, 22);

    public C3498e(Context context, ViewGroup viewGroup, AbstractC3497d abstractC3497d) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC3497d == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f32026t = viewGroup;
        this.f32023q = abstractC3497d;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f32021o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f32010b = viewConfiguration.getScaledTouchSlop();
        this.f32019m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f32020n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f32022p = new OverScroller(context, f32008v);
    }

    public final void a() {
        this.f32011c = -1;
        float[] fArr = this.f32012d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f32013e, 0.0f);
            Arrays.fill(this.f32014f, 0.0f);
            Arrays.fill(this.f32015g, 0.0f);
            Arrays.fill(this.f32016h, 0);
            Arrays.fill(this.f32017i, 0);
            Arrays.fill(this.j, 0);
            this.k = 0;
        }
        VelocityTracker velocityTracker = this.f32018l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f32018l = null;
        }
    }

    public final void b(int i7, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f32026t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f32024r = view;
        this.f32011c = i7;
        this.f32023q.onViewCaptured(view, i7);
        n(1);
    }

    public final boolean c(View view, float f5, float f10) {
        if (view == null) {
            return false;
        }
        AbstractC3497d abstractC3497d = this.f32023q;
        boolean z3 = abstractC3497d.getViewHorizontalDragRange(view) > 0;
        boolean z7 = abstractC3497d.getViewVerticalDragRange(view) > 0;
        if (!z3 || !z7) {
            return z3 ? Math.abs(f5) > ((float) this.f32010b) : z7 && Math.abs(f10) > ((float) this.f32010b);
        }
        float f11 = (f10 * f10) + (f5 * f5);
        int i7 = this.f32010b;
        return f11 > ((float) (i7 * i7));
    }

    public final void d(int i7) {
        float[] fArr = this.f32012d;
        if (fArr != null) {
            int i9 = this.k;
            int i10 = 1 << i7;
            if ((i9 & i10) != 0) {
                fArr[i7] = 0.0f;
                this.f32013e[i7] = 0.0f;
                this.f32014f[i7] = 0.0f;
                this.f32015g[i7] = 0.0f;
                this.f32016h[i7] = 0;
                this.f32017i[i7] = 0;
                this.j[i7] = 0;
                this.k = (~i10) & i9;
            }
        }
    }

    public final int e(int i7, int i9, int i10) {
        if (i7 == 0) {
            return 0;
        }
        float width = this.f32026t.getWidth() / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i7) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int iAbs = Math.abs(i9);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i7) / i10) + 1.0f) * 256.0f), 600);
    }

    public final boolean f(boolean z3) {
        if (this.f32009a == 2) {
            OverScroller overScroller = this.f32022p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f32024r.getLeft();
            int top = currY - this.f32024r.getTop();
            if (left != 0) {
                View view = this.f32024r;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f32024r;
                WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f32023q.onViewPositionChanged(this.f32024r, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z3) {
                    this.f32026t.post(this.f32027u);
                } else {
                    n(0);
                }
            }
        }
        return this.f32009a == 2;
    }

    public final View g(int i7, int i9) {
        ViewGroup viewGroup = this.f32026t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(this.f32023q.getOrderedChildIndex(childCount));
            if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && i9 >= childAt.getTop() && i9 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i7, int i9, int i10, int i11) {
        float f5;
        float f10;
        float f11;
        float f12;
        int left = this.f32024r.getLeft();
        int top = this.f32024r.getTop();
        int i12 = i7 - left;
        int i13 = i9 - top;
        OverScroller overScroller = this.f32022p;
        int i14 = 0;
        if (i12 == 0 && i13 == 0) {
            overScroller.abortAnimation();
            n(0);
            return false;
        }
        View view = this.f32024r;
        int i15 = (int) this.f32020n;
        int i16 = (int) this.f32019m;
        int iAbs = Math.abs(i10);
        if (iAbs < i15) {
            i10 = 0;
        } else if (iAbs > i16) {
            i10 = i10 > 0 ? i16 : -i16;
        }
        int iAbs2 = Math.abs(i11);
        if (iAbs2 < i15) {
            i11 = i14;
        } else if (iAbs2 > i16) {
            if (i11 > 0) {
                i11 = i16;
            } else {
                i14 = -i16;
                i11 = i14;
            }
        }
        int iAbs3 = Math.abs(i12);
        int iAbs4 = Math.abs(i13);
        int iAbs5 = Math.abs(i10);
        int iAbs6 = Math.abs(i11);
        int i17 = iAbs5 + iAbs6;
        int i18 = iAbs3 + iAbs4;
        if (i10 != 0) {
            f5 = iAbs5;
            f10 = i17;
        } else {
            f5 = iAbs3;
            f10 = i18;
        }
        float f13 = f5 / f10;
        if (i11 != 0) {
            f11 = iAbs6;
            f12 = i17;
        } else {
            f11 = iAbs4;
            f12 = i18;
        }
        float f14 = f11 / f12;
        AbstractC3497d abstractC3497d = this.f32023q;
        overScroller.startScroll(left, top, i12, i13, (int) ((e(i13, i11, abstractC3497d.getViewVerticalDragRange(view)) * f14) + (e(i12, i10, abstractC3497d.getViewHorizontalDragRange(view)) * f13)));
        n(2);
        return true;
    }

    public final boolean i(int i7) {
        if ((this.k & (1 << i7)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i7 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void j(MotionEvent motionEvent) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f32018l == null) {
            this.f32018l = VelocityTracker.obtain();
        }
        this.f32018l.addMovement(motionEvent);
        int i9 = 0;
        if (actionMasked == 0) {
            float x3 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewG = g((int) x3, (int) y10);
            l(x3, y10, pointerId);
            r(pointerId, viewG);
            int i10 = this.f32016h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f32009a == 1) {
                k();
            }
            a();
            return;
        }
        AbstractC3497d abstractC3497d = this.f32023q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f32009a == 1) {
                    this.f32025s = true;
                    abstractC3497d.onViewReleased(this.f32024r, 0.0f, 0.0f);
                    this.f32025s = false;
                    if (this.f32009a == 1) {
                        n(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                l(x7, y11, pointerId2);
                if (this.f32009a == 0) {
                    r(pointerId2, g((int) x7, (int) y11));
                    int i11 = this.f32016h[pointerId2];
                    return;
                }
                int i12 = (int) x7;
                int i13 = (int) y11;
                View view = this.f32024r;
                if (view != null) {
                    i9 = (i12 < view.getLeft() || i12 >= view.getRight() || i13 < view.getTop() || i13 >= view.getBottom()) ? 0 : 1;
                }
                if (i9 != 0) {
                    r(pointerId2, this.f32024r);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f32009a == 1 && pointerId3 == this.f32011c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i9 >= pointerCount) {
                        i7 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i9);
                    if (pointerId4 != this.f32011c) {
                        View viewG2 = g((int) motionEvent.getX(i9), (int) motionEvent.getY(i9));
                        View view2 = this.f32024r;
                        if (viewG2 == view2 && r(pointerId4, view2)) {
                            i7 = this.f32011c;
                            break;
                        }
                    }
                    i9++;
                }
                if (i7 == -1) {
                    k();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f32009a == 1) {
            if (i(this.f32011c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f32011c);
                float x10 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f32014f;
                int i14 = this.f32011c;
                int i15 = (int) (x10 - fArr[i14]);
                int i16 = (int) (y12 - this.f32015g[i14]);
                int left = this.f32024r.getLeft() + i15;
                int top = this.f32024r.getTop() + i16;
                int left2 = this.f32024r.getLeft();
                int top2 = this.f32024r.getTop();
                if (i15 != 0) {
                    left = abstractC3497d.clampViewPositionHorizontal(this.f32024r, left, i15);
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    this.f32024r.offsetLeftAndRight(left - left2);
                }
                int i17 = left;
                if (i16 != 0) {
                    top = abstractC3497d.clampViewPositionVertical(this.f32024r, top, i16);
                    WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                    this.f32024r.offsetTopAndBottom(top - top2);
                }
                int i18 = top;
                if (i15 != 0 || i16 != 0) {
                    this.f32023q.onViewPositionChanged(this.f32024r, i17, i18, i17 - left2, i18 - top2);
                }
                m(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i9 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i9);
            if (i(pointerId5)) {
                float x11 = motionEvent.getX(i9);
                float y13 = motionEvent.getY(i9);
                float f5 = x11 - this.f32012d[pointerId5];
                float f10 = y13 - this.f32013e[pointerId5];
                Math.abs(f5);
                Math.abs(f10);
                int i19 = this.f32016h[pointerId5];
                Math.abs(f10);
                Math.abs(f5);
                int i20 = this.f32016h[pointerId5];
                Math.abs(f5);
                Math.abs(f10);
                int i21 = this.f32016h[pointerId5];
                Math.abs(f10);
                Math.abs(f5);
                int i22 = this.f32016h[pointerId5];
                if (this.f32009a != 1) {
                    View viewG3 = g((int) x11, (int) y13);
                    if (c(viewG3, f5, f10) && r(pointerId5, viewG3)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i9++;
        }
        m(motionEvent);
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f32018l;
        float f5 = this.f32019m;
        velocityTracker.computeCurrentVelocity(1000, f5);
        float xVelocity = this.f32018l.getXVelocity(this.f32011c);
        float f10 = this.f32020n;
        float fAbs = Math.abs(xVelocity);
        float f11 = 0.0f;
        if (fAbs < f10) {
            xVelocity = 0.0f;
        } else if (fAbs > f5) {
            xVelocity = xVelocity > 0.0f ? f5 : -f5;
        }
        float yVelocity = this.f32018l.getYVelocity(this.f32011c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f10) {
            if (fAbs2 > f5) {
                if (yVelocity <= 0.0f) {
                    f5 = -f5;
                }
                f11 = f5;
            } else {
                f11 = yVelocity;
            }
        }
        this.f32025s = true;
        this.f32023q.onViewReleased(this.f32024r, xVelocity, f11);
        this.f32025s = false;
        if (this.f32009a == 1) {
            n(0);
        }
    }

    public final void l(float f5, float f10, int i7) {
        float[] fArr = this.f32012d;
        if (fArr == null || fArr.length <= i7) {
            int i9 = i7 + 1;
            float[] fArr2 = new float[i9];
            float[] fArr3 = new float[i9];
            float[] fArr4 = new float[i9];
            float[] fArr5 = new float[i9];
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            int[] iArr3 = new int[i9];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f32013e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f32014f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f32015g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f32016h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f32017i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f32012d = fArr2;
            this.f32013e = fArr3;
            this.f32014f = fArr4;
            this.f32015g = fArr5;
            this.f32016h = iArr;
            this.f32017i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.f32012d;
        this.f32014f[i7] = f5;
        fArr9[i7] = f5;
        float[] fArr10 = this.f32013e;
        this.f32015g[i7] = f10;
        fArr10[i7] = f10;
        int[] iArr7 = this.f32016h;
        int i10 = (int) f5;
        int i11 = (int) f10;
        ViewGroup viewGroup = this.f32026t;
        int left = viewGroup.getLeft();
        int i12 = this.f32021o;
        int i13 = i10 < left + i12 ? 1 : 0;
        if (i11 < viewGroup.getTop() + i12) {
            i13 |= 4;
        }
        if (i10 > viewGroup.getRight() - i12) {
            i13 |= 2;
        }
        if (i11 > viewGroup.getBottom() - i12) {
            i13 |= 8;
        }
        iArr7[i7] = i13;
        this.k |= 1 << i7;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i7 = 0; i7 < pointerCount; i7++) {
            int pointerId = motionEvent.getPointerId(i7);
            if (i(pointerId)) {
                float x3 = motionEvent.getX(i7);
                float y10 = motionEvent.getY(i7);
                this.f32014f[pointerId] = x3;
                this.f32015g[pointerId] = y10;
            }
        }
    }

    public final void n(int i7) {
        this.f32026t.removeCallbacks(this.f32027u);
        if (this.f32009a != i7) {
            this.f32009a = i7;
            this.f32023q.onViewDragStateChanged(i7);
            if (this.f32009a == 0) {
                this.f32024r = null;
            }
        }
    }

    public final boolean o(int i7, int i9) {
        if (this.f32025s) {
            return h(i7, i9, (int) this.f32018l.getXVelocity(this.f32011c), (int) this.f32018l.getYVelocity(this.f32011c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.C3498e.p(android.view.MotionEvent):boolean");
    }

    public final boolean q(View view, int i7, int i9) {
        this.f32024r = view;
        this.f32011c = -1;
        boolean zH = h(i7, i9, 0, 0);
        if (!zH && this.f32009a == 0 && this.f32024r != null) {
            this.f32024r = null;
        }
        return zH;
    }

    public final boolean r(int i7, View view) {
        if (view == this.f32024r && this.f32011c == i7) {
            return true;
        }
        if (view == null || !this.f32023q.tryCaptureView(view, i7)) {
            return false;
        }
        this.f32011c = i7;
        b(i7, view);
        return true;
    }
}
