package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CommonFontSpan extends ReplacementSpan {
    private float mMeasureTextWidth;

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i7, int i9, float f5, int i10, int i11, int i12, @NonNull Paint paint) {
        int alpha = paint.getAlpha();
        if (alpha != 255) {
            paint.setAlpha(255);
        }
        onDraw(canvas, paint, charSequence, i7, i9, f5, i10, i11, i12);
        paint.setAlpha(alpha);
    }

    public float getMeasureTextWidth() {
        return this.mMeasureTextWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i7, int i9, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        this.mMeasureTextWidth = onMeasure(paint, fontMetricsInt, charSequence, i7, i9);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        if (fontMetricsInt != null) {
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return (int) this.mMeasureTextWidth;
    }

    public abstract void onDraw(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, int i7, int i9, float f5, int i10, int i11, int i12);

    public float onMeasure(@NonNull Paint paint, @Nullable Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, int i7, int i9) {
        return paint.measureText(charSequence, i7, i9);
    }
}
