package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hjq.shape.drawable.ExtendStateListDrawable;
import com.hjq.shape.drawable.ShapeDrawable;
import com.hjq.shape.styleable.IShapeDrawableStyleable;
import com.ss.ttm.player.C;

/* JADX INFO: loaded from: classes3.dex */
public final class ShapeDrawableBuilder {
    private static final int NO_COLOR = 0;
    private int mAngle;
    private float mBottomLeftRadius;
    private float mBottomRightRadius;
    private float mCenterX;
    private float mCenterY;
    private int mDashGap;
    private int mDashWidth;
    private int mGradientRadius;
    private int mGradientType;
    private int mInnerRadius;
    private float mInnerRadiusRatio;
    private int mLineGravity;
    private int mShadowColor;
    private int mShadowOffsetX;
    private int mShadowOffsetY;
    private int mShadowSize;
    private int mShape;
    private int mShapeHeight;
    private int mShapeWidth;
    private Integer mSolidCheckedColor;
    private int mSolidColor;
    private Integer mSolidDisabledColor;
    private Integer mSolidFocusedColor;
    private int[] mSolidGradientColors;
    private Integer mSolidPressedColor;
    private Integer mSolidSelectedColor;
    private Integer mStrokeCheckedColor;
    private int mStrokeColor;
    private Integer mStrokeDisabledColor;
    private Integer mStrokeFocusedColor;
    private int[] mStrokeGradientColors;
    private Integer mStrokePressedColor;
    private Integer mStrokeSelectedColor;
    private int mStrokeWidth;
    private int mThickness;
    private float mThicknessRatio;
    private float mTopLeftRadius;
    private float mTopRightRadius;
    private boolean mUseLevel;
    private final View mView;

