package C3;

import A0.f;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ImageSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f862g;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i7, int i9, float f5, int i10, int i11, int i12, Paint paint) {
        int i13;
        int iHeight;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        Drawable drawable = getDrawable();
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "drawable.bounds");
        int iD = AbstractC4428f.d(this.f862g);
        Rect rect = this.f857b;
        if (iD == 0) {
            i13 = rect.bottom;
        } else {
            if (iD == 1) {
                iHeight = (((((i11 * 2) + paint.getFontMetricsInt().ascent) + paint.getFontMetricsInt().descent) / 2) - (bounds.bottom / 2)) - (rect.height() / 2);
                canvas.translate(f5 + rect.left, iHeight);
                drawable.draw(canvas);
                canvas.restore();
            }
            if (iD != 2) {
                throw new f();
            }
            i13 = rect.bottom;
        }
        iHeight = i10 - i13;
        canvas.translate(f5 + rect.left, iHeight);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        WeakReference weakReference = this.f859d;
        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawable == null) {
            drawable = super.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "");
            double intrinsicWidth = ((double) drawable.getIntrinsicWidth()) / ((double) drawable.getIntrinsicHeight());
            int iWidth = this.f856a;
            Rect rect = this.f860e;
            if (iWidth <= 0) {
                iWidth = iWidth == -1 ? rect.width() : drawable.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.f856a != -1 && drawable.getIntrinsicWidth() > drawable.getIntrinsicHeight()) {
                intrinsicHeight = (int) (((double) iWidth) / intrinsicWidth);
            } else if (drawable.getIntrinsicWidth() < drawable.getIntrinsicHeight()) {
                iWidth = (int) (((double) intrinsicHeight) * intrinsicWidth);
            }
            Rect rect2 = this.f861f;
            drawable.getPadding(rect2);
            Rect rect3 = this.f858c;
            int iMax = rect3.left + rect3.right + rect2.left + rect2.right + iWidth;
            int iMax2 = rect3.top + rect3.bottom + rect2.top + rect2.bottom + intrinsicHeight;
            if (drawable instanceof NinePatchDrawable) {
                NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) drawable;
                iMax = Math.max(iMax, ninePatchDrawable.getIntrinsicWidth());
                iMax2 = Math.max(iMax2, ninePatchDrawable.getIntrinsicHeight());
            }
            drawable.getBounds().set(0, 0, iMax, iMax2);
            this.f859d = new WeakReference(drawable);
            Intrinsics.checkNotNullExpressionValue(drawable, "super.getDrawable().appl…Reference(this)\n        }");
        }
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i7, int i9, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        if (this.f856a == -1) {
            Rect rect = new Rect();
            paint.getTextBounds(text.toString(), i7, i9, rect);
            Paint.FontMetricsInt fontMetricsInt3 = paint.getFontMetricsInt();
            this.f860e.set(0, 0, rect.width(), fontMetricsInt3.descent - fontMetricsInt3.ascent);
        }
        Rect bounds = getDrawable().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "drawable.bounds");
        int iHeight = bounds.height();
        Rect rect2 = this.f857b;
        if (fontMetricsInt != null) {
            int iD = AbstractC4428f.d(this.f862g);
            if (iD == 0) {
                int i10 = fontMetricsInt2.descent;
                fontMetricsInt.ascent = (((i10 - iHeight) - i10) - rect2.top) - rect2.bottom;
                fontMetricsInt.descent = 0;
            } else if (iD == 1) {
                int i11 = fontMetricsInt2.descent;
                int i12 = fontMetricsInt2.ascent;
                int i13 = (i12 - ((iHeight - (i11 - i12)) / 2)) - rect2.top;
                fontMetricsInt.ascent = i13;
                fontMetricsInt.descent = i13 + iHeight + rect2.bottom;
            } else if (iD == 2) {
                fontMetricsInt.ascent = ((fontMetricsInt2.descent - iHeight) - rect2.top) - rect2.bottom;
                fontMetricsInt.descent = 0;
            }
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
        return bounds.right + rect2.left + rect2.right;
    }
}
