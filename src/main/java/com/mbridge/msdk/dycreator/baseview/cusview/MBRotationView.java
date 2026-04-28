package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class MBRotationView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f24706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f24707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24714i;
    private int j;
    private float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f24715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Runnable f24719p;

    public MBRotationView(Context context) {
        super(context);
        this.f24710e = 40;
        this.f24711f = 20;
        this.f24712g = 0;
        this.f24713h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.f24715l = 0.9f;
        this.f24716m = true;
        this.f24717n = false;
        this.f24718o = false;
        this.f24719p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void b(Canvas canvas) {
        int height = getHeight() / 2;
        int i7 = ((this.f24712g * this.f24708c) / 2) / this.f24710e;
        a(canvas, i7, height, 0);
        a(canvas, i7, height, 1);
        if (Math.abs(this.f24712g) > this.f24710e / 2) {
            a(canvas, i7, height, 3);
            a(canvas, i7, height, 2);
        } else {
            a(canvas, i7, height, 2);
            a(canvas, i7, height, 3);
        }
    }

    private int c(int i7) {
        int i9;
        int i10;
        int i11;
        if (i7 == 0) {
            i9 = this.f24718o ? this.f24713h - 2 : this.f24713h + 2;
        } else if (i7 != 1) {
            if (i7 != 2) {
                i9 = i7 != 3 ? 0 : this.f24713h;
            } else if (this.f24718o) {
                i10 = this.f24713h;
                i9 = i10 - 1;
            } else {
                i11 = this.f24713h;
                i9 = i11 + 1;
            }
        } else if (this.f24718o) {
            i11 = this.f24713h;
            i9 = i11 + 1;
        } else {
            i10 = this.f24713h;
            i9 = i10 - 1;
        }
        int childCount = i9 % getChildCount();
        return childCount >= 0 ? childCount : getChildCount() + childCount;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.f24717n) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int i12 = i10 - i7;
        float f5 = i12;
        float f10 = this.k;
        int i13 = (int) (((1.0f - f10) * f5) / 2.0f);
        int i14 = i11 - i9;
        float f11 = i14;
        float f12 = this.f24715l;
        int i15 = (int) (((1.0f - f12) * f11) / 2.0f);
        this.f24708c = (int) (f11 * f12);
        this.f24709d = (int) (f5 * f10);
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            childAt.layout(i13, i15, i12 - i13, i14 - i15);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i17 = layoutParams.width;
            int i18 = this.f24709d;
            if (i17 != i18) {
                layoutParams.width = i18;
                layoutParams.height = this.f24708c;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z3) {
        if (z3) {
            postDelayed(this.f24719p, 1000 / this.f24711f);
        }
        this.f24716m = z3;
    }

    public void setHeightRatio(float f5) {
        this.f24715l = f5;
    }

    public void setRotateV(boolean z3) {
        this.f24717n = z3;
        invalidate();
    }

    public void setWidthRatio(float f5) {
        this.k = f5;
    }

    private void a() {
        this.f24706a = new Camera();
        this.f24707b = new Matrix();
        setWillNotDraw(false);
    }

    private void a(Canvas canvas) {
        int width = getWidth() / 2;
        int i7 = ((this.f24712g * this.f24709d) / 2) / this.f24710e;
        b(canvas, i7, width, 0);
        b(canvas, i7, width, 1);
        if (Math.abs(this.f24712g) > this.f24710e / 2) {
            b(canvas, i7, width, 3);
            b(canvas, i7, width, 2);
        } else {
            b(canvas, i7, width, 2);
            b(canvas, i7, width, 3);
        }
    }

    private void b(int i7, int i9, int i10) {
        float f5 = (-i7) / 2.0f;
        if (i10 == 0) {
            this.f24706a.translate(0.0f, f5, 0.0f);
            float f10 = -i9;
            this.f24706a.rotateX(f10);
            this.f24706a.translate(0.0f, f5, 0.0f);
            this.f24706a.translate(0.0f, f5, 0.0f);
            this.f24706a.rotateX(f10);
            this.f24706a.translate(0.0f, f5, 0.0f);
            return;
        }
        if (i10 == 1) {
            this.f24706a.translate(0.0f, f5, 0.0f);
            this.f24706a.rotateX(i9);
            this.f24706a.translate(0.0f, f5, 0.0f);
        } else if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            this.f24706a.rotateX(0.0f);
        } else {
            this.f24706a.translate(0.0f, f5, 0.0f);
            this.f24706a.rotateX(-i9);
            this.f24706a.translate(0.0f, f5, 0.0f);
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24710e = 40;
        this.f24711f = 20;
        this.f24712g = 0;
        this.f24713h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.f24715l = 0.9f;
        this.f24716m = true;
        this.f24717n = false;
        this.f24718o = false;
        this.f24719p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void a(Canvas canvas, int i7, int i9, int i10) {
        canvas.save();
        this.f24706a.save();
        this.f24707b.reset();
        float f5 = i7;
        this.f24706a.translate(0.0f, f5, 0.0f);
        this.f24706a.rotateX(this.f24712g);
        this.f24706a.translate(0.0f, f5, 0.0f);
        if (i7 == 0) {
            if (this.f24718o) {
                b(this.f24708c, this.f24710e, i10);
            } else {
                b(-this.f24708c, -this.f24710e, i10);
            }
        } else if (i7 > 0) {
            b(this.f24708c, this.f24710e, i10);
        } else if (i7 < 0) {
            b(-this.f24708c, -this.f24710e, i10);
        }
        this.f24706a.getMatrix(this.f24707b);
        this.f24706a.restore();
        this.f24707b.preTranslate((-getWidth()) / 2, -i9);
        this.f24707b.postTranslate(getWidth() / 2, i9);
        canvas.concat(this.f24707b);
        View childAt = getChildAt(c(i10));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (getChildCount() == 0) {
            return;
        }
        int i7 = this.f24712g - 1;
        this.f24712g = i7;
        this.f24714i = this.f24713h;
        a(i7);
        if (this.f24716m) {
            postDelayed(this.f24719p, 1000 / this.f24711f);
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24710e = 40;
        this.f24711f = 20;
        this.f24712g = 0;
        this.f24713h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.f24715l = 0.9f;
        this.f24716m = true;
        this.f24717n = false;
        this.f24718o = false;
        this.f24719p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void b(Canvas canvas, int i7, int i9, int i10) {
        canvas.save();
        this.f24706a.save();
        this.f24707b.reset();
        float f5 = i7;
        this.f24706a.translate(f5, 0.0f, 0.0f);
        this.f24706a.rotateY(this.f24712g);
        this.f24706a.translate(f5, 0.0f, 0.0f);
        if (i7 == 0) {
            if (this.f24718o) {
                a(this.f24709d, this.f24710e, i10);
            } else {
                a(-this.f24709d, -this.f24710e, i10);
            }
        } else if (i7 > 0) {
            a(this.f24709d, this.f24710e, i10);
        } else if (i7 < 0) {
            a(-this.f24709d, -this.f24710e, i10);
        }
        this.f24706a.getMatrix(this.f24707b);
        this.f24706a.restore();
        this.f24707b.preTranslate(-i9, (-getHeight()) / 2);
        this.f24707b.postTranslate(i9, getHeight() / 2);
        canvas.concat(this.f24707b);
        View childAt = getChildAt(c(i10));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    private void a(int i7) {
        int i9 = this.f24710e;
        int i10 = this.f24714i - (i7 / i9);
        this.f24712g = i7 % i9;
        b(i10);
        invalidate();
    }

    private void a(int i7, int i9, int i10) {
        if (i10 == 0) {
            float f5 = (-i7) / 2;
            this.f24706a.translate(f5, 0.0f, 0.0f);
            float f10 = -i9;
            this.f24706a.rotateY(f10);
            this.f24706a.translate(f5, 0.0f, 0.0f);
            this.f24706a.translate(f5, 0.0f, 0.0f);
            this.f24706a.rotateY(f10);
            this.f24706a.translate(f5, 0.0f, 0.0f);
            return;
        }
        if (i10 == 1) {
            float f11 = i7 / 2;
            this.f24706a.translate(f11, 0.0f, 0.0f);
            this.f24706a.rotateY(i9);
            this.f24706a.translate(f11, 0.0f, 0.0f);
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            this.f24706a.rotateY(0.0f);
        } else {
            float f12 = (-i7) / 2;
            this.f24706a.translate(f12, 0.0f, 0.0f);
            this.f24706a.rotateY(-i9);
            this.f24706a.translate(f12, 0.0f, 0.0f);
        }
    }

    private void b(int i7) {
        int iC;
        this.f24713h = i7;
        if (Math.abs(this.f24712g) > this.f24710e / 2) {
            iC = c(2);
        } else {
            iC = c(3);
        }
        if (this.j != iC) {
            this.j = iC;
        }
    }
}
