package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MultiFontSpan extends ReplacementSpan {
    private float mMeasureTextWidth;
    private final List<ReplacementSpan> mReplacementSpans;

    public MultiFontSpan(ReplacementSpan... replacementSpanArr) {
        this.mReplacementSpans = Arrays.asList(replacementSpanArr);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i7, int i9, float f5, int i10, int i11, int i12, @NonNull Paint paint) {
        Iterator<ReplacementSpan> it = this.mReplacementSpans.iterator();
        while (it.hasNext()) {
            it.next().draw(canvas, charSequence, i7, i9, f5, i10, i11, i12, paint);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i7, int i9, Paint.FontMetricsInt fontMetricsInt) {
        Iterator<ReplacementSpan> it = this.mReplacementSpans.iterator();
        while (it.hasNext()) {
            this.mMeasureTextWidth = Math.max(this.mMeasureTextWidth, it.next().getSize(paint, charSequence, i7, i9, fontMetricsInt));
        }
        return (int) this.mMeasureTextWidth;
    }

    @Override // android.text.style.ReplacementSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        Iterator<ReplacementSpan> it = this.mReplacementSpans.iterator();
        while (it.hasNext()) {
            it.next().updateDrawState(textPaint);
        }
    }

    @Override // android.text.style.ReplacementSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        super.updateMeasureState(textPaint);
        Iterator<ReplacementSpan> it = this.mReplacementSpans.iterator();
        while (it.hasNext()) {
            it.next().updateMeasureState(textPaint);
        }
    }
}
