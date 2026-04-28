package com.hjq.bar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.hjq.bar.style.LightBarStyle;
import com.hjq.bar.style.NightBarStyle;
import com.hjq.bar.style.RippleBarStyle;
import com.hjq.bar.style.TransparentBarStyle;

/* JADX INFO: loaded from: classes3.dex */
public class TitleBar extends FrameLayout implements View.OnClickListener, View.OnLayoutChangeListener {
    private static final String LOG_TAG = "TitleBar";
    private static ITitleBarStyle sGlobalStyle;
    private final ITitleBarStyle mCurrentStyle;
    private int mLeftHorizontalPadding;
    private int mLeftIconGravity;
    private int mLeftIconHeight;
    private int mLeftIconTint;
    private int mLeftIconWidth;
    private final TextView mLeftView;
    private final View mLineView;
    private OnTitleBarListener mListener;
    private int mRightHorizontalPadding;
    private int mRightIconGravity;
    private int mRightIconHeight;
    private int mRightIconTint;
    private int mRightIconWidth;
    private final TextView mRightView;
    private int mTitleHorizontalPadding;
    private int mTitleIconGravity;
    private int mTitleIconHeight;
    private int mTitleIconTint;
    private int mTitleIconWidth;
    private final TextView mTitleView;
    private int mVerticalPadding;

    public TitleBar(Context context) {
        this(context, null);
    }

