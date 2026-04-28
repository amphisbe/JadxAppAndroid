package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f26015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f26017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f26018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f26019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f26020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f26021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f26022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f26023i;
    private int j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f26025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f26026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f26027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f26028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f26029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f26030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f26031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f26034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f26036x;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressBar.this.invalidate();
        }
    }

    public ProgressBar(Context context) {
        super(context);
        this.f26015a = new a();
        this.f26021g = 25L;
        this.f26022h = new Handler(Looper.getMainLooper());
        this.k = false;
        this.f26026n = 0.95f;
        this.f26027o = false;
        this.f26029q = new Rect();
        a(context);
    }

    private void a(Context context) {
        setWillNotDraw(false);
    }

    private float getVelocity() {
        if (this.f26032t) {
            return this.f26024l ? 1.0f : 0.4f;
        }
        if (this.f26036x < 2000) {
            return this.f26034v == 1 ? this.f26024l ? 1.0f : 0.4f : this.f26033u == 1 ? this.f26024l ? 0.4f : 0.2f : this.f26024l ? 0.2f : 0.05f;
        }
        return 0.05f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.k) {
            this.k = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f26027o ? 0L : jCurrentTimeMillis - this.f26025m;
        this.f26018d = Math.abs(j / 1000.0f);
        this.f26025m = jCurrentTimeMillis;
        this.f26036x += j;
        float velocity = getVelocity();
        this.f26017c = velocity;
        float f5 = (velocity * this.f26018d) + this.f26016b;
        this.f26016b = f5;
        if (!this.f26032t) {
            float f10 = this.f26026n;
            if (f5 > f10) {
                this.f26016b = f10;
            }
        }
        this.f26029q.right = (int) (this.f26016b * this.f26031s);
        this.f26022h.removeCallbacksAndMessages(null);
        this.f26022h.postDelayed(this.f26015a, this.f26021g);
        super.draw(canvas);
        a(canvas, this.f26018d);
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z3) {
        return null;
    }

    public float getProgress() {
        return this.f26016b;
    }

    public void initResource(boolean z3) {
        if (z3 || (this.f26023i == null && this.f26028p == null && this.f26030r == null && this.f26019e == null)) {
            Drawable drawable = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            this.f26023i = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f26023i.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            this.f26028p = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f26028p.getIntrinsicHeight());
            }
            this.f26030r = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            this.f26019e = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.f26031s = getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.k) {
            initResource(true);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        Drawable drawable = this.f26023i;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (((double) drawable.getIntrinsicWidth()) * 1.5d), getHeight());
        }
        Drawable drawable2 = this.f26028p;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    public void setPaused(boolean z3) {
        this.f26027o = z3;
        if (z3) {
            return;
        }
        this.f26025m = System.currentTimeMillis();
    }

    public void setProgress(float f5, boolean z3) {
        if (!z3 || f5 < 1.0f) {
            return;
        }
        startEndAnimation();
    }

    public void setProgressBarListener(c cVar) {
    }

    public void setProgressState(int i7) {
        if (i7 == 5) {
            this.f26033u = 1;
            this.f26034v = 0;
            this.f26035w = 0;
            this.f26036x = 0L;
            return;
        }
        if (i7 == 6) {
            this.f26034v = 1;
            if (this.f26035w == 1) {
                startEndAnimation();
            }
            this.f26036x = 0L;
            return;
        }
        if (i7 == 7) {
            startEndAnimation();
        } else {
            if (i7 != 8) {
                return;
            }
            this.f26035w = 1;
            if (this.f26034v == 1) {
                startEndAnimation();
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
    }

    public void setVisible(boolean z3) {
        if (!z3) {
            setVisibility(4);
            return;
        }
        this.f26024l = true;
        this.f26025m = System.currentTimeMillis();
        this.f26018d = 0.0f;
        this.f26036x = 0L;
        this.f26032t = false;
        this.f26020f = 0.0f;
        this.f26016b = 0.0f;
        this.f26031s = getMeasuredWidth();
        this.f26027o = false;
        this.f26033u = 0;
        this.f26034v = 0;
        this.f26035w = 0;
        Drawable drawable = this.f26023i;
        if (drawable != null) {
            this.j = -drawable.getIntrinsicWidth();
        } else {
            this.j = 0;
        }
        Drawable drawable2 = this.f26030r;
        if (drawable2 != null) {
            drawable2.setAlpha(255);
        }
        Drawable drawable3 = this.f26019e;
        if (drawable3 != null) {
            drawable3.setAlpha(255);
        }
        Drawable drawable4 = this.f26028p;
        if (drawable4 != null) {
            drawable4.setAlpha(255);
        }
        setVisibility(0);
        invalidate();
    }

    public void startEndAnimation() {
        if (this.f26032t) {
            return;
        }
        this.f26032t = true;
        this.f26020f = 0.0f;
    }

    private void a(Canvas canvas, float f5) {
        Drawable drawable;
        Drawable drawable2;
        if (this.f26032t) {
            float f10 = this.f26020f;
            float f11 = this.f26031s * 0.5f;
            int i7 = (int) ((1.0f - (f10 / f11)) * 255.0f);
            if (i7 < 0) {
                i7 = 0;
            }
            if (f10 > f11) {
                setVisible(false);
            }
            Drawable drawable3 = this.f26030r;
            if (drawable3 != null) {
                drawable3.setAlpha(i7);
            }
            Drawable drawable4 = this.f26019e;
            if (drawable4 != null) {
                drawable4.setAlpha(i7);
            }
            Drawable drawable5 = this.f26028p;
            if (drawable5 != null) {
                drawable5.setAlpha(i7);
            }
            canvas.save();
            canvas.translate(this.f26020f, 0.0f);
        }
        if (this.f26030r != null && this.f26028p != null) {
            Drawable drawable6 = this.f26030r;
            drawable6.setBounds(0, 0, (int) (this.f26029q.width() - (this.f26028p.getIntrinsicWidth() * 0.05f)), drawable6.getIntrinsicHeight());
            this.f26030r.draw(canvas);
        }
        if (this.f26032t && (drawable2 = this.f26019e) != null && this.f26028p != null) {
            int intrinsicWidth = drawable2.getIntrinsicWidth();
            Drawable drawable7 = this.f26019e;
            drawable7.setBounds(0, 0, intrinsicWidth, drawable7.getIntrinsicHeight());
            canvas.save();
            canvas.translate(-intrinsicWidth, 0.0f);
            this.f26019e.draw(canvas);
            canvas.restore();
        }
        if (this.f26028p != null) {
            canvas.save();
            canvas.translate(this.f26029q.width() - getWidth(), 0.0f);
            this.f26028p.draw(canvas);
            canvas.restore();
        }
        if (!this.f26032t && Math.abs(this.f26016b - this.f26026n) < 1.0E-5f && (drawable = this.f26023i) != null) {
            int i9 = (int) ((f5 * 0.2f * this.f26031s) + this.j);
            this.j = i9;
            if (drawable.getIntrinsicWidth() + i9 >= this.f26029q.width()) {
                this.j = -this.f26023i.getIntrinsicWidth();
            }
            canvas.save();
            canvas.translate(this.j, 0.0f);
            this.f26023i.draw(canvas);
            canvas.restore();
        }
        if (this.f26032t) {
            canvas.restore();
        }
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26015a = new a();
        this.f26021g = 25L;
        this.f26022h = new Handler(Looper.getMainLooper());
        this.k = false;
        this.f26026n = 0.95f;
        this.f26027o = false;
        this.f26029q = new Rect();
        a(context);
    }
}
