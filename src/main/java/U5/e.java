package U5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7791f;

    public final void b(Canvas canvas, Paint paint, float f5, float f10, int i7, int i9, int i10) {
        float f11 = f10 >= f5 ? f10 - f5 : (f10 + 1.0f) - f5;
        float f12 = f5 % 1.0f;
        if (this.f7791f < 1.0f) {
            float f13 = f12 + f11;
            if (f13 > 1.0f) {
                b(canvas, paint, f12, 1.0f, i7, i9, 0);
                b(canvas, paint, 1.0f, f13, i7, 0, i10);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f7788c / this.f7789d);
        if (f12 == 0.0f && f11 >= 0.99f) {
            f11 += (((degrees * 2.0f) / 360.0f) * (f11 - 0.99f)) / 0.01f;
        }
        float fG0 = Yb.d.g0(1.0f - this.f7791f, 1.0f, f12);
        float fG02 = Yb.d.g0(0.0f, this.f7791f, f11);
        float degrees2 = (float) Math.toDegrees(i9 / this.f7789d);
        float degrees3 = ((fG02 * 360.0f) - degrees2) - ((float) Math.toDegrees(i10 / this.f7789d));
        float f14 = (fG0 * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(this.f7787b);
        float f15 = degrees * 2.0f;
        if (degrees3 < f15) {
            float f16 = degrees3 / f15;
            paint.setStyle(Paint.Style.FILL);
            c(canvas, paint, (degrees * f16) + f14, this.f7788c * 2.0f, this.f7787b, f16);
            return;
        }
        float f17 = this.f7789d;
        float f18 = -f17;
        RectF rectF = new RectF(f18, f18, f17, f17);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.f7790e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f19 = f14 + degrees;
        canvas.drawArc(rectF, f19, degrees3 - f15, false, paint);
        if (this.f7790e || this.f7788c <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        c(canvas, paint, f19, this.f7788c * 2.0f, this.f7787b, 1.0f);
        c(canvas, paint, (f14 + degrees3) - degrees, this.f7788c * 2.0f, this.f7787b, 1.0f);
    }

    public final void c(Canvas canvas, Paint paint, float f5, float f10, float f11, float f12) {
        float fMin = (int) Math.min(f11, this.f7787b);
        float f13 = f10 / 2.0f;
        float fMin2 = Math.min(f13, (this.f7788c * fMin) / this.f7787b);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f10) / 2.0f, fMin / 2.0f, f13);
        canvas.save();
        double d9 = f5;
        canvas.translate((float) (Math.cos(Math.toRadians(d9)) * ((double) this.f7789d)), (float) (Math.sin(Math.toRadians(d9)) * ((double) this.f7789d)));
        canvas.rotate(f5);
        canvas.scale(f12, f12);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final int d() {
        i iVar = this.f7835a;
        return (iVar.f7814i * 2) + iVar.f7813h;
    }
}
