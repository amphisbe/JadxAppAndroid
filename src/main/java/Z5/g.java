package Z5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class g extends Drawable implements v {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Paint f8782x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f8783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t[] f8784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t[] f8785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f8786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f8788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f8789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f8790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f8791i;
    public final RectF j;
    public final Region k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f8792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f8793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f8794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f8795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Y5.a f8796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final V6.c f8797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m f8798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f8799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f8800t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f8802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f8803w;

    static {
        Paint paint = new Paint(1);
        f8782x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(RectF rectF, Path path) {
        f fVar = this.f8783a;
        this.f8798r.a(fVar.f8768a, fVar.f8776i, rectF, this.f8797q, path);
        if (this.f8783a.f8775h != 1.0f) {
            Matrix matrix = this.f8788f;
            matrix.reset();
            float f5 = this.f8783a.f8775h;
            matrix.setScale(f5, f5, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f8802v, true);
    }

    public final int c(int i7) {
        int i9;
        f fVar = this.f8783a;
        float f5 = fVar.f8778m + 0.0f + fVar.f8777l;
        Q5.a aVar = fVar.f8769b;
        if (aVar == null || !aVar.f6704a || E.a.i(i7, 255) != aVar.f6707d) {
            return i7;
        }
        float fMin = (aVar.f6708e <= 0.0f || f5 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f5 / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i7);
        int iT = com.facebook.appevents.g.t(fMin, E.a.i(i7, 255), aVar.f6705b);
        if (fMin > 0.0f && (i9 = aVar.f6706c) != 0) {
            iT = E.a.g(E.a.i(i9, Q5.a.f6703f), iT);
        }
        return E.a.i(iT, iAlpha);
    }

    public final void d(Canvas canvas) {
        if (this.f8786d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i7 = this.f8783a.f8780o;
        Path path = this.f8789g;
        Y5.a aVar = this.f8796p;
        if (i7 != 0) {
            canvas.drawPath(path, aVar.f8632a);
        }
        for (int i9 = 0; i9 < 4; i9++) {
            t tVar = this.f8784b[i9];
            int i10 = this.f8783a.f8779n;
            Matrix matrix = t.f8852b;
            tVar.a(matrix, aVar, i10, canvas);
            this.f8785c[i9].a(matrix, aVar, this.f8783a.f8779n, canvas);
        }
        if (this.f8803w) {
            double d9 = 0;
            int iSin = (int) (Math.sin(Math.toRadians(d9)) * ((double) this.f8783a.f8780o));
            int iCos = (int) (Math.cos(Math.toRadians(d9)) * ((double) this.f8783a.f8780o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f8782x);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f8794n;
        paint.setColorFilter(this.f8799s);
        int alpha = paint.getAlpha();
        int i7 = this.f8783a.k;
        paint.setAlpha(((i7 + (i7 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f8795o;
        paint2.setColorFilter(this.f8800t);
        paint2.setStrokeWidth(this.f8783a.j);
        int alpha2 = paint2.getAlpha();
        int i9 = this.f8783a.k;
        paint2.setAlpha(((i9 + (i9 >>> 7)) * alpha2) >>> 8);
        boolean z3 = this.f8787e;
        Path path = this.f8789g;
        if (z3) {
            float f5 = -(h() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f8783a.f8768a;
            j jVarE = kVar.e();
            c bVar = kVar.f8819e;
            if (!(bVar instanceof h)) {
                bVar = new b(f5, bVar);
            }
            jVarE.f8809e = bVar;
            c bVar2 = kVar.f8820f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new b(f5, bVar2);
            }
            jVarE.f8810f = bVar2;
            c bVar3 = kVar.f8822h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new b(f5, bVar3);
            }
            jVarE.f8812h = bVar3;
            c bVar4 = kVar.f8821g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new b(f5, bVar4);
            }
            jVarE.f8811g = bVar4;
            k kVarA = jVarE.a();
            this.f8793m = kVarA;
            float f10 = this.f8783a.f8776i;
            RectF rectF = this.j;
            rectF.set(g());
            float strokeWidth = h() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f8798r.a(kVarA, f10, rectF, null, this.f8790h);
            b(g(), path);
            this.f8787e = false;
        }
        f fVar = this.f8783a;
        fVar.getClass();
        if (fVar.f8779n > 0) {
            int i10 = Build.VERSION.SDK_INT;
            if (!this.f8783a.f8768a.d(g()) && !path.isConvex() && i10 < 29) {
                canvas.save();
                double d9 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d9)) * ((double) this.f8783a.f8780o)), (int) (Math.cos(Math.toRadians(d9)) * ((double) this.f8783a.f8780o)));
                if (this.f8803w) {
                    RectF rectF2 = this.f8802v;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f8783a.f8779n * 2) + ((int) rectF2.width()) + iWidth, (this.f8783a.f8779n * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f11 = (getBounds().left - this.f8783a.f8779n) - iWidth;
                    float f12 = (getBounds().top - this.f8783a.f8779n) - iHeight;
                    canvas2.translate(-f11, -f12);
                    d(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    d(canvas);
                    canvas.restore();
                }
            }
        }
        f fVar2 = this.f8783a;
        Paint.Style style = fVar2.f8781p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, fVar2.f8768a, g());
        }
        if (h()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.f8820f.a(rectF) * this.f8783a.f8776i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        Paint paint = this.f8795o;
        Path path = this.f8790h;
        k kVar = this.f8793m;
        RectF rectF = this.j;
        rectF.set(g());
        float strokeWidth = h() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, path, kVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f8791i;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8783a.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f8783a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f8783a.getClass();
        if (this.f8783a.f8768a.d(g())) {
            outline.setRoundRect(getBounds(), this.f8783a.f8768a.f8819e.a(g()) * this.f8783a.f8776i);
            return;
        }
        RectF rectFG = g();
        Path path = this.f8789g;
        b(rectFG, path);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            P5.b.a(outline, path);
            return;
        }
        if (i7 >= 29) {
            try {
                P5.a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            P5.a.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f8783a.f8774g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f8789g;
        b(rectFG, path);
        Region region2 = this.f8792l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f8783a.f8781p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f8795o.getStrokeWidth() > 0.0f;
    }

    public final void i(Context context) {
        this.f8783a.f8769b = new Q5.a(context);
        n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f8787e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!super.isStateful() && ((colorStateList = this.f8783a.f8772e) == null || !colorStateList.isStateful())) {
            this.f8783a.getClass();
            ColorStateList colorStateList3 = this.f8783a.f8771d;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList2 = this.f8783a.f8770c) == null || !colorStateList2.isStateful())) {
                return false;
            }
        }
        return true;
    }

    public final void j(float f5) {
        f fVar = this.f8783a;
        if (fVar.f8778m != f5) {
            fVar.f8778m = f5;
            n();
        }
    }

    public final void k(ColorStateList colorStateList) {
        f fVar = this.f8783a;
        if (fVar.f8770c != colorStateList) {
            fVar.f8770c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean l(int[] iArr) {
        boolean z3;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f8783a.f8770c == null || color2 == (colorForState2 = this.f8783a.f8770c.getColorForState(iArr, (color2 = (paint2 = this.f8794n).getColor())))) {
            z3 = false;
        } else {
            paint2.setColor(colorForState2);
            z3 = true;
        }
        if (this.f8783a.f8771d == null || color == (colorForState = this.f8783a.f8771d.getColorForState(iArr, (color = (paint = this.f8795o).getColor())))) {
            return z3;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f8799s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f8800t;
        f fVar = this.f8783a;
        ColorStateList colorStateList = fVar.f8772e;
        PorterDuff.Mode mode = fVar.f8773f;
        Paint paint = this.f8794n;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iC = c(color);
            this.f8801u = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.f8801u = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.f8799s = porterDuffColorFilter;
        this.f8783a.getClass();
        this.f8800t = null;
        this.f8783a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f8799s) && Objects.equals(porterDuffColorFilter3, this.f8800t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f8783a = new f(this.f8783a);
        return this;
    }

    public final void n() {
        f fVar = this.f8783a;
        float f5 = fVar.f8778m + 0.0f;
        fVar.f8779n = (int) Math.ceil(0.75f * f5);
        this.f8783a.f8780o = (int) Math.ceil(f5 * 0.25f);
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f8787e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, R5.h
    public boolean onStateChange(int[] iArr) {
        boolean z3 = l(iArr) || m();
        if (z3) {
            invalidateSelf();
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        f fVar = this.f8783a;
        if (fVar.k != i7) {
            fVar.k = i7;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8783a.getClass();
        super.invalidateSelf();
    }

    @Override // Z5.v
    public final void setShapeAppearanceModel(k kVar) {
        this.f8783a.f8768a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        setTintList(ColorStateList.valueOf(i7));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f8783a.f8772e = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f8783a;
        if (fVar.f8773f != mode) {
            fVar.f8773f = mode;
            m();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i7, int i9) {
        this(k.b(context, attributeSet, i7, i9).a());
    }

    public g(k kVar) {
        this(new f(kVar));
    }

    public g(f fVar) {
        m mVar;
        this.f8784b = new t[4];
        this.f8785c = new t[4];
        this.f8786d = new BitSet(8);
        this.f8788f = new Matrix();
        this.f8789g = new Path();
        this.f8790h = new Path();
        this.f8791i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.f8792l = new Region();
        Paint paint = new Paint(1);
        this.f8794n = paint;
        Paint paint2 = new Paint(1);
        this.f8795o = paint2;
        this.f8796p = new Y5.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f8825a;
        } else {
            mVar = new m();
        }
        this.f8798r = mVar;
        this.f8802v = new RectF();
        this.f8803w = true;
        this.f8783a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        l(getState());
        this.f8797q = new V6.c(this, 21);
    }
}
