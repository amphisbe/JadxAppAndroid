package com.bytedance.sdk.openadsdk.core.ys;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.VN;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends TextView {
    public CjQ(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        setTextDirection(5);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i9) {
        try {
            super.onMeasure(i7, i9);
        } catch (Throwable th) {
            VN.JXf("PAGTextView", th.toString());
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i7, int i9, int i10, int i11) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i9, i10, i11);
    }

    @Override // android.widget.TextView
    public void setGravity(int i7) {
        super.setGravity(JEb.ZAy(i7));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(JEb.ZAy(this, layoutParams));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i7, int i9, int i10, int i11) {
        super.setPaddingRelative(i7, i9, i10, i11);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public CjQ(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ZAy();
    }
}