    private void measureTitleBar(int i7, int i9, int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        measureChildWithMargins(this.mLeftView, iMakeMeasureSpec, 0, i11, 0);
        measureChildWithMargins(this.mTitleView, iMakeMeasureSpec2, 0, i11, 0);
        measureChildWithMargins(this.mRightView, iMakeMeasureSpec3, 0, i11, 0);
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight != this.mLeftView.getMeasuredHeight()) {
            this.mLeftView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
        if (measuredHeight != this.mTitleView.getMeasuredHeight()) {
            this.mTitleView.measure(iMakeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
        if (measuredHeight != this.mRightView.getMeasuredHeight()) {
            this.mRightView.measure(iMakeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public static void setDefaultStyle(ITitleBarStyle iTitleBarStyle) {
        sGlobalStyle = iTitleBarStyle;
    }

    public TitleBar clearLeftIconTint() {
        this.mLeftIconTint = 0;
        TitleBarSupport.clearDrawableTint(getLeftIcon());
        return this;
    }

    public TitleBar clearRightIconTint() {
        this.mRightIconTint = 0;
        TitleBarSupport.clearDrawableTint(getRightIcon());
        return this;
    }

    public TitleBar clearTitleIconTint() {
        this.mTitleIconTint = 0;
        TitleBarSupport.clearDrawableTint(getTitleIcon());
        return this;
    }

    public ITitleBarStyle getCurrentStyle() {
        return this.mCurrentStyle;
    }

    public Drawable getLeftIcon() {
        return TitleBarSupport.getTextCompoundDrawable(this.mLeftView, this.mLeftIconGravity);
    }

    public CharSequence getLeftTitle() {
        return this.mLeftView.getText();
    }

    public TextView getLeftView() {
        return this.mLeftView;
    }

    public View getLineView() {
        return this.mLineView;
    }

    public Drawable getRightIcon() {
        return TitleBarSupport.getTextCompoundDrawable(this.mRightView, this.mRightIconGravity);
    }

    public CharSequence getRightTitle() {
        return this.mRightView.getText();
    }

    public TextView getRightView() {
        return this.mRightView;
    }

    public CharSequence getTitle() {
        return this.mTitleView.getText();
    }

    public Drawable getTitleIcon() {
        return TitleBarSupport.getTextCompoundDrawable(this.mTitleView, this.mTitleIconGravity);
    }

    public TextView getTitleView() {
        return this.mTitleView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnTitleBarListener onTitleBarListener = this.mListener;
        if (onTitleBarListener == null) {
            return;
        }
        if (view == this.mLeftView) {
            onTitleBarListener.onLeftClick(this);
        } else if (view == this.mRightView) {
            onTitleBarListener.onRightClick(this);
        } else if (view == this.mTitleView) {
            onTitleBarListener.onTitleClick(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (!this.mLeftView.isClickable()) {
            this.mLeftView.setClickable(true);
        }
        if (!this.mTitleView.isClickable()) {
            this.mTitleView.setClickable(true);
        }
        if (!this.mRightView.isClickable()) {
            this.mRightView.setClickable(true);
        }
        TextView textView = this.mLeftView;
        textView.setEnabled(TitleBarSupport.containContent(textView));
        TextView textView2 = this.mTitleView;
        textView2.setEnabled(TitleBarSupport.containContent(textView2));
        TextView textView3 = this.mRightView;
        textView3.setEnabled(TitleBarSupport.containContent(textView3));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        int i10;
        super.onMeasure(i7, i9);
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        int measuredWidth2 = this.mLeftView.getMeasuredWidth();
        this.mLeftView.getMeasuredHeight();
        int measuredWidth3 = this.mTitleView.getMeasuredWidth();
        this.mTitleView.getMeasuredHeight();
        int measuredWidth4 = this.mRightView.getMeasuredWidth();
        this.mRightView.getMeasuredHeight();
        int iMax = Math.max(measuredWidth2, measuredWidth4);
        int i11 = iMax * 2;
        if (i11 + measuredWidth3 <= measuredWidth) {
            if (!TitleBarSupport.containContent(this.mLeftView)) {
                measuredWidth2 = 0;
            }
            if (!TitleBarSupport.containContent(this.mRightView)) {
                measuredWidth4 = 0;
            }
            measureTitleBar(measuredWidth2, measuredWidth3, measuredWidth4, i9);
            return;
        }
        if (iMax > measuredWidth / 3) {
            iMax = measuredWidth / 4;
            i10 = measuredWidth / 2;
        } else {
            i10 = measuredWidth - i11;
        }
        int i12 = iMax;
        if (!TitleBarSupport.containContent(this.mLeftView)) {
            iMax = 0;
        }
        measureTitleBar(iMax, i10, TitleBarSupport.containContent(this.mRightView) ? i12 : 0, i9);
    }

    public TitleBar setChildHorizontalPadding(int i7, int i9, int i10) {
        this.mLeftHorizontalPadding = i7;
        this.mTitleHorizontalPadding = i9;
        this.mRightHorizontalPadding = i10;
        TextView textView = this.mLeftView;
        int i11 = this.mVerticalPadding;
        textView.setPadding(i7, i11, i7, i11);
        TextView textView2 = this.mTitleView;
        int i12 = this.mTitleHorizontalPadding;
        int i13 = this.mVerticalPadding;
        textView2.setPadding(i12, i13, i12, i13);
        TextView textView3 = this.mRightView;
        int i14 = this.mRightHorizontalPadding;
        int i15 = this.mVerticalPadding;
        textView3.setPadding(i14, i15, i14, i15);
        return this;
    }

    public TitleBar setChildVerticalPadding(int i7) {
        this.mVerticalPadding = i7;
        TextView textView = this.mLeftView;
        int i9 = this.mLeftHorizontalPadding;
        textView.setPadding(i9, i7, i9, i7);
        TextView textView2 = this.mTitleView;
        int i10 = this.mTitleHorizontalPadding;
        int i11 = this.mVerticalPadding;
        textView2.setPadding(i10, i11, i10, i11);
        TextView textView3 = this.mRightView;
        int i12 = this.mRightHorizontalPadding;
        int i13 = this.mVerticalPadding;
        textView3.setPadding(i12, i13, i12, i13);
        return this;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams.width == -2) {
            layoutParams.width = -1;
        }
        setChildVerticalPadding(layoutParams.height == -2 ? this.mVerticalPadding : 0);
        super.setLayoutParams(layoutParams);
    }

    public TitleBar setLeftBackground(int i7) {
        return setLeftBackground(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setLeftForeground(int i7) {
        return setLeftForeground(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setLeftIcon(int i7) {
        return setLeftIcon(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setLeftIconGravity(int i7) {
        Drawable leftIcon = getLeftIcon();
        this.mLeftIconGravity = i7;
        if (leftIcon != null) {
            TitleBarSupport.setTextCompoundDrawable(this.mLeftView, leftIcon, i7);
        }
        return this;
    }

    public TitleBar setLeftIconPadding(int i7) {
        this.mLeftView.setCompoundDrawablePadding(i7);
        return this;
    }

    public TitleBar setLeftIconSize(int i7, int i9) {
        this.mLeftIconWidth = i7;
        this.mLeftIconHeight = i9;
        TitleBarSupport.setDrawableSize(getLeftIcon(), i7, i9);
        return this;
    }

    public TitleBar setLeftIconTint(int i7) {
        this.mLeftIconTint = i7;
        TitleBarSupport.setDrawableTint(getLeftIcon(), i7);
        return this;
    }

    public TitleBar setLeftTitle(int i7) {
        return setLeftTitle(getResources().getString(i7));
    }

    public TitleBar setLeftTitleColor(int i7) {
        return setLeftTitleColor(ColorStateList.valueOf(i7));
    }

    public TitleBar setLeftTitleOverflowMode(TextUtils.TruncateAt truncateAt) {
        TitleBarSupport.setTextViewEllipsize(this.mLeftView, truncateAt);
        return this;
    }

    public TitleBar setLeftTitleSize(float f5) {
        return setLeftTitleSize(2, f5);
    }

    public TitleBar setLeftTitleStyle(int i7) {
        return setLeftTitleStyle(TitleBarSupport.getTextTypeface(i7), i7);
    }

    public TitleBar setLineColor(int i7) {
        return setLineDrawable(new ColorDrawable(i7));
    }

    public TitleBar setLineDrawable(Drawable drawable) {
        TitleBarSupport.setBackground(this.mLineView, drawable);
        return this;
    }

    public TitleBar setLineSize(int i7) {
        ViewGroup.LayoutParams layoutParams = this.mLineView.getLayoutParams();
        layoutParams.height = i7;
        this.mLineView.setLayoutParams(layoutParams);
        return this;
    }

    public TitleBar setLineVisible(boolean z3) {
        this.mLineView.setVisibility(z3 ? 0 : 4);
        return this;
    }

    public TitleBar setOnTitleBarListener(OnTitleBarListener onTitleBarListener) {
        this.mListener = onTitleBarListener;
        this.mTitleView.setOnClickListener(this);
        this.mLeftView.setOnClickListener(this);
        this.mRightView.setOnClickListener(this);
        return this;
    }

    public TitleBar setRightBackground(int i7) {
        return setRightBackground(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setRightForeground(int i7) {
        return setRightForeground(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setRightIcon(int i7) {
        return setRightIcon(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setRightIconGravity(int i7) {
        Drawable rightIcon = getRightIcon();
        this.mRightIconGravity = i7;
        if (rightIcon != null) {
            TitleBarSupport.setTextCompoundDrawable(this.mRightView, rightIcon, i7);
        }
        return this;
    }

    public TitleBar setRightIconPadding(int i7) {
        this.mRightView.setCompoundDrawablePadding(i7);
        return this;
    }

    public TitleBar setRightIconSize(int i7, int i9) {
        this.mRightIconWidth = i7;
        this.mRightIconHeight = i9;
        TitleBarSupport.setDrawableSize(getRightIcon(), i7, i9);
        return this;
    }

    public TitleBar setRightIconTint(int i7) {
        this.mRightIconTint = i7;
        TitleBarSupport.setDrawableTint(getRightIcon(), i7);
        return this;
    }

    public TitleBar setRightTitle(int i7) {
        return setRightTitle(getResources().getString(i7));
    }

    public TitleBar setRightTitleColor(int i7) {
        return setRightTitleColor(ColorStateList.valueOf(i7));
    }

    public TitleBar setRightTitleOverflowMode(TextUtils.TruncateAt truncateAt) {
        TitleBarSupport.setTextViewEllipsize(this.mRightView, truncateAt);
        return this;
    }

    public TitleBar setRightTitleSize(float f5) {
        return setRightTitleSize(2, f5);
    }

    public TitleBar setRightTitleStyle(int i7) {
        return setRightTitleStyle(TitleBarSupport.getTextTypeface(i7), i7);
    }

    public TitleBar setTitle(int i7) {
        return setTitle(getResources().getString(i7));
    }

    public TitleBar setTitleColor(int i7) {
        return setTitleColor(ColorStateList.valueOf(i7));
    }

    @SuppressLint({"RtlHardcoded"})
    public TitleBar setTitleGravity(int i7) {
        int absoluteGravity = TitleBarSupport.getAbsoluteGravity(this, i7);
        if (absoluteGravity == 3) {
            if (TitleBarSupport.containContent(TitleBarSupport.isLayoutRtl(getContext()) ? this.mRightView : this.mLeftView)) {
                Log.e(LOG_TAG, "Title center of gravity for the left, the left title can not have content");
                return this;
            }
        }
        if (absoluteGravity == 5) {
            if (TitleBarSupport.containContent(TitleBarSupport.isLayoutRtl(getContext()) ? this.mLeftView : this.mRightView)) {
                Log.e(LOG_TAG, "Title center of gravity for the right, the right title can not have content");
                return this;
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTitleView.getLayoutParams();
        layoutParams.gravity = absoluteGravity;
        this.mTitleView.setLayoutParams(layoutParams);
        return this;
    }

    public TitleBar setTitleIcon(int i7) {
        return setTitleIcon(TitleBarSupport.getDrawable(getContext(), i7));
    }

    public TitleBar setTitleIconGravity(int i7) {
        Drawable titleIcon = getTitleIcon();
        this.mTitleIconGravity = i7;
        if (titleIcon != null) {
            TitleBarSupport.setTextCompoundDrawable(this.mTitleView, titleIcon, i7);
        }
        return this;
    }

    public TitleBar setTitleIconPadding(int i7) {
        this.mTitleView.setCompoundDrawablePadding(i7);
        return this;
    }

    public TitleBar setTitleIconSize(int i7, int i9) {
        this.mTitleIconWidth = i7;
        this.mTitleIconHeight = i9;
        TitleBarSupport.setDrawableSize(getTitleIcon(), i7, i9);
        return this;
    }

    public TitleBar setTitleIconTint(int i7) {
        this.mTitleIconTint = i7;
        TitleBarSupport.setDrawableTint(getTitleIcon(), i7);
        return this;
    }

    public TitleBar setTitleOverflowMode(TextUtils.TruncateAt truncateAt) {
        TitleBarSupport.setTextViewEllipsize(this.mTitleView, truncateAt);
        return this;
    }

    public TitleBar setTitleSize(float f5) {
        return setTitleSize(2, f5);
    }

    public TitleBar setTitleStyle(int i7) {
        return setTitleStyle(TitleBarSupport.getTextTypeface(i7), i7);
    }

    public TitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public TitleBar setLeftBackground(Drawable drawable) {
        TitleBarSupport.setBackground(this.mLeftView, drawable);
        return this;
    }

    public TitleBar setLeftForeground(Drawable drawable) {
        TitleBarSupport.setForeground(this.mLeftView, drawable);
        return this;
    }

    public TitleBar setLeftIcon(Drawable drawable) {
        TitleBarSupport.setDrawableTint(drawable, this.mLeftIconTint);
        TitleBarSupport.setDrawableSize(drawable, this.mLeftIconWidth, this.mLeftIconHeight);
        TitleBarSupport.setTextCompoundDrawable(this.mLeftView, drawable, this.mLeftIconGravity);
        return this;
    }

    public TitleBar setLeftTitle(CharSequence charSequence) {
        this.mLeftView.setText(charSequence);
        return this;
    }

    public TitleBar setLeftTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mLeftView.setTextColor(colorStateList);
        }
        return this;
    }

    public TitleBar setLeftTitleSize(int i7, float f5) {
        this.mLeftView.setTextSize(i7, f5);
        return this;
    }

    public TitleBar setLeftTitleStyle(Typeface typeface, int i7) {
        this.mLeftView.setTypeface(typeface, i7);
        return this;
    }

    public TitleBar setRightBackground(Drawable drawable) {
        TitleBarSupport.setBackground(this.mRightView, drawable);
        return this;
    }

    public TitleBar setRightForeground(Drawable drawable) {
        TitleBarSupport.setForeground(this.mRightView, drawable);
        return this;
    }

    public TitleBar setRightIcon(Drawable drawable) {
        TitleBarSupport.setDrawableTint(drawable, this.mRightIconTint);
        TitleBarSupport.setDrawableSize(drawable, this.mRightIconWidth, this.mRightIconHeight);
        TitleBarSupport.setTextCompoundDrawable(this.mRightView, drawable, this.mRightIconGravity);
        return this;
    }

    public TitleBar setRightTitle(CharSequence charSequence) {
        this.mRightView.setText(charSequence);
        return this;
    }

    public TitleBar setRightTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mRightView.setTextColor(colorStateList);
        }
        return this;
    }

    public TitleBar setRightTitleSize(int i7, float f5) {
        this.mRightView.setTextSize(i7, f5);
        return this;
    }

    public TitleBar setRightTitleStyle(Typeface typeface, int i7) {
        this.mRightView.setTypeface(typeface, i7);
        return this;
    }

    public TitleBar setTitle(CharSequence charSequence) {
        this.mTitleView.setText(charSequence);
        return this;
    }

    public TitleBar setTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mTitleView.setTextColor(colorStateList);
        }
        return this;
    }

    public TitleBar setTitleIcon(Drawable drawable) {
        TitleBarSupport.setDrawableTint(drawable, this.mTitleIconTint);
        TitleBarSupport.setDrawableSize(drawable, this.mTitleIconWidth, this.mTitleIconHeight);
        TitleBarSupport.setTextCompoundDrawable(this.mTitleView, drawable, this.mTitleIconGravity);
        return this;
    }

    public TitleBar setTitleSize(int i7, float f5) {
        this.mTitleView.setTextSize(i7, f5);
        return this;
    }

    public TitleBar setTitleStyle(Typeface typeface, int i7) {
        this.mTitleView.setTypeface(typeface, i7);
        return this;
    }

    public TitleBar(Context context, AttributeSet attributeSet, int i7) {
        ColorStateList titleColor;
        ColorStateList leftTitleColor;
        ColorStateList rightTitleColor;
        float titleSize;
        float leftTitleSize;
        float rightTitleSize;
        int titleStyle;
        int leftTitleStyle;
        int rightTitleStyle;
        TextUtils.TruncateAt titleOverflowMode;
        TextUtils.TruncateAt leftTitleOverflowMode;
        TextUtils.TruncateAt rightTitleOverflowMode;
        Drawable backButtonDrawable;
        super(context, attributeSet, i7);
        this.mRightIconTint = 0;
        if (sGlobalStyle == null) {
            sGlobalStyle = new LightBarStyle();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TitleBar, 0, R.style.TitleBarDefaultStyle);
        int i9 = typedArrayObtainStyledAttributes.getInt(R.styleable.TitleBar_barStyle, 0);
        if (i9 == 16) {
            this.mCurrentStyle = new LightBarStyle();
        } else if (i9 == 32) {
            this.mCurrentStyle = new NightBarStyle();
        } else if (i9 == 48) {
            this.mCurrentStyle = new TransparentBarStyle();
        } else if (i9 != 64) {
            this.mCurrentStyle = sGlobalStyle;
        } else {
            this.mCurrentStyle = new RippleBarStyle();
        }
        TextView textViewCreateTitleView = this.mCurrentStyle.createTitleView(context);
        this.mTitleView = textViewCreateTitleView;
        TextView textViewCreateLeftView = this.mCurrentStyle.createLeftView(context);
        this.mLeftView = textViewCreateLeftView;
        TextView textViewCreateRightView = this.mCurrentStyle.createRightView(context);
        this.mRightView = textViewCreateRightView;
        View viewCreateLineView = this.mCurrentStyle.createLineView(context);
        this.mLineView = viewCreateLineView;
        textViewCreateTitleView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 17));
        textViewCreateLeftView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388627));
        textViewCreateRightView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388629));
        viewCreateLineView.setLayoutParams(new FrameLayout.LayoutParams(-1, this.mCurrentStyle.getLineSize(context), 80));
        setTitleIconGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.TitleBar_titleIconGravity, this.mCurrentStyle.getTitleIconGravity(context)));
        setLeftIconGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.TitleBar_leftIconGravity, this.mCurrentStyle.getLeftIconGravity(context)));
        setRightIconGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.TitleBar_rightIconGravity, this.mCurrentStyle.getRightIconGravity(context)));
        setTitleIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_titleIconWidth, this.mCurrentStyle.getTitleIconWidth(context)), typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_titleIconHeight, this.mCurrentStyle.getTitleIconHeight(context)));
        setLeftIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_leftIconWidth, this.mCurrentStyle.getLeftIconWidth(context)), typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_leftIconHeight, this.mCurrentStyle.getLeftIconHeight(context)));
        setRightIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_rightIconWidth, this.mCurrentStyle.getRightIconWidth(context)), typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_rightIconHeight, this.mCurrentStyle.getRightIconHeight(context)));
        setTitleIconPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_titleIconPadding, this.mCurrentStyle.getTitleIconPadding(context)));
        setLeftIconPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_leftIconPadding, this.mCurrentStyle.getLeftIconPadding(context)));
        setRightIconPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_rightIconPadding, this.mCurrentStyle.getRightIconPadding(context)));
        int i10 = R.styleable.TitleBar_title;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            setTitle(typedArrayObtainStyledAttributes.getResourceId(i10, 0) != R.string.bar_string_placeholder ? typedArrayObtainStyledAttributes.getString(i10) : this.mCurrentStyle.getTitle(context));
        }
        int i11 = R.styleable.TitleBar_leftTitle;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            setLeftTitle(typedArrayObtainStyledAttributes.getResourceId(i11, 0) != R.string.bar_string_placeholder ? typedArrayObtainStyledAttributes.getString(i11) : this.mCurrentStyle.getLeftTitle(context));
        }
        int i12 = R.styleable.TitleBar_rightTitle;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            setRightTitle(typedArrayObtainStyledAttributes.getResourceId(i12, 0) != R.string.bar_string_placeholder ? typedArrayObtainStyledAttributes.getString(i12) : this.mCurrentStyle.getRightTitle(context));
        }
        int i13 = R.styleable.TitleBar_titleIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setTitleIconTint(typedArrayObtainStyledAttributes.getColor(i13, 0));
        }
        int i14 = R.styleable.TitleBar_leftIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setLeftIconTint(typedArrayObtainStyledAttributes.getColor(i14, 0));
        }
        int i15 = R.styleable.TitleBar_rightIconTint;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setRightIconTint(typedArrayObtainStyledAttributes.getColor(i15, 0));
        }
        int i16 = R.styleable.TitleBar_titleIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            setTitleIcon(TitleBarSupport.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(i16, 0)));
        }
        int i17 = R.styleable.TitleBar_leftIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            if (typedArrayObtainStyledAttributes.getResourceId(i17, 0) != R.drawable.bar_drawable_placeholder) {
                backButtonDrawable = TitleBarSupport.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(i17, 0));
            } else {
                backButtonDrawable = this.mCurrentStyle.getBackButtonDrawable(context);
            }
            setLeftIcon(backButtonDrawable);
        }
        int i18 = R.styleable.TitleBar_rightIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            setRightIcon(TitleBarSupport.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(i18, 0)));
        }
        int i19 = R.styleable.TitleBar_titleColor;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            titleColor = typedArrayObtainStyledAttributes.getColorStateList(i19);
        } else {
            titleColor = this.mCurrentStyle.getTitleColor(context);
        }
        setTitleColor(titleColor);
        int i20 = R.styleable.TitleBar_leftTitleColor;
        if (typedArrayObtainStyledAttributes.hasValue(i20)) {
            leftTitleColor = typedArrayObtainStyledAttributes.getColorStateList(i20);
        } else {
            leftTitleColor = this.mCurrentStyle.getLeftTitleColor(context);
        }
        setLeftTitleColor(leftTitleColor);
        int i21 = R.styleable.TitleBar_rightTitleColor;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            rightTitleColor = typedArrayObtainStyledAttributes.getColorStateList(i21);
        } else {
            rightTitleColor = this.mCurrentStyle.getRightTitleColor(context);
        }
        setRightTitleColor(rightTitleColor);
        int i22 = R.styleable.TitleBar_titleSize;
        if (typedArrayObtainStyledAttributes.hasValue(i22)) {
            titleSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i22, 0);
        } else {
            titleSize = this.mCurrentStyle.getTitleSize(context);
        }
        setTitleSize(0, titleSize);
        int i23 = R.styleable.TitleBar_leftTitleSize;
        if (typedArrayObtainStyledAttributes.hasValue(i23)) {
            leftTitleSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i23, 0);
        } else {
            leftTitleSize = this.mCurrentStyle.getLeftTitleSize(context);
        }
        setLeftTitleSize(0, leftTitleSize);
        int i24 = R.styleable.TitleBar_rightTitleSize;
        if (typedArrayObtainStyledAttributes.hasValue(i24)) {
            rightTitleSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i24, 0);
        } else {
            rightTitleSize = this.mCurrentStyle.getRightTitleSize(context);
        }
        setRightTitleSize(0, rightTitleSize);
        int i25 = R.styleable.TitleBar_titleStyle;
        if (typedArrayObtainStyledAttributes.hasValue(i25)) {
            titleStyle = typedArrayObtainStyledAttributes.getInt(i25, 0);
        } else {
            titleStyle = this.mCurrentStyle.getTitleStyle(context);
        }
        setTitleStyle(this.mCurrentStyle.getTitleTypeface(context, titleStyle), titleStyle);
        int i26 = R.styleable.TitleBar_leftTitleStyle;
        if (typedArrayObtainStyledAttributes.hasValue(i26)) {
            leftTitleStyle = typedArrayObtainStyledAttributes.getInt(i26, 0);
        } else {
            leftTitleStyle = this.mCurrentStyle.getLeftTitleStyle(context);
        }
        setLeftTitleStyle(this.mCurrentStyle.getLeftTitleTypeface(context, leftTitleStyle), leftTitleStyle);
        int i27 = R.styleable.TitleBar_rightTitleStyle;
        if (typedArrayObtainStyledAttributes.hasValue(i27)) {
            rightTitleStyle = typedArrayObtainStyledAttributes.getInt(i27, 0);
        } else {
            rightTitleStyle = this.mCurrentStyle.getRightTitleStyle(context);
        }
        setRightTitleStyle(this.mCurrentStyle.getRightTitleTypeface(context, rightTitleStyle), rightTitleStyle);
        int i28 = R.styleable.TitleBar_titleOverflowMode;
        if (typedArrayObtainStyledAttributes.hasValue(i28)) {
            titleOverflowMode = TitleBarSupport.convertIntToTruncateAtEnum(typedArrayObtainStyledAttributes.getInt(i28, 0));
        } else {
            titleOverflowMode = this.mCurrentStyle.getTitleOverflowMode(context);
        }
        setTitleOverflowMode(titleOverflowMode);
        int i29 = R.styleable.TitleBar_leftTitleOverflowMode;
        if (typedArrayObtainStyledAttributes.hasValue(i29)) {
            leftTitleOverflowMode = TitleBarSupport.convertIntToTruncateAtEnum(typedArrayObtainStyledAttributes.getInt(i29, 0));
        } else {
            leftTitleOverflowMode = this.mCurrentStyle.getLeftTitleOverflowMode(context);
        }
        setLeftTitleOverflowMode(leftTitleOverflowMode);
        int i30 = R.styleable.TitleBar_rightTitleOverflowMode;
        if (typedArrayObtainStyledAttributes.hasValue(i30)) {
            rightTitleOverflowMode = TitleBarSupport.convertIntToTruncateAtEnum(typedArrayObtainStyledAttributes.getInt(i30, 0));
        } else {
            rightTitleOverflowMode = this.mCurrentStyle.getRightTitleOverflowMode(context);
        }
        setRightTitleOverflowMode(rightTitleOverflowMode);
        int i31 = R.styleable.TitleBar_titleGravity;
        if (typedArrayObtainStyledAttributes.hasValue(i31)) {
            setTitleGravity(typedArrayObtainStyledAttributes.getInt(i31, 0));
        }
        int i32 = R.styleable.TitleBar_android_background;
        if (typedArrayObtainStyledAttributes.hasValue(i32) && typedArrayObtainStyledAttributes.getResourceId(i32, 0) == R.drawable.bar_drawable_placeholder) {
            TitleBarSupport.setBackground(this, this.mCurrentStyle.getTitleBarBackground(context));
        }
        int i33 = R.styleable.TitleBar_leftBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i33)) {
            setLeftBackground(typedArrayObtainStyledAttributes.getResourceId(i33, 0) != R.drawable.bar_drawable_placeholder ? typedArrayObtainStyledAttributes.getDrawable(i33) : this.mCurrentStyle.getLeftTitleBackground(context));
        }
        int i34 = R.styleable.TitleBar_rightBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i34)) {
            setRightBackground(typedArrayObtainStyledAttributes.getResourceId(i34, 0) != R.drawable.bar_drawable_placeholder ? typedArrayObtainStyledAttributes.getDrawable(i34) : this.mCurrentStyle.getRightTitleBackground(context));
        }
        int i35 = R.styleable.TitleBar_leftForeground;
        if (typedArrayObtainStyledAttributes.hasValue(i35)) {
            setLeftForeground(typedArrayObtainStyledAttributes.getResourceId(i35, 0) != R.drawable.bar_drawable_placeholder ? typedArrayObtainStyledAttributes.getDrawable(i35) : this.mCurrentStyle.getLeftTitleForeground(context));
        }
        int i36 = R.styleable.TitleBar_rightForeground;
        if (typedArrayObtainStyledAttributes.hasValue(i36)) {
            setRightForeground(typedArrayObtainStyledAttributes.getResourceId(i36, 0) != R.drawable.bar_drawable_placeholder ? typedArrayObtainStyledAttributes.getDrawable(i36) : this.mCurrentStyle.getRightTitleForeground(context));
        }
        setLineVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.TitleBar_lineVisible, this.mCurrentStyle.isLineVisible(context)));
        int i37 = R.styleable.TitleBar_lineDrawable;
        if (typedArrayObtainStyledAttributes.hasValue(i37)) {
            setLineDrawable(typedArrayObtainStyledAttributes.getResourceId(i37, 0) != R.drawable.bar_drawable_placeholder ? typedArrayObtainStyledAttributes.getDrawable(i37) : this.mCurrentStyle.getLineDrawable(context));
        }
        int i38 = R.styleable.TitleBar_lineSize;
        if (typedArrayObtainStyledAttributes.hasValue(i38)) {
            setLineSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(i38, 0));
        }
        this.mLeftHorizontalPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_leftHorizontalPadding, this.mCurrentStyle.getLeftHorizontalPadding(context));
        this.mTitleHorizontalPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_titleHorizontalPadding, this.mCurrentStyle.getTitleHorizontalPadding(context));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_rightHorizontalPadding, this.mCurrentStyle.getRightHorizontalPadding(context));
        this.mRightHorizontalPadding = dimensionPixelSize;
        setChildHorizontalPadding(this.mLeftHorizontalPadding, this.mTitleHorizontalPadding, dimensionPixelSize);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TitleBar_childVerticalPadding, this.mCurrentStyle.getChildVerticalPadding(context));
        this.mVerticalPadding = dimensionPixelSize2;
        setChildVerticalPadding(dimensionPixelSize2);
        typedArrayObtainStyledAttributes.recycle();
        addView(textViewCreateTitleView, 0);
        addView(textViewCreateLeftView, 1);
        addView(textViewCreateRightView, 2);
        addView(viewCreateLineView, 3);
        addOnLayoutChangeListener(this);
        if (isInEditMode()) {
            measure(0, 0);
            textViewCreateTitleView.measure(0, 0);
            textViewCreateLeftView.measure(0, 0);
            textViewCreateRightView.measure(0, 0);
            int iMax = Math.max((this.mLeftHorizontalPadding * 2) + textViewCreateLeftView.getMeasuredWidth(), (this.mRightHorizontalPadding * 2) + textViewCreateRightView.getMeasuredWidth());
            ((ViewGroup.MarginLayoutParams) textViewCreateTitleView.getLayoutParams()).setMargins(iMax, 0, iMax, 0);
        }
    }
}
