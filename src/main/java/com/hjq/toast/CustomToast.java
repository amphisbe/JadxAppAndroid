package com.hjq.toast;

import android.view.View;
import android.widget.TextView;
import com.hjq.toast.config.IToast;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CustomToast implements IToast {
    private int mDuration;
    private int mGravity;
    private float mHorizontalMargin;
    private TextView mMessageView;
    private float mVerticalMargin;
    private View mView;
    private int mXOffset;
    private int mYOffset;
    private int mAnimations = android.R.style.Animation.Toast;
    private int mShortDuration = 2000;
    private int mLongDuration = 3500;

    public int getAnimationsId() {
        return this.mAnimations;
    }

    @Override // com.hjq.toast.config.IToast
    public int getDuration() {
        return this.mDuration;
    }

    @Override // com.hjq.toast.config.IToast
    public int getGravity() {
        return this.mGravity;
    }

    @Override // com.hjq.toast.config.IToast
    public float getHorizontalMargin() {
        return this.mHorizontalMargin;
    }

    public int getLongDuration() {
        return this.mLongDuration;
    }

    public int getShortDuration() {
        return this.mShortDuration;
    }

    @Override // com.hjq.toast.config.IToast
    public float getVerticalMargin() {
        return this.mVerticalMargin;
    }

    @Override // com.hjq.toast.config.IToast
    public View getView() {
        return this.mView;
    }

    @Override // com.hjq.toast.config.IToast
    public int getXOffset() {
        return this.mXOffset;
    }

    @Override // com.hjq.toast.config.IToast
    public int getYOffset() {
        return this.mYOffset;
    }

    public void setAnimationsId(int i7) {
        this.mAnimations = i7;
    }

    @Override // com.hjq.toast.config.IToast
    public void setDuration(int i7) {
        this.mDuration = i7;
    }

    @Override // com.hjq.toast.config.IToast
    public void setGravity(int i7, int i9, int i10) {
        this.mGravity = i7;
        this.mXOffset = i9;
        this.mYOffset = i10;
    }

    public void setLongDuration(int i7) {
        this.mLongDuration = i7;
    }

    @Override // com.hjq.toast.config.IToast
    public void setMargin(float f5, float f10) {
        this.mHorizontalMargin = f5;
        this.mVerticalMargin = f10;
    }

    public void setShortDuration(int i7) {
        this.mShortDuration = i7;
    }

    @Override // com.hjq.toast.config.IToast
    public void setText(int i7) {
        View view = this.mView;
        if (view == null) {
            return;
        }
        setText(view.getResources().getString(i7));
    }

    @Override // com.hjq.toast.config.IToast
    public void setView(View view) {
        this.mView = view;
        if (view == null) {
            this.mMessageView = null;
        } else {
            this.mMessageView = findMessageView(view);
        }
    }

    @Override // com.hjq.toast.config.IToast
    public void setText(CharSequence charSequence) {
        TextView textView = this.mMessageView;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }
}
