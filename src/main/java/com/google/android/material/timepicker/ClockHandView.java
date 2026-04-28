package com.google.android.material.timepicker;

import M.AbstractC0561e0;
import R5.k;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes3.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f20458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f20463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f20464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20466i;
    public boolean j;
    public double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20468m;

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f20458a = new ValueAnimator();
        this.f20460c = new ArrayList();
        Paint paint = new Paint();
        this.f20463f = paint;
        this.f20464g = new RectF();
        this.f20468m = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.j, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        AbstractC3777b.x(context, R.attr.motionDurationLong2, 200);
        AbstractC3777b.y(context, R.attr.motionEasingEmphasizedInterpolator, D5.a.f1466b);
        this.f20467l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f20461d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f20465h = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f20462e = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i7) {
        return i7 == 2 ? Math.round(this.f20467l * 0.66f) : this.f20467l;
    }

    public final void b(float f5) {
        ValueAnimator valueAnimator = this.f20458a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f10 = f5 % 360.0f;
        this.f20466i = f10;
        this.k = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.f20468m);
        float fCos = (((float) Math.cos(this.k)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.k))) + height;
        float f11 = this.f20461d;
        this.f20464g.set(fCos - f11, fSin - f11, fCos + f11, fSin + f11);
        Iterator it = this.f20460c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f20456q - f10) > 0.001f) {
                clockFaceView.f20456q = f10;
                clockFaceView.j();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f5 = width;
        float fA = a(this.f20468m);
        float fCos = (((float) Math.cos(this.k)) * fA) + f5;
        float f10 = height;
        float fSin = (fA * ((float) Math.sin(this.k))) + f10;
        Paint paint = this.f20463f;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f20461d, paint);
        double dSin = Math.sin(this.k);
        paint.setStrokeWidth(this.f20465h);
        canvas.drawLine(f5, f10, width + ((int) (Math.cos(this.k) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f5, f10, this.f20462e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        if (this.f20458a.isRunning()) {
            return;
        }
        b(this.f20466i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y10 = motionEvent.getY();
        boolean z10 = false;
        if (actionMasked == 0) {
            this.j = false;
            z3 = true;
            z7 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z7 = this.j;
            if (this.f20459b) {
                this.f20468m = ((float) Math.hypot((double) (x3 - ((float) (getWidth() / 2))), (double) (y10 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + k.d(getContext(), 12) ? 2 : 1;
            }
            z3 = false;
        } else {
            z7 = false;
            z3 = false;
        }
        boolean z11 = this.j;
        int degrees = (int) Math.toDegrees(Math.atan2(y10 - (getHeight() / 2), x3 - (getWidth() / 2)));
        int i7 = degrees + 90;
        if (i7 < 0) {
            i7 = degrees + 450;
        }
        float f5 = i7;
        boolean z12 = this.f20466i != f5;
        if (z3 && z12) {
            z10 = true;
        } else if (z12 || z7) {
            b(f5);
            z10 = true;
        }
        this.j = z11 | z10;
        return true;
    }
}
