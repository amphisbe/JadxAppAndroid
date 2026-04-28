package z9;

import J9.p;
import android.animation.ArgbEvaluator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC4747a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f39945g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(A9.a indicatorOptions) {
        super(indicatorOptions);
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        this.f39945g = new RectF();
    }

    @Override // z9.d
    public final void a(Canvas canvas) {
        Object objEvaluate;
        float f5;
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        A9.a indicatorOptions = this.f39944f;
        if (indicatorOptions.f256d <= 1) {
            return;
        }
        float f10 = indicatorOptions.f261i;
        Paint paint = this.f39942d;
        paint.setColor(indicatorOptions.f257e);
        int i7 = indicatorOptions.f256d;
        for (int i9 = 0; i9 < i7; i9++) {
            float f11 = this.f39940b;
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            float f12 = 2;
            c(canvas, ((indicatorOptions.f261i + indicatorOptions.f259g) * i9) + (f11 / f12), this.f39940b / f12, f10 / f12);
        }
        paint.setColor(indicatorOptions.f258f);
        int i10 = indicatorOptions.f255c;
        if (i10 == 0 || i10 == 2) {
            int i11 = indicatorOptions.k;
            float f13 = this.f39940b;
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            float f14 = 2;
            float f15 = ((indicatorOptions.f261i + indicatorOptions.f259g) * i11) + (f13 / f14);
            float f16 = this.f39940b;
            int i12 = (i11 + 1) % indicatorOptions.f256d;
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            c(canvas, (((((indicatorOptions.f261i + indicatorOptions.f259g) * i12) + (f16 / f14)) - f15) * indicatorOptions.f262l) + f15, this.f39940b / f14, indicatorOptions.j / f14);
            return;
        }
        if (i10 == 3) {
            float f17 = indicatorOptions.f261i;
            float f18 = indicatorOptions.f262l;
            int i13 = indicatorOptions.k;
            float f19 = indicatorOptions.f259g + f17;
            float f20 = this.f39940b;
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            float f21 = indicatorOptions.f261i;
            float f22 = 2;
            float f23 = ((indicatorOptions.f259g + f21) * i13) + (f20 / f22);
            float f24 = (f18 - 0.5f) * f19 * 2.0f;
            if (f24 < 0.0f) {
                f24 = 0.0f;
            }
            float f25 = 3;
            float f26 = ((f24 + f23) - (f21 / f22)) + f25;
            float f27 = f18 * f19 * 2.0f;
            if (f27 <= f19) {
                f19 = f27;
            }
            float f28 = (f21 / f22) + f19 + f23 + f25;
            RectF rectF = this.f39945g;
            rectF.set(f26, f25, f28, f17 + f25);
            canvas.drawRoundRect(rectF, f17, f17, paint);
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            if (this.f39943e == null) {
                this.f39943e = new ArgbEvaluator();
            }
            int i14 = indicatorOptions.k;
            float f29 = indicatorOptions.f262l;
            float f30 = this.f39940b;
            Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
            float f31 = 2;
            float f32 = ((indicatorOptions.f261i + indicatorOptions.f259g) * i14) + (f30 / f31);
            float f33 = this.f39940b / f31;
            ArgbEvaluator argbEvaluator = this.f39943e;
            if (argbEvaluator != null) {
                Object objEvaluate2 = argbEvaluator.evaluate(f29, Integer.valueOf(indicatorOptions.f258f), Integer.valueOf(indicatorOptions.f257e));
                if (objEvaluate2 == null) {
                    throw new p("null cannot be cast to non-null type kotlin.Int");
                }
                paint.setColor(((Integer) objEvaluate2).intValue());
            }
            c(canvas, f32, f33, indicatorOptions.f261i / f31);
            ArgbEvaluator argbEvaluator2 = this.f39943e;
            if (argbEvaluator2 != null) {
                Object objEvaluate3 = argbEvaluator2.evaluate(1 - f29, Integer.valueOf(indicatorOptions.f258f), Integer.valueOf(indicatorOptions.f257e));
                if (objEvaluate3 == null) {
                    throw new p("null cannot be cast to non-null type kotlin.Int");
                }
                paint.setColor(((Integer) objEvaluate3).intValue());
            }
            if (i14 == indicatorOptions.f256d - 1) {
                float f34 = this.f39940b;
                Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
                f5 = ((indicatorOptions.f261i + indicatorOptions.f259g) * 0) + (f34 / f31);
            } else {
                f5 = f32 + indicatorOptions.f259g + indicatorOptions.f261i;
            }
            c(canvas, f5, f33, indicatorOptions.j / f31);
            return;
        }
        int i15 = indicatorOptions.k;
        float f35 = indicatorOptions.f262l;
        float f36 = this.f39940b;
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        float f37 = 2;
        float f38 = ((indicatorOptions.f261i + indicatorOptions.f259g) * i15) + (f36 / f37);
        float f39 = this.f39940b / f37;
        if (this.f39943e == null) {
            this.f39943e = new ArgbEvaluator();
        }
        if (f35 < 1) {
            ArgbEvaluator argbEvaluator3 = this.f39943e;
            if (argbEvaluator3 != null) {
                Object objEvaluate4 = argbEvaluator3.evaluate(f35, Integer.valueOf(indicatorOptions.f258f), Integer.valueOf(indicatorOptions.f257e));
                if (objEvaluate4 == null) {
                    throw new p("null cannot be cast to non-null type kotlin.Int");
                }
                paint.setColor(((Integer) objEvaluate4).intValue());
            }
            float f40 = indicatorOptions.j / f37;
            c(canvas, f38, f39, f40 - ((f40 - (indicatorOptions.f261i / f37)) * f35));
        }
        if (i15 == indicatorOptions.f256d - 1) {
            ArgbEvaluator argbEvaluator4 = this.f39943e;
            objEvaluate = argbEvaluator4 != null ? argbEvaluator4.evaluate(f35, Integer.valueOf(indicatorOptions.f257e), Integer.valueOf(indicatorOptions.f258f)) : null;
            if (objEvaluate == null) {
                throw new p("null cannot be cast to non-null type kotlin.Int");
            }
            paint.setColor(((Integer) objEvaluate).intValue());
            float f41 = this.f39940b / f37;
            float f42 = this.f39941c / f37;
            c(canvas, f41, f39, AbstractC3879d.e(f41, f42, f35, f42));
            return;
        }
        if (f35 > 0) {
            ArgbEvaluator argbEvaluator5 = this.f39943e;
            objEvaluate = argbEvaluator5 != null ? argbEvaluator5.evaluate(f35, Integer.valueOf(indicatorOptions.f257e), Integer.valueOf(indicatorOptions.f258f)) : null;
            if (objEvaluate == null) {
                throw new p("null cannot be cast to non-null type kotlin.Int");
            }
            paint.setColor(((Integer) objEvaluate).intValue());
            float f43 = f38 + indicatorOptions.f259g;
            float f44 = indicatorOptions.f261i;
            float f45 = f43 + f44;
            float f46 = f44 / f37;
            c(canvas, f45, f39, (((indicatorOptions.j / f37) - f46) * f35) + f46);
        }
    }

    @Override // z9.AbstractC4747a
    public final int b() {
        return ((int) this.f39940b) + 6;
    }

    public final void c(Canvas canvas, float f5, float f10, float f11) {
        float f12 = 3;
        canvas.drawCircle(f5 + f12, f10 + f12, f11, this.f39942d);
    }
}
