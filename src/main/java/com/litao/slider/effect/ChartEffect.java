package com.litao.slider.effect;

import E5.b;
import K9.p;
import K9.s;
import M.AbstractC0561e0;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.NiftySlider;
import com.litao.slider.anim.SliderValueAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u001e\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010,\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010-R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R*\u00106\u001a\u0002042\u0006\u00105\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/litao/slider/effect/ChartEffect;", "Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/NiftySlider;", "slider", "<init>", "(Lcom/litao/slider/NiftySlider;)V", "Landroid/graphics/RectF;", "trackRect", "", "yCenter", "LJ9/A;", "createPath", "(Landroid/graphics/RectF;F)V", "", "isReversed", "startAnim", "(Z)V", "", "Landroid/graphics/PointF;", "points", "calculateHeightFraction", "(Ljava/util/List;)V", "checkParams", "onStartTacking", "onStopTacking", "Landroid/graphics/Canvas;", "canvas", "trackCenter", "onDrawBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "updateKeyPoint", "Lcom/litao/slider/NiftySlider;", "Landroid/graphics/Paint;", "chartPaint", "Landroid/graphics/Paint;", "Landroid/graphics/Path;", "chartPath", "Landroid/graphics/Path;", "", "keyPoint", "Ljava/util/List;", "Lcom/litao/slider/anim/SliderValueAnimation;", "sliderAnimation", "Lcom/litao/slider/anim/SliderValueAnimation;", "chartMaxHeight", "F", "getChartMaxHeight", "()F", "setChartMaxHeight", "(F)V", "heightFraction", NotificationCompat.CATEGORY_PROGRESS, "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "chartColor", "I", "getChartColor", "()I", "setChartColor", "(I)V", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChartEffect extends BaseEffect {
    private int chartColor;
    private float chartMaxHeight;
    private Paint chartPaint;
    private Path chartPath;
    private float heightFraction;
    private final List<PointF> keyPoint;
    private float progress;
    private final NiftySlider slider;
    private final SliderValueAnimation sliderAnimation;

    public ChartEffect(final NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        int i7 = 5;
        this.chartPaint = new Paint(5);
        this.chartPath = new Path();
        this.keyPoint = new ArrayList();
        SliderValueAnimation sliderValueAnimation = new SliderValueAnimation();
        this.sliderAnimation = sliderValueAnimation;
        this.chartMaxHeight = 64.0f;
        this.heightFraction = 1.0f;
        this.chartColor = -1;
        Paint paint = this.chartPaint;
        paint.setStrokeWidth(2.0f);
        setChartColor(-1);
        paint.setStyle(Paint.Style.FILL);
        ViewParent parent = slider.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).setClipChildren(false);
        }
        sliderValueAnimation.addUpdateListener(new b(i7, this, sliderValueAnimation));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (!slider.isAttachedToWindow()) {
            slider.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.litao.slider.effect.ChartEffect$special$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    slider.removeOnAttachStateChangeListener(this);
                    if (this.slider.isRtl()) {
                        s.t0(this.keyPoint);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            });
        } else if (this.slider.isRtl()) {
            s.t0(this.keyPoint);
        }
    }

    private final void calculateHeightFraction(List<? extends PointF> points) {
        Iterator<T> it = points.iterator();
        float f5 = 0.0f;
        float f10 = 0.0f;
        while (it.hasNext()) {
            float f11 = ((PointF) it.next()).y;
            if (f11 > f5) {
                f5 = f11;
            }
            if (f11 < f10) {
                f10 = f11;
            }
        }
        this.heightFraction = Float.min(this.chartMaxHeight / f5, 1.0f);
    }

    private final void checkParams(List<? extends PointF> points) {
        for (PointF pointF : points) {
            if (pointF.x < this.slider.getValueFrom() || pointF.x > this.slider.getValueTo()) {
                throw new IllegalStateException("Point x must be between the valueFrom and valueTo");
            }
            if (pointF.y < 0.0f) {
                throw new IllegalStateException("Point y must be greater than 0");
            }
        }
    }

    private final void createPath(RectF trackRect, float yCenter) {
        this.chartPath.reset();
        float fCreatePath$getRealX = createPath$getRealX(this, trackRect, 0.0f);
        float fCreatePath$getRealY = createPath$getRealY(yCenter, this, 0.0f);
        this.chartPath.moveTo(fCreatePath$getRealX, fCreatePath$getRealY);
        int i7 = 0;
        float f5 = fCreatePath$getRealY;
        for (Object obj : this.keyPoint) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                p.j0();
                throw null;
            }
            PointF pointF = (PointF) obj;
            float fCreatePath$getRealX2 = createPath$getRealX(this, trackRect, pointF.x);
            float fCreatePath$getRealY2 = createPath$getRealY(yCenter, this, pointF.y * this.progress);
            float f10 = ((fCreatePath$getRealX2 - fCreatePath$getRealX) / 2.0f) + fCreatePath$getRealX;
            this.chartPath.cubicTo(f10, f5, f10, fCreatePath$getRealY2, fCreatePath$getRealX2, fCreatePath$getRealY2);
            f5 = fCreatePath$getRealY2;
            fCreatePath$getRealX = fCreatePath$getRealX2;
            i7 = i9;
        }
        this.chartPath.close();
    }

    private static final float createPath$getRealX(ChartEffect chartEffect, RectF rectF, float f5) {
        return (rectF.width() * ((f5 - chartEffect.slider.getValueFrom()) / (chartEffect.slider.getValueTo() - chartEffect.slider.getValueFrom()))) + rectF.left;
    }

    private static final float createPath$getRealY(float f5, ChartEffect chartEffect, float f10) {
        return (f5 - (f10 * chartEffect.heightFraction)) - (chartEffect.slider.getTrackThickness() / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$2$lambda$1(ChartEffect this$0, SliderValueAnimation this_apply, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.progress = this_apply.getAnimatedValueAbsolute();
        this$0.slider.invalidate();
    }

    private final void startAnim(boolean isReversed) {
        SliderValueAnimation sliderValueAnimation = this.sliderAnimation;
        if (isReversed) {
            sliderValueAnimation.reverse();
        } else {
            sliderValueAnimation.start();
        }
    }

    public final int getChartColor() {
        return this.chartColor;
    }

    public final float getChartMaxHeight() {
        return this.chartMaxHeight;
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onDrawBefore(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        super.onDrawBefore(canvas, trackRect, trackCenter);
        if (this.progress == 0.0f) {
            return;
        }
        createPath(trackRect, trackCenter);
        canvas.drawPath(this.chartPath, this.chartPaint);
    }

    public final void setChartColor(int i7) {
        this.chartColor = i7;
        this.chartPaint.setColor(i7);
    }

    public final void setChartMaxHeight(float f5) {
        this.chartMaxHeight = f5;
    }

    public final void updateKeyPoint(List<? extends PointF> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        List<? extends PointF> list = points;
        if (list.isEmpty()) {
            return;
        }
        calculateHeightFraction(points);
        this.keyPoint.clear();
        this.keyPoint.addAll(list);
        this.keyPoint.add(new PointF(this.slider.getValueTo(), 0.0f));
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onStartTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        super.onStartTacking(slider);
        checkParams(this.keyPoint);
        startAnim(false);
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onStopTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        super.onStopTacking(slider);
        startAnim(true);
    }
}
