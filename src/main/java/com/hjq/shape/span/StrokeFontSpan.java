package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class StrokeFontSpan extends CommonFontSpan {
    private final Paint mStrokePaint = new Paint();
    private int mTextStrokeColor;
    private int mTextStrokeSize;

    @Override // com.hjq.shape.span.CommonFontSpan
    public void onDraw(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, int i7, int i9, float f5, int i10, int i11, int i12) {
        this.mStrokePaint.set(paint);
        this.mStrokePaint.setAntiAlias(true);
        this.mStrokePaint.setDither(true);
        this.mStrokePaint.setTextSize(paint.getTextSize());
        this.mStrokePaint.setStrokeWidth(this.mTextStrokeSize);
        this.mStrokePaint.setStyle(Paint.Style.STROKE);
        this.mStrokePaint.setColor(this.mTextStrokeColor);
        canvas.drawText(charSequence, i7, i9, f5, i11, this.mStrokePaint);
    }

    @Override // com.hjq.shape.span.CommonFontSpan
    public float onMeasure(@NonNull Paint paint, @Nullable Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, int i7, int i9) {
        return super.onMeasure(paint, fontMetricsInt, charSequence, i7, i9);
    }

    public StrokeFontSpan setTextStrokeColor(int i7) {
        this.mTextStrokeColor = i7;
        return this;
    }

    public StrokeFontSpan setTextStrokeSize(int i7) {
        this.mTextStrokeSize = i7;
        return this;
    }
}
