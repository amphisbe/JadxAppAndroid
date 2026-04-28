package E8;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f2373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f2374g;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f5 = iWidth;
        float fMax = Math.max(1.0f, f5 / 22.0f);
        int i7 = this.f2370c;
        Path path = this.f2374g;
        if (i7 != iWidth || this.f2371d != iHeight) {
            path.reset();
            float f10 = f5 - fMax;
            float f11 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f10, f11, fMax, direction);
            float f12 = f5 - (5.0f * fMax);
            path.addRect(f12, f11 - fMax, f10, f11 + fMax, direction);
            path.addCircle(f12, f11, fMax, direction);
            this.f2370c = iWidth;
            this.f2371d = iHeight;
        }
        canvas.save();
        float f13 = f5 / 2.0f;
        float f14 = iHeight / 2.0f;
        canvas.rotate(this.f2372e, f13, f14);
        for (int i9 = 0; i9 < 12; i9++) {
            Paint paint = (Paint) this.f2369b;
            paint.setAlpha((i9 + 5) * 17);
            canvas.rotate(30.0f, f13, f14);
            canvas.drawPath(path, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f2373f.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2372e = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f2373f;
        if (valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.addUpdateListener(this);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.f2373f;
        if (valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
    }
}