    public ShapeDrawableBuilder(View view, TypedArray typedArray, IShapeDrawableStyleable iShapeDrawableStyleable) {
        this.mView = view;
        this.mShape = typedArray.getInt(iShapeDrawableStyleable.getShapeTypeStyleable(), 0);
        this.mShapeWidth = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeWidthStyleable(), -1);
        this.mShapeHeight = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeHeightStyleable(), -1);
        this.mSolidColor = typedArray.getColor(iShapeDrawableStyleable.getSolidColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidPressedColorStyleable())) {
            this.mSolidPressedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidPressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getSolidCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getSolidCheckedColorStyleable())) {
            this.mSolidCheckedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidDisabledColorStyleable())) {
            this.mSolidDisabledColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidFocusedColorStyleable())) {
            this.mSolidFocusedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidSelectedColorStyleable())) {
            this.mSolidSelectedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidSelectedColorStyleable(), 0));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusStyleable(), 0);
        this.mTopLeftRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getTopLeftRadiusStyleable(), dimensionPixelSize);
        this.mTopRightRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getTopRightRadiusStyleable(), dimensionPixelSize);
        this.mBottomLeftRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getBottomLeftRadiusStyleable(), dimensionPixelSize);
        this.mBottomRightRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getBottomRightRadiusStyleable(), dimensionPixelSize);
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getSolidEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getSolidCenterColorStyleable())) {
                this.mSolidGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidEndColorStyleable(), 0)};
            } else {
                this.mSolidGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidEndColorStyleable(), 0)};
            }
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getStrokeEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeCenterColorStyleable())) {
                this.mStrokeGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeEndColorStyleable(), 0)};
            } else {
                this.mStrokeGradientColors = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeEndColorStyleable(), 0)};
            }
        }
        this.mUseLevel = typedArray.getBoolean(iShapeDrawableStyleable.getUseLevelStyleable(), false);
        this.mAngle = (int) typedArray.getFloat(iShapeDrawableStyleable.getAngleStyleable(), 0.0f);
        this.mGradientType = typedArray.getInt(iShapeDrawableStyleable.getGradientTypeStyleable(), 0);
        this.mCenterX = typedArray.getFloat(iShapeDrawableStyleable.getCenterXStyleable(), 0.5f);
        this.mCenterY = typedArray.getFloat(iShapeDrawableStyleable.getCenterYStyleable(), 0.5f);
        this.mGradientRadius = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getGradientRadiusStyleable(), dimensionPixelSize);
        this.mStrokeColor = typedArray.getColor(iShapeDrawableStyleable.getStrokeColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokePressedColorStyleable())) {
            this.mStrokePressedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokePressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getStrokeCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getStrokeCheckedColorStyleable())) {
            this.mStrokeCheckedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeDisabledColorStyleable())) {
            this.mStrokeDisabledColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeFocusedColorStyleable())) {
            this.mStrokeFocusedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeSelectedColorStyleable())) {
            this.mStrokeSelectedColor = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeSelectedColorStyleable(), 0));
        }
        this.mStrokeWidth = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeWidthStyleable(), 0);
        this.mDashWidth = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getDashWidthStyleable(), 0);
        this.mDashGap = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getDashGapStyleable(), 0);
        this.mShadowSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShadowSizeStyleable(), 0);
        this.mShadowColor = typedArray.getColor(iShapeDrawableStyleable.getShadowColorStyleable(), C.ENCODING_PCM_MU_LAW);
        this.mShadowOffsetX = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetXStyleable(), 0);
        this.mShadowOffsetY = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetYStyleable(), 0);
        this.mInnerRadius = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getInnerRadiusStyleable(), -1);
        this.mInnerRadiusRatio = typedArray.getFloat(iShapeDrawableStyleable.getInnerRadiusRatioStyleable(), 3.0f);
        this.mThickness = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getThicknessStyleable(), -1);
        this.mThicknessRatio = typedArray.getFloat(iShapeDrawableStyleable.getThicknessRatioStyleable(), 9.0f);
        this.mLineGravity = typedArray.getInt(iShapeDrawableStyleable.getLineGravityStyleable(), 17);
    }

    public Drawable buildBackgroundDrawable() {
        boolean z3 = true;
        boolean z7 = (this.mSolidPressedColor == null && this.mSolidCheckedColor == null && this.mSolidDisabledColor == null && this.mSolidFocusedColor == null && this.mSolidSelectedColor == null) ? false : true;
        if (this.mStrokePressedColor == null && this.mStrokeCheckedColor == null && this.mStrokeDisabledColor == null && this.mStrokeFocusedColor == null && this.mStrokeSelectedColor == null) {
            z3 = false;
        }
        if (!isSolidGradientColors() && !isStrokeGradientColors() && this.mSolidColor == 0 && !z7 && this.mStrokeColor == 0 && !z3) {
            return null;
        }
        Drawable background = this.mView.getBackground();
        ShapeDrawable shapeDrawableConvertShapeDrawable = background instanceof ExtendStateListDrawable ? convertShapeDrawable(((ExtendStateListDrawable) background).getDefaultDrawable()) : convertShapeDrawable(background);
        refreshShapeDrawable(shapeDrawableConvertShapeDrawable, null, null);
        if (!z7 && !z3) {
            return shapeDrawableConvertShapeDrawable;
        }
        ExtendStateListDrawable extendStateListDrawable = new ExtendStateListDrawable();
        if (this.mSolidPressedColor != null || this.mStrokePressedColor != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable2 = convertShapeDrawable(extendStateListDrawable.getPressedDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable2, this.mSolidPressedColor, this.mStrokePressedColor);
            extendStateListDrawable.setPressedDrawable(shapeDrawableConvertShapeDrawable2);
        }
        if (this.mSolidCheckedColor != null || this.mStrokeCheckedColor != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable3 = convertShapeDrawable(extendStateListDrawable.getCheckDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable3, this.mSolidCheckedColor, this.mStrokeCheckedColor);
            extendStateListDrawable.setCheckDrawable(shapeDrawableConvertShapeDrawable3);
        }
        if (this.mSolidDisabledColor != null || this.mStrokeDisabledColor != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable4 = convertShapeDrawable(extendStateListDrawable.getDisabledDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable4, this.mSolidDisabledColor, this.mStrokeDisabledColor);
            extendStateListDrawable.setDisabledDrawable(shapeDrawableConvertShapeDrawable4);
        }
        if (this.mSolidFocusedColor != null || this.mStrokeFocusedColor != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable5 = convertShapeDrawable(extendStateListDrawable.getFocusedDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable5, this.mSolidFocusedColor, this.mStrokeFocusedColor);
            extendStateListDrawable.setFocusedDrawable(shapeDrawableConvertShapeDrawable5);
        }
        if (this.mSolidSelectedColor != null || this.mStrokeSelectedColor != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable6 = convertShapeDrawable(extendStateListDrawable.getSelectDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable6, this.mSolidSelectedColor, this.mStrokeSelectedColor);
            extendStateListDrawable.setSelectDrawable(shapeDrawableConvertShapeDrawable6);
        }
        extendStateListDrawable.setDefaultDrawable(shapeDrawableConvertShapeDrawable);
        return extendStateListDrawable;
    }

    public void clearSolidGradientColors() {
        this.mSolidGradientColors = null;
    }

    public void clearStrokeGradientColors() {
        this.mStrokeGradientColors = null;
    }

    @NonNull
    public ShapeDrawable convertShapeDrawable(Drawable drawable) {
        return drawable instanceof ShapeDrawable ? (ShapeDrawable) drawable : new ShapeDrawable();
    }

    public int getAngle() {
        return this.mAngle;
    }

    public float getBottomLeftRadius() {
        return this.mBottomLeftRadius;
    }

    public float getBottomRightRadius() {
        return this.mBottomRightRadius;
    }

    public float getCenterX() {
        return this.mCenterX;
    }

    public float getCenterY() {
        return this.mCenterY;
    }

    public int getDashGap() {
        return this.mDashGap;
    }

    public int getDashWidth() {
        return this.mDashWidth;
    }

    public int getGradientRadius() {
        return this.mGradientRadius;
    }

    public int getGradientType() {
        return this.mGradientType;
    }

    public int getInnerRadius() {
        return this.mInnerRadius;
    }

    public float getInnerRadiusRatio() {
        return this.mInnerRadiusRatio;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public int getShadowOffsetX() {
        return this.mShadowOffsetX;
    }

    public int getShadowOffsetY() {
        return this.mShadowOffsetY;
    }

    public int getShadowSize() {
        return this.mShadowSize;
    }

    public int getShape() {
        return this.mShape;
    }

    public int getShapeHeight() {
        return this.mShapeHeight;
    }

    public int getShapeWidth() {
        return this.mShapeWidth;
    }

    @Nullable
    public Integer getSolidCheckedColor() {
        return this.mSolidCheckedColor;
    }

    public int getSolidColor() {
        return this.mSolidColor;
    }

    @Nullable
    public Integer getSolidDisabledColor() {
        return this.mSolidDisabledColor;
    }

    @Nullable
    public Integer getSolidFocusedColor() {
        return this.mSolidFocusedColor;
    }

    @Nullable
    public int[] getSolidGradientColors() {
        return this.mSolidGradientColors;
    }

    @Nullable
    public Integer getSolidPressedColor() {
        return this.mSolidPressedColor;
    }

    @Nullable
    public Integer getSolidSelectedColor() {
        return this.mSolidSelectedColor;
    }

    @Nullable
    public Integer getStrokeCheckedColor() {
        return this.mStrokeCheckedColor;
    }

    public int getStrokeColor() {
        return this.mStrokeColor;
    }

    @Nullable
    public Integer getStrokeDisabledColor() {
        return this.mStrokeDisabledColor;
    }

    @Nullable
    public Integer getStrokeFocusedColor() {
        return this.mStrokeFocusedColor;
    }

    @Nullable
    public int[] getStrokeGradientColors() {
        return this.mStrokeGradientColors;
    }

    @Nullable
    public Integer getStrokePressedColor() {
        return this.mStrokePressedColor;
    }

    @Nullable
    public Integer getStrokeSelectedColor() {
        return this.mStrokeSelectedColor;
    }

    public int getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public int getThickness() {
        return this.mThickness;
    }

    public float getThicknessRatio() {
        return this.mThicknessRatio;
    }

    public float getTopLeftRadius() {
        return this.mTopLeftRadius;
    }

    public float getTopRightRadius() {
        return this.mTopRightRadius;
    }

    public void intoBackground() {
        Drawable drawableBuildBackgroundDrawable = buildBackgroundDrawable();
        if (isDashLineEnable() || isShadowEnable()) {
            this.mView.setLayerType(1, null);
        }
        this.mView.setBackground(drawableBuildBackgroundDrawable);
    }

    public boolean isDashLineEnable() {
        return this.mDashGap > 0;
    }

    public boolean isShadowEnable() {
        return this.mShadowSize > 0;
    }

    public boolean isSolidGradientColors() {
        int[] iArr = this.mSolidGradientColors;
        return iArr != null && iArr.length > 0;
    }

    public boolean isStrokeGradientColors() {
        int[] iArr = this.mStrokeGradientColors;
        return iArr != null && iArr.length > 0;
    }

    public boolean isUseLevel() {
        return this.mUseLevel;
    }

    public void refreshShapeDrawable(ShapeDrawable shapeDrawable, @Nullable Integer num, @Nullable Integer num2) {
        shapeDrawable.setShape(this.mShape).setSize(this.mShapeWidth, this.mShapeHeight).setRadius(this.mTopLeftRadius, this.mTopRightRadius, this.mBottomLeftRadius, this.mBottomRightRadius).setUseLevel(this.mUseLevel).setStrokeWidth(this.mStrokeWidth).setStrokeDash(this.mDashWidth, this.mDashGap);
        shapeDrawable.setGradientAngle(this.mAngle).setGradientType(this.mGradientType).setGradientRadius(this.mGradientRadius).setGradientCenter(this.mCenterX, this.mCenterY);
        shapeDrawable.setShadowSize(this.mShadowSize).setShadowColor(this.mShadowColor).setShadowOffsetX(this.mShadowOffsetX).setShadowOffsetY(this.mShadowOffsetY);
        shapeDrawable.setInnerRadiusRatio(this.mInnerRadiusRatio).setInnerRadius(this.mInnerRadius).setThicknessRatio(this.mThicknessRatio).setThickness(this.mThickness);
        shapeDrawable.setLineGravity(this.mLineGravity);
        if (num != null) {
            shapeDrawable.setSolidColor(num.intValue());
        } else if (isSolidGradientColors()) {
            shapeDrawable.setSolidColor(this.mSolidGradientColors);
        } else {
            shapeDrawable.setSolidColor(this.mSolidColor);
        }
        if (num2 != null) {
            shapeDrawable.setStrokeColor(num2.intValue());
        } else if (isStrokeGradientColors()) {
            shapeDrawable.setStrokeColor(this.mStrokeGradientColors);
        } else {
            shapeDrawable.setStrokeColor(this.mStrokeColor);
        }
    }

    public ShapeDrawableBuilder setAngle(int i7) {
        this.mAngle = i7;
        return this;
    }

    public ShapeDrawableBuilder setBottomLeftRadius(float f5) {
        this.mBottomLeftRadius = f5;
        return this;
    }

    public ShapeDrawableBuilder setBottomRightRadius(float f5) {
        this.mBottomRightRadius = f5;
        return this;
    }

    public ShapeDrawableBuilder setCenterX(float f5) {
        this.mCenterX = f5;
        return this;
    }

    public ShapeDrawableBuilder setCenterY(float f5) {
        this.mCenterY = f5;
        return this;
    }

    public ShapeDrawableBuilder setDashGap(int i7) {
        this.mDashGap = i7;
        return this;
    }

    public ShapeDrawableBuilder setDashWidth(int i7) {
        this.mDashWidth = i7;
        return this;
    }

    public ShapeDrawableBuilder setGradientRadius(int i7) {
        this.mGradientRadius = i7;
        return this;
    }

    public ShapeDrawableBuilder setGradientType(int i7) {
        this.mGradientType = i7;
        return this;
    }

    public ShapeDrawableBuilder setInnerRadius(int i7) {
        this.mInnerRadius = i7;
        return this;
    }

    public ShapeDrawableBuilder setInnerRadiusRatio(float f5) {
        this.mInnerRadiusRatio = f5;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f5) {
        return setRadius(f5, f5, f5, f5);
    }

    public ShapeDrawableBuilder setShadowColor(int i7) {
        this.mShadowColor = i7;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetX(int i7) {
        this.mShadowOffsetX = i7;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetY(int i7) {
        this.mShadowOffsetY = i7;
        return this;
    }

    public ShapeDrawableBuilder setShadowSize(int i7) {
        this.mShadowSize = i7;
        return this;
    }

    public ShapeDrawableBuilder setShape(int i7) {
        this.mShape = i7;
        return this;
    }

    public ShapeDrawableBuilder setShapeHeight(int i7) {
        this.mShapeHeight = i7;
        return this;
    }

    public ShapeDrawableBuilder setShapeWidth(int i7) {
        this.mShapeWidth = i7;
        return this;
    }

    public ShapeDrawableBuilder setSolidCheckedColor(Integer num) {
        this.mSolidCheckedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidColor(int i7) {
        this.mSolidColor = i7;
        clearSolidGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setSolidDisabledColor(Integer num) {
        this.mSolidDisabledColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidFocusedColor(Integer num) {
        this.mSolidFocusedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i7, int i9) {
        return setSolidGradientColors(new int[]{i7, i9});
    }

    public ShapeDrawableBuilder setSolidPressedColor(Integer num) {
        this.mSolidPressedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidSelectedColor(Integer num) {
        this.mSolidSelectedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeCheckedColor(Integer num) {
        this.mStrokeCheckedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeColor(int i7) {
        this.mStrokeColor = i7;
        clearStrokeGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setStrokeDisabledColor(Integer num) {
        this.mStrokeDisabledColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeFocusedColor(Integer num) {
        this.mStrokeFocusedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i7, int i9) {
        return setStrokeGradientColors(new int[]{i7, i9});
    }

    public ShapeDrawableBuilder setStrokePressedColor(Integer num) {
        this.mStrokePressedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeSelectedColor(Integer num) {
        this.mStrokeSelectedColor = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeWidth(int i7) {
        this.mStrokeWidth = i7;
        return this;
    }

    public ShapeDrawableBuilder setThickness(int i7) {
        this.mThickness = i7;
        return this;
    }

    public ShapeDrawableBuilder setThicknessRatio(float f5) {
        this.mThicknessRatio = f5;
        return this;
    }

    public ShapeDrawableBuilder setTopLeftRadius(float f5) {
        this.mTopLeftRadius = f5;
        return this;
    }

    public ShapeDrawableBuilder setTopRightRadius(float f5) {
        this.mTopRightRadius = f5;
        return this;
    }

    public ShapeDrawableBuilder setUseLevel(boolean z3) {
        this.mUseLevel = z3;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f5, float f10, float f11, float f12) {
        this.mTopLeftRadius = f5;
        this.mTopRightRadius = f10;
        this.mBottomLeftRadius = f11;
        this.mBottomRightRadius = f12;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i7, int i9, int i10) {
        return setSolidGradientColors(new int[]{i7, i9, i10});
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i7, int i9, int i10) {
        return setStrokeGradientColors(new int[]{i7, i9, i10});
    }

    public ShapeDrawableBuilder setSolidGradientColors(int[] iArr) {
        this.mSolidGradientColors = iArr;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int[] iArr) {
        this.mStrokeGradientColors = iArr;
        return this;
    }
}
