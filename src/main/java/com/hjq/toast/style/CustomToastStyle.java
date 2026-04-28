package com.hjq.toast.style;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hjq.toast.config.IToastStyle;

/* JADX INFO: loaded from: classes3.dex */
public class CustomToastStyle implements IToastStyle<View> {
    private final int mGravity;
    private final float mHorizontalMargin;
    private final int mLayoutId;
    private final float mVerticalMargin;
    private final int mXOffset;
    private final int mYOffset;

    public CustomToastStyle(int i7) {
        this(i7, 17);
    }

    @Override // com.hjq.toast.config.IToastStyle
    public View createView(Context context) {
        return LayoutInflater.from(context).inflate(this.mLayoutId, (ViewGroup) null);
    }

    @Override // com.hjq.toast.config.IToastStyle
    public int getGravity() {
        return this.mGravity;
    }

    @Override // com.hjq.toast.config.IToastStyle
    public float getHorizontalMargin() {
        return this.mHorizontalMargin;
    }

    @Override // com.hjq.toast.config.IToastStyle
    public float getVerticalMargin() {
        return this.mVerticalMargin;
    }

    @Override // com.hjq.toast.config.IToastStyle
    public int getXOffset() {
        return this.mXOffset;
    }

    @Override // com.hjq.toast.config.IToastStyle
    public int getYOffset() {
        return this.mYOffset;
    }

    public CustomToastStyle(int i7, int i9) {
        this(i7, i9, 0, 0);
    }

    public CustomToastStyle(int i7, int i9, int i10, int i11) {
        this(i7, i9, i10, i11, 0.0f, 0.0f);
    }

    public CustomToastStyle(int i7, int i9, int i10, int i11, float f5, float f10) {
        this.mLayoutId = i7;
        this.mGravity = i9;
        this.mXOffset = i10;
        this.mYOffset = i11;
        this.mHorizontalMargin = f5;
        this.mVerticalMargin = f10;
    }
}
