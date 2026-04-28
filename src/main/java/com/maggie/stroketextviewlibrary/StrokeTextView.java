package com.maggie.stroketextviewlibrary;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import n.C3961e0;
import x8.AbstractC4605a;

/* JADX INFO: loaded from: classes3.dex */
public class StrokeTextView extends C3961e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f24182b;

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24182b = null;
        TextView textView = new TextView(context, attributeSet);
        this.f24182b = textView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4605a.f38776a);
        float f5 = typedArrayObtainStyledAttributes.getFloat(0, 6.0f);
        int color = typedArrayObtainStyledAttributes.getColor(1, Color.parseColor("#000000"));
        TextPaint paint = textView.getPaint();
        paint.setStrokeWidth(f5);
        paint.setStyle(Paint.Style.STROKE);
        textView.setTextColor(color);
        textView.setGravity(getGravity());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        this.f24182b.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // n.C3961e0, android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        this.f24182b.layout(i7, i9, i10, i11);
    }

    @Override // n.C3961e0, android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        TextView textView = this.f24182b;
        CharSequence text = textView.getText();
        if (text == null || !text.equals(getText())) {
            textView.setText(getText());
            postInvalidate();
        }
        textView.measure(i7, i9);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f24182b.setLayoutParams(layoutParams);
    }
}
