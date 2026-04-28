package Z3;

import Mb.c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bumptech.glide.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Interpolator f8751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f8752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f8758i;
    public ArrayList j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f8759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f8760m;

    public a(Context context) {
        super(context);
        this.f8751b = new LinearInterpolator();
        this.f8752c = new LinearInterpolator();
        this.f8760m = new RectF();
        Paint paint = new Paint(1);
        this.f8758i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f8754e = d.t(context, 3.0d);
        this.f8756g = d.t(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.k;
    }

    public Interpolator getEndInterpolator() {
        return this.f8752c;
    }

    public float getLineHeight() {
        return this.f8754e;
    }

    public float getLineWidth() {
        return this.f8756g;
    }

    public int getMode() {
        return this.f8750a;
    }

    public Paint getPaint() {
        return this.f8758i;
    }

    public float getRoundRadius() {
        return this.f8757h;
    }

    public Interpolator getStartInterpolator() {
        return this.f8751b;
    }

    public float getXOffset() {
        return this.f8755f;
    }

    public float getYOffset() {
        return this.f8753d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.f8760m;
        float f5 = this.f8757h;
        canvas.drawRoundRect(rectF, f5, f5, this.f8758i);
    }

    public void setColors(Integer... numArr) {
        this.k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f8752c = interpolator;
        if (interpolator == null) {
            this.f8752c = new LinearInterpolator();
        }
    }

    public void setGradientColors(Integer... numArr) {
        this.f8759l = Arrays.asList(numArr);
    }

    public void setLineHeight(float f5) {
        this.f8754e = f5;
    }

    public void setLineWidth(float f5) {
        this.f8756g = f5;
    }

    public void setMode(int i7) {
        if (i7 != 2 && i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "mode ", " not supported."));
        }
        this.f8750a = i7;
    }

    public void setRoundRadius(float f5) {
        this.f8757h = f5;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8751b = interpolator;
        if (interpolator == null) {
            this.f8751b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f5) {
        this.f8755f = f5;
    }

    public void setYOffset(float f5) {
        this.f8753d = f5;
    }
}
