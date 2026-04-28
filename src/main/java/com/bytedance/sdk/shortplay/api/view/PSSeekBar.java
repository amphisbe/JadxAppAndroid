package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.p;

/* JADX INFO: loaded from: classes2.dex */
public class PSSeekBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f19102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f19103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f19104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f19105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f19106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19110i;
    private int j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f19113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f19114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OnSeekBarChangeListener f19116q;

    public interface OnSeekBarChangeListener {
        void onProgressChanged(int i7, boolean z3);

        void onStartTrackingTouch(PSSeekBar pSSeekBar);

        void onStopTrackingTouch(PSSeekBar pSSeekBar);
    }

    public PSSeekBar(Context context) {
        super(context);
        this.f19104c = new RectF();
        this.f19105d = new RectF();
        this.f19102a = 0.0f;
        this.f19103b = 0.0f;
        a();
    }

    private void a() {
        int iA = p.a(getContext(), 2);
        this.f19111l = iA;
        this.f19107f = iA;
        this.f19112m = iA * 2;
        this.f19106e = new Paint();
        this.f19110i = Color.parseColor("#33FFFFFF");
        this.j = Color.parseColor("#CCFFFFFF");
        this.f19115p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private void b() {
        int i7;
        float f5;
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0 || (i7 = this.f19108g) == 0) {
            return;
        }
        float f10 = 1.0f;
        float f11 = (this.f19109h * 1.0f) / i7;
        if (f11 < 0.0f) {
            f10 = 0.0f;
        } else if (f11 <= 1.0f) {
            f10 = f11;
        }
        RectF rectF = this.f19104c;
        float f12 = height;
        int i9 = this.f19107f;
        float f13 = width;
        rectF.set(0.0f, (f12 - (i9 / 2.0f)) - i9, f13, f12 - (i9 / 2.0f));
        RectF rectF2 = this.f19105d;
        int i10 = this.f19107f;
        rectF2.set(0.0f, (f12 - (i10 / 2.0f)) - i10, f13 * f10, f12 - (i10 / 2.0f));
        float f14 = this.f19105d.right;
        this.f19102a = f14;
        int i11 = this.f19107f;
        if (f14 >= i11) {
            if (f14 > width - i11) {
                f5 = width - i11;
            }
            this.f19103b = height - i11;
        }
        f5 = i11;
        this.f19102a = f5;
        this.f19103b = height - i11;
    }

    public int getProgress() {
        return this.f19109h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f19106e.setColor(this.f19110i);
        RectF rectF = this.f19104c;
        int i7 = this.f19107f;
        canvas.drawRoundRect(rectF, i7, i7, this.f19106e);
        this.f19106e.setColor(this.j);
        RectF rectF2 = this.f19105d;
        int i9 = this.f19107f;
        canvas.drawRoundRect(rectF2, i9, i9, this.f19106e);
        canvas.drawCircle(this.f19102a, this.f19103b, this.f19107f, this.f19106e);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r5.f19108g
            r1 = 0
            if (r0 > 0) goto L6
            return r1
        L6:
            float r0 = r6.getX()
            float r2 = r6.getY()
            int r6 = r6.getAction()
            r3 = 1
            if (r6 == 0) goto L6c
            if (r6 == r3) goto L5d
            r4 = 2
            if (r6 == r4) goto L1e
            r0 = 3
            if (r6 == r0) goto L5d
            goto L70
        L1e:
            boolean r6 = r5.k
            if (r6 != 0) goto L4a
            float r6 = r5.f19113n
            float r6 = r0 - r6
            float r6 = java.lang.Math.abs(r6)
            int r1 = r5.f19115p
            float r1 = (float) r1
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto L4a
            float r6 = r5.f19114o
            float r2 = r2 - r6
            float r6 = java.lang.Math.abs(r2)
            int r1 = r5.f19115p
            float r1 = (float) r1
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 >= 0) goto L4a
            r5.setDragging(r3)
            com.bytedance.sdk.shortplay.api.view.PSSeekBar$OnSeekBarChangeListener r6 = r5.f19116q
            if (r6 == 0) goto L70
            r6.onStartTrackingTouch(r5)
            goto L70
        L4a:
            boolean r6 = r5.k
            if (r6 == 0) goto L70
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r0 / r6
            int r6 = r5.f19108g
            float r6 = (float) r6
            float r0 = r0 * r6
            int r6 = (int) r0
            r5.setProgress(r6, r3)
            goto L70
        L5d:
            boolean r6 = r5.k
            if (r6 == 0) goto L68
            com.bytedance.sdk.shortplay.api.view.PSSeekBar$OnSeekBarChangeListener r6 = r5.f19116q
            if (r6 == 0) goto L68
            r6.onStopTrackingTouch(r5)
        L68:
            r5.setDragging(r1)
            goto L70
        L6c:
            r5.f19113n = r0
            r5.f19114o = r2
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.shortplay.api.view.PSSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDragging(boolean z3) {
        this.k = z3;
        this.f19107f = z3 ? this.f19112m : this.f19111l;
        b();
        invalidate();
    }

    public void setMax(int i7) {
        this.f19108g = i7;
    }

    public void setProgress(int i7, boolean z3) {
        if (i7 < 0) {
            i7 = 0;
        } else {
            int i9 = this.f19108g;
            if (i7 > i9) {
                i7 = i9;
            }
        }
        if (this.f19109h == i7) {
            return;
        }
        this.f19109h = i7;
        b();
        invalidate();
        OnSeekBarChangeListener onSeekBarChangeListener = this.f19116q;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(i7, z3);
        }
    }

    public void setSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f19116q = onSeekBarChangeListener;
    }

    public PSSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19104c = new RectF();
        this.f19105d = new RectF();
        this.f19102a = 0.0f;
        this.f19103b = 0.0f;
        a();
    }

    public PSSeekBar(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f19104c = new RectF();
        this.f19105d = new RectF();
        this.f19102a = 0.0f;
        this.f19103b = 0.0f;
        a();
    }
}
