package com.hjq.shape.drawable;

import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class ShapeDrawable extends Drawable {
    private int mAlpha;
    private ColorFilter mColorFilter;
    private boolean mDither;
    private final Paint mFillPaint;
    private Paint mLayerPaint;
    private int mLayoutDirection;
    private boolean mMutated;
    private Rect mPadding;
    private final Path mPath;
    private boolean mPathIsDirty;
    private final RectF mRect;
    private boolean mRectIsDirty;
    private Path mRingPath;
    private Paint mShadowPaint;
    private final Path mShadowPath;
    private final RectF mShadowRect;
    private ShapeState mShapeState;
    private final Paint mStrokePaint;

    /* JADX INFO: renamed from: com.hjq.shape.drawable.ShapeDrawable$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation;

        static {
            int[] iArr = new int[ShapeGradientOrientation.values().length];
            $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation = iArr;
            try {
                iArr[ShapeGradientOrientation.TOP_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.TR_BL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.RIGHT_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.BR_TL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.BOTTOM_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.BL_TR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[ShapeGradientOrientation.LEFT_RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ShapeDrawable() {
        this(new ShapeState());
    }

    private Path buildRing(ShapeState shapeState) {
        Path path = this.mRingPath;
        if (path != null && (!shapeState.mUseLevelForShape || !this.mPathIsDirty)) {
            return path;
        }
        this.mPathIsDirty = false;
        float level = shapeState.mUseLevelForShape ? (getLevel() * 360.0f) / 10000.0f : 360.0f;
        RectF rectF = new RectF(this.mRect);
        float fWidth = rectF.width() / 2.0f;
        float fHeight = rectF.height() / 2.0f;
        int i7 = shapeState.mThickness;
        float fWidth2 = i7 != -1 ? i7 : rectF.width() / shapeState.mThicknessRatio;
        int i9 = shapeState.mInnerRadius;
        float fWidth3 = i9 != -1 ? i9 : rectF.width() / shapeState.mInnerRadiusRatio;
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fWidth - fWidth3, fHeight - fWidth3);
        RectF rectF3 = new RectF(rectF2);
        float f5 = -fWidth2;
        rectF3.inset(f5, f5);
        Path path2 = this.mRingPath;
        if (path2 == null) {
            this.mRingPath = new Path();
        } else {
            path2.reset();
        }
        Path path3 = this.mRingPath;
        if (level >= 360.0f || level <= -360.0f) {
            path3.addOval(rectF3, Path.Direction.CW);
            path3.addOval(rectF2, Path.Direction.CCW);
        } else {
            path3.setFillType(Path.FillType.EVEN_ODD);
            float f10 = fWidth + fWidth3;
            path3.moveTo(f10, fHeight);
            path3.lineTo(f10 + fWidth2, fHeight);
            path3.arcTo(rectF3, 0.0f, level, false);
            path3.arcTo(rectF2, level, -level, false);
            path3.close();
        }
        return path3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x008c. Please report as an issue. */
    private boolean ensureValidRect() {
        float[] fArr;
        float level;
        float f5;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        if (this.mRectIsDirty) {
            this.mRectIsDirty = false;
            Rect bounds = getBounds();
            float strokeWidth = this.mStrokePaint.getStrokeWidth() * 0.5f;
            ShapeState shapeState = this.mShapeState;
            int i7 = shapeState.mShadowSize;
            float f16 = bounds.left + strokeWidth + i7;
            float f17 = bounds.top + strokeWidth + i7;
            float f18 = (bounds.right - strokeWidth) - i7;
            float f19 = (bounds.bottom - strokeWidth) - i7;
            this.mRect.set(f16, f17, f18, f19);
            ShapeState shapeState2 = this.mShapeState;
            int i9 = shapeState2.mShadowOffsetX;
            if (i9 > 0) {
                f16 += i9;
            } else {
                f18 += i9;
            }
            int i10 = shapeState2.mShadowOffsetY;
            if (i10 > 0) {
                f17 += i10;
            } else {
                f19 += i10;
            }
            this.mShadowRect.set(f16, f17, f18, f19);
            float[] fArr2 = null;
            if (shapeState.mSolidColors == null) {
                this.mFillPaint.setShader(null);
            }
            if (shapeState.mStrokeColors == null) {
                this.mStrokePaint.setShader(null);
            }
            int[] iArr = shapeState.mSolidColors;
            if (iArr != null || shapeState.mStrokeColors != null) {
                RectF rectF = this.mRect;
                int i11 = shapeState.mGradientType;
                if (i11 == 0) {
                    level = shapeState.mUseLevel ? getLevel() / 10000.0f : 1.0f;
                    switch (AnonymousClass1.$SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[shapeState.mGradientOrientation.ordinal()]) {
                        case 1:
                            f5 = rectF.left;
                            f10 = rectF.top;
                            f11 = rectF.bottom;
                            f15 = level * f11;
                            f12 = f5;
                            break;
                        case 2:
                            f5 = rectF.right;
                            f10 = rectF.top;
                            f12 = rectF.left * level;
                            f13 = rectF.bottom;
                            f15 = level * f13;
                            break;
                        case 3:
                            f5 = rectF.right;
                            f10 = rectF.top;
                            f14 = rectF.left;
                            f12 = f14 * level;
                            f15 = f10;
                            break;
                        case 4:
                            f5 = rectF.right;
                            f10 = rectF.bottom;
                            f12 = rectF.left * level;
                            f13 = rectF.top;
                            f15 = level * f13;
                            break;
                        case 5:
                            f5 = rectF.left;
                            f10 = rectF.bottom;
                            f11 = rectF.top;
                            f15 = level * f11;
                            f12 = f5;
                            break;
                        case 6:
                            f5 = rectF.left;
                            f10 = rectF.bottom;
                            f12 = rectF.right * level;
                            f13 = rectF.top;
                            f15 = level * f13;
                            break;
                        case 7:
                            f5 = rectF.left;
                            f10 = rectF.top;
                            f14 = rectF.right;
                            f12 = f14 * level;
                            f15 = f10;
                            break;
                        default:
                            f5 = rectF.left;
                            f10 = rectF.top;
                            f12 = rectF.right * level;
                            f13 = rectF.bottom;
                            f15 = level * f13;
                            break;
                    }
                    if (shapeState.mSolidColors != null) {
                        this.mFillPaint.setShader(new LinearGradient(f5, f10, f12, f15, shapeState.mSolidColors, shapeState.mPositions, Shader.TileMode.CLAMP));
                    }
                    if (shapeState.mStrokeColors != null) {
                        this.mStrokePaint.setShader(new LinearGradient(f5, f10, f12, f15, shapeState.mStrokeColors, shapeState.mPositions, Shader.TileMode.CLAMP));
                    }
                } else if (i11 == 1) {
                    float f20 = rectF.left;
                    float f21 = f20 + ((rectF.right - f20) * shapeState.mCenterX);
                    float f22 = rectF.top;
                    float f23 = f22 + ((rectF.bottom - f22) * shapeState.mCenterY);
                    level = shapeState.mUseLevel ? getLevel() / 10000.0f : 1.0f;
                    if (shapeState.mSolidColors != null) {
                        this.mFillPaint.setShader(new RadialGradient(f21, f23, level * shapeState.mGradientRadius, shapeState.mSolidColors, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    if (shapeState.mStrokeColors != null) {
                        this.mStrokePaint.setShader(new RadialGradient(f21, f23, level * shapeState.mGradientRadius, shapeState.mStrokeColors, (float[]) null, Shader.TileMode.CLAMP));
                    }
                } else if (i11 == 2) {
                    float f24 = rectF.left;
                    float f25 = ((rectF.right - f24) * shapeState.mCenterX) + f24;
                    float f26 = rectF.top;
                    float f27 = ((rectF.bottom - f26) * shapeState.mCenterY) + f26;
                    if (iArr != null) {
                        if (shapeState.mUseLevel) {
                            int[] iArr2 = shapeState.mTempSolidColors;
                            int length = iArr.length;
                            if (iArr2 == null || iArr2.length != length + 1) {
                                iArr2 = new int[length + 1];
                                shapeState.mTempSolidColors = iArr2;
                            }
                            System.arraycopy(iArr, 0, iArr2, 0, length);
                            int i12 = length - 1;
                            iArr2[length] = shapeState.mSolidColors[i12];
                            float[] fArr3 = shapeState.mTempSolidPositions;
                            float f28 = 1.0f / i12;
                            if (fArr3 == null || fArr3.length != length + 1) {
                                fArr3 = new float[length + 1];
                                shapeState.mTempSolidPositions = fArr3;
                            }
                            float level2 = getLevel() / 10000.0f;
                            for (int i13 = 0; i13 < length; i13++) {
                                fArr3[i13] = i13 * f28 * level2;
                            }
                            fArr3[length] = 1.0f;
                            int[] iArr3 = iArr2;
                            fArr = fArr3;
                            iArr = iArr3;
                        } else {
                            fArr = null;
                        }
                        this.mFillPaint.setShader(new SweepGradient(f25, f27, iArr, fArr));
                    }
                    int[] iArr4 = shapeState.mStrokeColors;
                    if (iArr4 != null) {
                        if (shapeState.mUseLevel) {
                            int[] iArr5 = shapeState.mTempStrokeColors;
                            int length2 = iArr4.length;
                            if (iArr5 == null || iArr5.length != length2 + 1) {
                                iArr5 = new int[length2 + 1];
                                shapeState.mTempStrokeColors = iArr5;
                            }
                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
                            int i14 = length2 - 1;
                            iArr5[length2] = shapeState.mStrokeColors[i14];
                            float[] fArr4 = shapeState.mTempStrokePositions;
                            float f29 = 1.0f / i14;
                            if (fArr4 == null || fArr4.length != length2 + 1) {
                                fArr4 = new float[length2 + 1];
                                shapeState.mTempStrokePositions = fArr4;
                            }
                            float level3 = getLevel() / 10000.0f;
                            for (int i15 = 0; i15 < length2; i15++) {
                                fArr4[i15] = i15 * f29 * level3;
                            }
                            fArr4[length2] = 1.0f;
                            int[] iArr6 = iArr5;
                            fArr2 = fArr4;
                            iArr4 = iArr6;
                        }
                        this.mStrokePaint.setShader(new SweepGradient(f25, f27, iArr4, fArr2));
                    }
                }
                if (!shapeState.mHasSolidColor) {
                    this.mFillPaint.setColor(-16777216);
                }
                if (!shapeState.mHasStrokeColor) {
                    this.mStrokePaint.setColor(-16777216);
                }
            }
        }
        return !this.mRect.isEmpty();
    }

    private void initializeWithState(ShapeState shapeState) {
        if (shapeState.mHasSolidColor) {
            this.mFillPaint.setColor(shapeState.mSolidColor);
        } else if (shapeState.mSolidColors == null) {
            this.mFillPaint.setColor(0);
        } else {
            this.mFillPaint.setColor(-16777216);
        }
        this.mPadding = shapeState.mPadding;
        if (shapeState.mStrokeWidth >= 0) {
            if (shapeState.mHasStrokeColor) {
                setStrokeColor(shapeState.mStrokeColor);
            } else {
                setStrokeColor(shapeState.mStrokeColors);
            }
            setStrokeWidth(shapeState.mStrokeWidth);
            setStrokeDash(shapeState.mStrokeDashWidth, shapeState.mStrokeDashGap);
        }
    }

    private int modulateAlpha(int i7) {
        int i9 = this.mAlpha;
        return ((i9 + (i9 >> 7)) * i7) >> 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01dd  */
    @Override // android.graphics.drawable.Drawable
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(@androidx.annotation.NonNull android.graphics.Canvas r21) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hjq.shape.drawable.ShapeDrawable.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.mShapeState.mChangingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        this.mShapeState.mChangingConfigurations = getChangingConfigurations();
        return this.mShapeState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mShapeState.mHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mShapeState.mWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mShapeState.mOpaque ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.mPadding;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public ShapeState getShapeState() {
        return this.mShapeState;
    }

    public void intoBackground(View view) {
        ShapeState shapeState = this.mShapeState;
        if (shapeState.mStrokeDashGap > 0.0f || shapeState.mShadowSize > 0) {
            view.setLayerType(1, null);
        }
        view.setBackground(this);
        int layoutDirection = view.getLayoutDirection();
        this.mLayoutDirection = layoutDirection;
        setLayoutDirection(layoutDirection);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.mMutated && super.mutate() == this) {
            ShapeState shapeState = new ShapeState(this.mShapeState);
            this.mShapeState = shapeState;
            initializeWithState(shapeState);
            this.mMutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mRingPath = null;
        this.mPathIsDirty = true;
        this.mRectIsDirty = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i7) {
        return this.mShapeState.mShapeType == 2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i7) {
        super.onLevelChange(i7);
        this.mRectIsDirty = true;
        this.mPathIsDirty = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        if (i7 != this.mAlpha) {
            this.mAlpha = i7;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.mColorFilter) {
            this.mColorFilter = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z3) {
        if (z3 != this.mDither) {
            this.mDither = z3;
            invalidateSelf();
        }
    }

    public ShapeDrawable setGradientAngle(int i7) {
        int i9 = i7 % 360;
        if (i9 % 45 == 0) {
            if (i9 == 0) {
                setGradientOrientation(ShapeGradientOrientation.LEFT_RIGHT);
            } else if (i9 == 45) {
                setGradientOrientation(ShapeGradientOrientation.BL_TR);
            } else if (i9 == 90) {
                setGradientOrientation(ShapeGradientOrientation.BOTTOM_TOP);
            } else if (i9 == 135) {
                setGradientOrientation(ShapeGradientOrientation.BR_TL);
            } else if (i9 == 180) {
                setGradientOrientation(ShapeGradientOrientation.RIGHT_LEFT);
            } else if (i9 == 225) {
                setGradientOrientation(ShapeGradientOrientation.TR_BL);
            } else if (i9 == 270) {
                setGradientOrientation(ShapeGradientOrientation.TOP_BOTTOM);
            } else if (i9 == 315) {
                setGradientOrientation(ShapeGradientOrientation.TL_BR);
            }
        }
        return this;
    }

    public ShapeDrawable setGradientCenter(float f5, float f10) {
        this.mShapeState.setGradientCenter(f5, f10);
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setGradientOrientation(ShapeGradientOrientation shapeGradientOrientation) {
        this.mShapeState.mGradientOrientation = shapeGradientOrientation;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setGradientRadius(float f5) {
        this.mShapeState.setGradientRadius(f5);
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setGradientType(int i7) {
        this.mShapeState.setGradientType(i7);
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setInnerRadius(int i7) {
        this.mShapeState.mInnerRadius = i7;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setInnerRadiusRatio(float f5) {
        this.mShapeState.mInnerRadiusRatio = f5;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setLineGravity(int i7) {
        this.mShapeState.mLineGravity = i7;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setPadding(Rect rect) {
        this.mPadding = rect;
        this.mPathIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRadius(float f5) {
        this.mShapeState.setCornerRadius(f5);
        this.mPathIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowColor(int i7) {
        this.mShapeState.setShadowColor(i7);
        this.mPathIsDirty = true;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetX(int i7) {
        this.mShapeState.setShadowOffsetX(i7);
        this.mPathIsDirty = true;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetY(int i7) {
        this.mShapeState.setShadowOffsetY(i7);
        this.mPathIsDirty = true;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowSize(int i7) {
        this.mShapeState.setShadowSize(i7);
        this.mPathIsDirty = true;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShape(int i7) {
        this.mRingPath = null;
        this.mShapeState.setShape(i7);
        this.mPathIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSize(int i7, int i9) {
        this.mShapeState.setSize(i7, i9);
        this.mPathIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidColor(int i7, int i9) {
        return setSolidColor(i7, i9);
    }

    public ShapeDrawable setStrokeColor(int i7, int i9) {
        return setStrokeColor(i7, i9);
    }

    public ShapeDrawable setStrokeDash(float f5, float f10) {
        this.mShapeState.setStrokeDash(f5, f10);
        this.mStrokePaint.setPathEffect(f5 > 0.0f ? new DashPathEffect(new float[]{f5, f10}, 0.0f) : null);
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeWidth(int i7) {
        this.mShapeState.setStrokeWidth(i7);
        this.mStrokePaint.setStrokeWidth(i7);
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setThickness(int i7) {
        this.mShapeState.mThickness = i7;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setThicknessRatio(float f5) {
        this.mShapeState.mThicknessRatio = f5;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setUseLevel(boolean z3) {
        this.mShapeState.mUseLevel = z3;
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable(ShapeState shapeState) {
        this.mFillPaint = new Paint(1);
        Paint paint = new Paint(1);
        this.mStrokePaint = paint;
        this.mAlpha = 255;
        this.mPath = new Path();
        this.mRect = new RectF();
        this.mShadowRect = new RectF();
        this.mShadowPath = new Path();
        this.mPathIsDirty = true;
        this.mShapeState = shapeState;
        initializeWithState(shapeState);
        this.mRectIsDirty = true;
        this.mMutated = false;
        paint.setStyle(Paint.Style.STROKE);
    }

    public ShapeDrawable setSolidColor(int i7, int i9, int i10) {
        return setSolidColor(i7, i9, i10);
    }

    public ShapeDrawable setStrokeColor(int i7, int i9, int i10) {
        return setStrokeColor(i7, i9, i10);
    }

    public ShapeDrawable setSolidColor(int... iArr) {
        this.mShapeState.setSolidColor(iArr);
        if (iArr == null) {
            this.mFillPaint.setColor(0);
        } else if (iArr.length == 1) {
            this.mFillPaint.setColor(iArr[0]);
            this.mFillPaint.clearShadowLayer();
        }
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeColor(int... iArr) {
        this.mShapeState.setStrokeColor(iArr);
        if (iArr == null) {
            this.mStrokePaint.setColor(0);
        } else if (iArr.length == 1) {
            this.mStrokePaint.setColor(iArr[0]);
            this.mStrokePaint.clearShadowLayer();
        }
        this.mRectIsDirty = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRadius(float f5, float f10, float f11, float f12) {
        if (f5 == f10 && f5 == f11 && f5 == f12) {
            return setRadius(f5);
        }
        this.mShapeState.setCornerRadii(new float[]{f5, f5, f10, f10, f12, f12, f11, f11});
        this.mPathIsDirty = true;
        invalidateSelf();
        return this;
    }
}
