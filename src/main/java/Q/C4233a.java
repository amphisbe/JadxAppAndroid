package q;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4233a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f36111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f36112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f36113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f36114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36115e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f36118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f36119i;
    public ColorStateList j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36116f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36117g = true;
    public PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    public C4233a(ColorStateList colorStateList, float f5) {
        this.f36111a = f5;
        Paint paint = new Paint(5);
        this.f36112b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f36118h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f36118h.getDefaultColor()));
        this.f36113c = new RectF();
        this.f36114d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f36113c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f36114d;
        rect2.set(rect);
        if (this.f36116f) {
            rect2.inset((int) Math.ceil(b.a(this.f36115e, this.f36111a, this.f36117g)), (int) Math.ceil(b.b(this.f36115e, this.f36111a, this.f36117g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z3;
        Paint paint = this.f36112b;
        if (this.f36119i == null || paint.getColorFilter() != null) {
            z3 = false;
        } else {
            paint.setColorFilter(this.f36119i);
            z3 = true;
        }
        RectF rectF = this.f36113c;
        float f5 = this.f36111a;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (z3) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f36114d, this.f36111a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f36118h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f36118h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f36112b;
        boolean z3 = colorForState != paint.getColor();
        if (z3) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.j;
        if (colorStateList2 == null || (mode = this.k) == null) {
            return z3;
        }
        this.f36119i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f36112b.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f36112b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.f36119i = a(colorStateList, this.k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.k = mode;
        this.f36119i = a(this.j, mode);
        invalidateSelf();
    }
}
