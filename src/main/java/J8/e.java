package J8;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends Drawable implements Animatable {
    public static final LinearInterpolator j = new LinearInterpolator();
    public static final C4480a k = new C4480a(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f4442l = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4443a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f4444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I8.a f4446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4451i;

    public e(I8.a aVar) {
        d dVar = new d();
        this.f4444b = dVar;
        this.f4446d = aVar;
        int[] iArr = f4442l;
        dVar.f4432i = iArr;
        dVar.j = 0;
        dVar.f4441t = iArr[0];
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = 40 * f5;
        this.f4449g = f10;
        this.f4450h = f10;
        dVar.j = 0;
        dVar.f4441t = dVar.f4432i[0];
        float f11 = 2.5f * f5;
        dVar.f4425b.setStrokeWidth(f11);
        dVar.f4430g = f11;
        dVar.f4438q = 8.75f * f5;
        dVar.f4439r = (int) (10.0f * f5);
        dVar.f4440s = (int) (5.0f * f5);
        float fMin = Math.min((int) this.f4449g, (int) this.f4450h);
        double d9 = dVar.f4438q;
        dVar.f4431h = (d9 <= 0.0d || fMin < 0.0f) ? (float) Math.ceil(dVar.f4430g / 2.0f) : (float) (((double) (fMin / 2.0f)) - d9);
        invalidateSelf();
        b bVar = new b(this, dVar);
        bVar.setRepeatCount(-1);
        bVar.setRepeatMode(1);
        bVar.setInterpolator(j);
        bVar.setAnimationListener(new c(this, dVar));
        this.f4447e = bVar;
    }

    public static void b(float f5, d dVar) {
        if (f5 > 0.75f) {
            float f10 = (f5 - 0.75f) / 0.25f;
            int[] iArr = dVar.f4432i;
            int i7 = dVar.j;
            int i9 = iArr[i7];
            int i10 = iArr[(i7 + 1) % iArr.length];
            dVar.f4441t = ((((i9 >> 24) & 255) + ((int) ((((i10 >> 24) & 255) - r1) * f10))) << 24) | ((((i9 >> 16) & 255) + ((int) ((((i10 >> 16) & 255) - r3) * f10))) << 16) | ((((i9 >> 8) & 255) + ((int) ((((i10 >> 8) & 255) - r4) * f10))) << 8) | ((i9 & 255) + ((int) (f10 * ((i10 & 255) - r2))));
        }
    }

    public final void a(boolean z3) {
        d dVar = this.f4444b;
        if (dVar.f4435n != z3) {
            dVar.f4435n = z3;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.f4445c, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f4444b;
        RectF rectF = dVar.f4424a;
        rectF.set(bounds);
        float f5 = dVar.f4431h;
        rectF.inset(f5, f5);
        float f10 = dVar.f4427d;
        float f11 = dVar.f4429f;
        float f12 = (f10 + f11) * 360.0f;
        float f13 = ((dVar.f4428e + f11) * 360.0f) - f12;
        if (f13 != 0.0f) {
            Paint paint = dVar.f4425b;
            paint.setColor(dVar.f4441t);
            canvas.drawArc(rectF, f12, f13, false, paint);
        }
        if (dVar.f4435n) {
            Path path = dVar.f4436o;
            if (path == null) {
                Path path2 = new Path();
                dVar.f4436o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f14 = (((int) dVar.f4431h) / 2) * dVar.f4437p;
            float fCos = (float) ((Math.cos(0.0d) * dVar.f4438q) + ((double) bounds.exactCenterX()));
            float fSin = (float) ((Math.sin(0.0d) * dVar.f4438q) + ((double) bounds.exactCenterY()));
            dVar.f4436o.moveTo(0.0f, 0.0f);
            dVar.f4436o.lineTo(dVar.f4439r * dVar.f4437p, 0.0f);
            Path path3 = dVar.f4436o;
            float f15 = dVar.f4439r;
            float f16 = dVar.f4437p;
            path3.lineTo((f15 * f16) / 2.0f, dVar.f4440s * f16);
            dVar.f4436o.offset(fCos - f14, fSin);
            dVar.f4436o.close();
            Paint paint2 = dVar.f4426c;
            paint2.setColor(dVar.f4441t);
            canvas.rotate((f12 + f13) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(dVar.f4436o, paint2);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f4450h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.f4449g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ArrayList arrayList = this.f4443a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            Animation animation = (Animation) arrayList.get(i7);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4444b.f4425b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f4447e.reset();
        d dVar = this.f4444b;
        float f5 = dVar.f4427d;
        dVar.k = f5;
        float f10 = dVar.f4428e;
        dVar.f4433l = f10;
        dVar.f4434m = dVar.f4429f;
        I8.a aVar = this.f4446d;
        if (f10 != f5) {
            this.f4451i = true;
            this.f4447e.setDuration(666L);
            aVar.startAnimation(this.f4447e);
            return;
        }
        dVar.j = 0;
        dVar.f4441t = dVar.f4432i[0];
        dVar.k = 0.0f;
        dVar.f4433l = 0.0f;
        dVar.f4434m = 0.0f;
        dVar.f4427d = 0.0f;
        dVar.f4428e = 0.0f;
        dVar.f4429f = 0.0f;
        this.f4447e.setDuration(1332L);
        aVar.startAnimation(this.f4447e);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f4446d.clearAnimation();
        d dVar = this.f4444b;
        dVar.j = 0;
        dVar.f4441t = dVar.f4432i[0];
        dVar.k = 0.0f;
        dVar.f4433l = 0.0f;
        dVar.f4434m = 0.0f;
        dVar.f4427d = 0.0f;
        dVar.f4428e = 0.0f;
        dVar.f4429f = 0.0f;
        a(false);
        this.f4445c = 0.0f;
        invalidateSelf();
    }
}
