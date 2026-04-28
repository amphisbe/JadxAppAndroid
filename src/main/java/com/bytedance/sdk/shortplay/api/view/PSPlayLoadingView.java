package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.p;

/* JADX INFO: loaded from: classes2.dex */
public class PSPlayLoadingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoadingDrawable f19082a;

    public static class LoadingDrawable extends Drawable implements Animatable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19083a;
        private final int k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f19092l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Paint f19093m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f19094n;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f19098r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private float f19099s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private float f19100t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private float f19101u;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f19084b = 0.25f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f19085c = 0.375f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f19086d = 0.16f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f19087e = 0.32f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f19088f = 400.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f19089g = 17;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final PorterDuffXfermode f19090h = new PorterDuffXfermode(PorterDuff.Mode.XOR);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f19095o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f19096p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f19097q = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f19091i = Color.parseColor("#FE2C55");
        private final int j = Color.parseColor("#25F4EE");

        public LoadingDrawable(Context context) {
            this.f19083a = context;
            this.k = p.a(context, 36);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (isRunning()) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.f19096p < 0) {
                    this.f19096p = jNanoTime;
                }
                float f5 = (jNanoTime - this.f19096p) / 400.0f;
                this.f19094n = f5;
                int i7 = (int) f5;
                boolean z3 = ((this.f19095o + i7) & 1) == 1;
                float f10 = f5 - i7;
                this.f19094n = f10;
                float f11 = ((double) f10) < 0.5d ? f10 * 2.0f * f10 : ((2.0f - f10) * (f10 * 2.0f)) - 1.0f;
                int i9 = this.f19097q;
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i9, i9, this.f19093m, 31);
                float f12 = (this.f19101u * f11) + this.f19100t;
                double d9 = f11;
                float f13 = f11 * 2.0f;
                if (d9 >= 0.5d) {
                    f13 = 2.0f - f13;
                }
                float f14 = this.f19099s;
                float f15 = (0.25f * f13 * f14) + f14;
                this.f19093m.setColor(z3 ? this.j : this.f19091i);
                canvas.drawCircle(f12, this.f19098r, f15, this.f19093m);
                float f16 = this.f19097q - f12;
                float f17 = this.f19099s;
                float f18 = f17 - ((f13 * 0.375f) * f17);
                this.f19093m.setColor(z3 ? this.f19091i : this.j);
                this.f19093m.setXfermode(this.f19090h);
                canvas.drawCircle(f16, this.f19098r, f18, this.f19093m);
                this.f19093m.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
                Drawable.Callback callback = getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(this);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.k;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.k;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Animatable
        public boolean isRunning() {
            return this.f19092l;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            super.onBoundsChange(rect);
            setProgressBarInfo(Math.max(rect.width(), rect.height()));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i7) {
            Paint paint = this.f19093m;
            if (paint != null) {
                paint.setAlpha(i7);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            Paint paint = this.f19093m;
            if (paint != null) {
                paint.setColorFilter(colorFilter);
            }
        }

        public void setProgressBarInfo(int i7) {
            this.f19097q = i7;
            this.f19098r = i7 / 2.0f;
            float f5 = (i7 >> 1) * 0.32f;
            this.f19099s = f5;
            float f10 = (i7 * 0.16f) + f5;
            this.f19100t = f10;
            this.f19101u = i7 - (f10 * 2.0f);
        }

        @Override // android.graphics.drawable.Animatable
        public void start() {
            this.f19096p = -1L;
            if (this.f19093m == null) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setStyle(Paint.Style.FILL);
                this.f19093m = paint;
            }
            this.f19092l = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }

        @Override // android.graphics.drawable.Animatable
        public void stop() {
            this.f19092l = false;
            this.f19094n = 0.0f;
        }
    }

    public PSPlayLoadingView(Context context) {
        super(context);
        a();
    }

    private void a() {
        LoadingDrawable loadingDrawable = new LoadingDrawable(getContext());
        this.f19082a = loadingDrawable;
        setBackground(loadingDrawable);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19082a.stop();
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 == 0) {
            this.f19082a.start();
        } else {
            this.f19082a.stop();
        }
    }

    public PSPlayLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public PSPlayLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a();
    }
}
