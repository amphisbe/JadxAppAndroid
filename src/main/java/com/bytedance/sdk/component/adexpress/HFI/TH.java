package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.internal.consent_sdk.a;

/* JADX INFO: loaded from: classes.dex */
public class TH extends ImageView {
    private float CjQ;
    private boolean HFI;
    private float JEb;
    private int JXf;
    private volatile boolean QgL;
    private boolean TH;
    private Movie ZAy;
    private boolean bzE;
    private int cMH;
    private long ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AnimatedImageDrawable f18165pc;
    private float qQ;
    private boolean ys;

    public TH(Context context) {
        super(context);
        this.ys = Build.VERSION.SDK_INT >= 28;
        this.HFI = false;
        this.TH = true;
        this.bzE = true;
        ZAy();
    }

    private void JXf() {
        if (this.ZAy == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.ed == 0) {
            this.ed = jUptimeMillis;
        }
        int iDuration = this.ZAy.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.bzE || Math.abs(iDuration - this.JXf) >= 60) {
            this.JXf = (int) ((jUptimeMillis - this.ed) % ((long) iDuration));
        } else {
            this.JXf = iDuration;
            this.QgL = true;
        }
    }

    private void ed() {
        if (this.ZAy == null || this.ys || !this.TH) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && a.s(drawable)) {
            AnimatedImageDrawable animatedImageDrawableG = a.g(drawable);
            this.f18165pc = animatedImageDrawableG;
            if (!this.QgL) {
                animatedImageDrawableG.start();
            }
            if (!this.bzE) {
                animatedImageDrawableG.setRepeatCount(0);
            }
        }
        ed();
    }

    public void ZAy() {
        if (this.ys) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.ZAy == null || this.ys) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.QgL) {
                ZAy(canvas);
                return;
            }
            JXf();
            ZAy(canvas);
            ed();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        if (this.ZAy != null && !this.ys) {
            this.qQ = (getWidth() - this.cMH) / 2.0f;
            this.CjQ = (getHeight() - this.par) / 2.0f;
        }
        this.TH = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i7, int i9) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i7, i9);
        if (this.ys || (movie = this.ZAy) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.ZAy.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i7) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i7))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i9) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i9))) ? 1.0f : iHeight / size);
        this.JEb = fMax;
        int i10 = (int) (iWidth * fMax);
        this.cMH = i10;
        int i11 = (int) (iHeight * fMax);
        this.par = i11;
        setMeasuredDimension(i10, i11);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i7) {
        super.onScreenStateChanged(i7);
        if (this.ZAy != null) {
            this.TH = i7 == 1;
            ed();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (this.ZAy != null) {
            this.TH = i7 == 0;
            ed();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (this.ZAy != null) {
            this.TH = i7 == 0;
            ed();
        }
    }

    public void setRepeatConfig(boolean z3) {
        AnimatedImageDrawable animatedImageDrawable;
        this.bzE = z3;
        if (z3) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.f18165pc) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception unused) {
        }
    }

    private void ZAy(Canvas canvas) {
        Movie movie = this.ZAy;
        if (movie == null) {
            return;
        }
        movie.setTime(this.JXf);
        float f5 = this.JEb;
        if (f5 == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.ZAy.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f5, f5);
            Movie movie2 = this.ZAy;
            float f10 = this.qQ;
            float f11 = this.JEb;
            movie2.draw(canvas, f10 / f11, this.CjQ / f11);
        }
        canvas.restore();
    }
}
