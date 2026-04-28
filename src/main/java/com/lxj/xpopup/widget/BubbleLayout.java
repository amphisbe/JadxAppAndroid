package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import w8.a;

/* JADX INFO: loaded from: classes3.dex */
public class BubbleLayout extends FrameLayout {
    public int arrowOffset;
    boolean isLookPositionCenter;
    private int mArrowDownLeftRadius;
    private int mArrowDownRightRadius;
    private int mArrowTopLeftRadius;
    private int mArrowTopRightRadius;
    private int mBottom;
    private int mBubbleBgRes;
    private int mBubbleBorderColor;
    private Paint mBubbleBorderPaint;
    private int mBubbleBorderSize;
    private int mBubbleColor;
    private Bitmap mBubbleImageBg;
    private Paint mBubbleImageBgBeforePaint;
    private RectF mBubbleImageBgDstRectF;
    private Paint mBubbleImageBgPaint;
    private Rect mBubbleImageBgSrcRect;
    private int mBubblePadding;
    private int mBubbleRadius;
    private int mHeight;
    private int mLDR;
    private int mLTR;
    private int mLeft;
    private Look mLook;
    public int mLookLength;
    public int mLookPosition;
    public int mLookWidth;
    private Paint mPaint;
    private Path mPath;
    private int mRDR;
    private int mRTR;
    private int mRight;
    private int mShadowColor;
    private int mShadowRadius;
    private int mShadowX;
    private int mShadowY;
    private int mTop;
    private int mWidth;

    /* JADX INFO: renamed from: com.lxj.xpopup.widget.BubbleLayout$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look;

        static {
            int[] iArr = new int[Look.values().length];
            $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look = iArr;
            try {
                iArr[Look.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum Look {
        LEFT(1),
        TOP(2),
        RIGHT(3),
        BOTTOM(4);

        int value;

        Look(int i7) {
            this.value = i7;
        }

        public static Look getType(int i7) {
            return i7 != 1 ? i7 != 2 ? i7 != 3 ? BOTTOM : RIGHT : TOP : LEFT;
        }
    }

    public BubbleLayout(Context context) {
        this(context, null);
    }

    private void initAttr() {
        this.mLook = Look.BOTTOM;
        this.mLookPosition = 0;
        this.mLookWidth = a.a(getContext(), 10.0f);
        this.mLookLength = a.a(getContext(), 9.0f);
        this.mShadowX = 0;
        this.mShadowY = 0;
        this.mBubbleRadius = a.a(getContext(), 8.0f);
        this.mLTR = -1;
        this.mRTR = -1;
        this.mRDR = -1;
        this.mLDR = -1;
        this.mArrowTopLeftRadius = a.a(getContext(), 1.0f);
        this.mArrowTopRightRadius = a.a(getContext(), 1.0f);
        this.mArrowDownLeftRadius = a.a(getContext(), 1.0f);
        this.mArrowDownRightRadius = a.a(getContext(), 1.0f);
        this.mBubblePadding = a.a(getContext(), 0.0f);
        this.mShadowColor = -12303292;
        this.mBubbleColor = Color.parseColor("#3b3c3d");
        this.mBubbleBorderColor = 0;
        this.mBubbleBorderSize = 0;
    }

    private void initData() {
        int i7;
        int i9;
        initPadding();
        if (this.isLookPositionCenter) {
            Look look = this.mLook;
            if (look == Look.LEFT || look == Look.RIGHT) {
                i7 = this.mHeight / 2;
                i9 = this.mLookLength;
            } else {
                i7 = this.mWidth / 2;
                i9 = this.mLookWidth;
            }
            this.mLookPosition = i7 - (i9 / 2);
        }
        this.mLookPosition += this.arrowOffset;
        this.mPaint.setShadowLayer(this.mShadowRadius, this.mShadowX, this.mShadowY, this.mShadowColor);
        this.mBubbleBorderPaint.setColor(this.mBubbleBorderColor);
        this.mBubbleBorderPaint.setStrokeWidth(this.mBubbleBorderSize);
        this.mBubbleBorderPaint.setStyle(Paint.Style.STROKE);
        int i10 = this.mShadowRadius;
        int i11 = this.mShadowX;
        int i12 = (i11 < 0 ? -i11 : 0) + i10;
        Look look2 = this.mLook;
        this.mLeft = i12 + (look2 == Look.LEFT ? this.mLookLength : 0);
        int i13 = this.mShadowY;
        this.mTop = (i13 < 0 ? -i13 : 0) + i10 + (look2 == Look.TOP ? this.mLookLength : 0);
        this.mRight = ((this.mWidth - i10) + (i11 > 0 ? -i11 : 0)) - (look2 == Look.RIGHT ? this.mLookLength : 0);
        this.mBottom = ((this.mHeight - i10) + (i13 > 0 ? -i13 : 0)) - (look2 == Look.BOTTOM ? this.mLookLength : 0);
        this.mPaint.setColor(this.mBubbleColor);
        this.mPath.reset();
        int i14 = this.mLookPosition;
        int i15 = this.mLookLength + i14;
        int i16 = this.mBottom;
        if (i15 > i16) {
            i14 = i16 - this.mLookWidth;
        }
        int iMax = Math.max(i14, this.mShadowRadius);
        int i17 = this.mLookPosition;
        int i18 = this.mLookLength + i17;
        int i19 = this.mRight;
        if (i18 > i19) {
            i17 = i19 - this.mLookWidth;
        }
        int iMax2 = Math.max(i17, this.mShadowRadius);
        int i20 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
        if (i20 == 1) {
            if (iMax2 >= getLDR() + this.mArrowDownRightRadius) {
                this.mPath.moveTo(iMax2 - r1, this.mBottom);
                Path path = this.mPath;
                int i21 = this.mArrowDownRightRadius;
                int i22 = this.mLookWidth;
                int i23 = this.mLookLength;
                path.rCubicTo(i21, 0.0f, ((i22 / 2.0f) - this.mArrowTopRightRadius) + i21, i23, (i22 / 2.0f) + i21, i23);
            } else {
                this.mPath.moveTo((this.mLookWidth / 2.0f) + iMax2, this.mBottom + this.mLookLength);
            }
            int i24 = this.mLookWidth + iMax2;
            int rdr = this.mRight - getRDR();
            int i25 = this.mArrowDownLeftRadius;
            if (i24 < rdr - i25) {
                Path path2 = this.mPath;
                float f5 = this.mArrowTopLeftRadius;
                int i26 = this.mLookWidth;
                int i27 = this.mLookLength;
                path2.rCubicTo(f5, 0.0f, i26 / 2.0f, -i27, (i26 / 2.0f) + i25, -i27);
                this.mPath.lineTo(this.mRight - getRDR(), this.mBottom);
            }
            Path path3 = this.mPath;
            int i28 = this.mRight;
            path3.quadTo(i28, this.mBottom, i28, r4 - getRDR());
            this.mPath.lineTo(this.mRight, getRTR() + this.mTop);
            this.mPath.quadTo(this.mRight, this.mTop, r1 - getRTR(), this.mTop);
            this.mPath.lineTo(getLTR() + this.mLeft, this.mTop);
            Path path4 = this.mPath;
            int i29 = this.mLeft;
            path4.quadTo(i29, this.mTop, i29, getLTR() + r4);
            this.mPath.lineTo(this.mLeft, this.mBottom - getLDR());
            if (iMax2 >= getLDR() + this.mArrowDownRightRadius) {
                this.mPath.quadTo(this.mLeft, this.mBottom, getLDR() + r1, this.mBottom);
            } else {
                this.mPath.quadTo(this.mLeft, this.mBottom, (this.mLookWidth / 2.0f) + iMax2, r3 + this.mLookLength);
            }
        } else if (i20 == 2) {
            if (iMax2 >= getLTR() + this.mArrowDownLeftRadius) {
                this.mPath.moveTo(iMax2 - r1, this.mTop);
                Path path5 = this.mPath;
                int i30 = this.mArrowDownLeftRadius;
                int i31 = this.mLookWidth;
                int i32 = this.mLookLength;
                path5.rCubicTo(i30, 0.0f, ((i31 / 2.0f) - this.mArrowTopLeftRadius) + i30, -i32, (i31 / 2.0f) + i30, -i32);
            } else {
                this.mPath.moveTo((this.mLookWidth / 2.0f) + iMax2, this.mTop - this.mLookLength);
            }
            int i33 = this.mLookWidth + iMax2;
            int rtr = this.mRight - getRTR();
            int i34 = this.mArrowDownRightRadius;
            if (i33 < rtr - i34) {
                Path path6 = this.mPath;
                float f10 = this.mArrowTopRightRadius;
                int i35 = this.mLookWidth;
                int i36 = this.mLookLength;
                path6.rCubicTo(f10, 0.0f, i35 / 2.0f, i36, (i35 / 2.0f) + i34, i36);
                this.mPath.lineTo(this.mRight - getRTR(), this.mTop);
            }
            Path path7 = this.mPath;
            int i37 = this.mRight;
            path7.quadTo(i37, this.mTop, i37, getRTR() + r4);
            this.mPath.lineTo(this.mRight, this.mBottom - getRDR());
            this.mPath.quadTo(this.mRight, this.mBottom, r1 - getRDR(), this.mBottom);
            this.mPath.lineTo(getLDR() + this.mLeft, this.mBottom);
            Path path8 = this.mPath;
            int i38 = this.mLeft;
            path8.quadTo(i38, this.mBottom, i38, r4 - getLDR());
            this.mPath.lineTo(this.mLeft, getLTR() + this.mTop);
            if (iMax2 >= getLTR() + this.mArrowDownLeftRadius) {
                this.mPath.quadTo(this.mLeft, this.mTop, getLTR() + r1, this.mTop);
            } else {
                this.mPath.quadTo(this.mLeft, this.mTop, (this.mLookWidth / 2.0f) + iMax2, r3 - this.mLookLength);
            }
        } else if (i20 == 3) {
            if (iMax >= getLTR() + this.mArrowDownRightRadius) {
                this.mPath.moveTo(this.mLeft, iMax - r2);
                Path path9 = this.mPath;
                int i39 = this.mArrowDownRightRadius;
                int i40 = this.mLookLength;
                int i41 = this.mLookWidth;
                path9.rCubicTo(0.0f, i39, -i40, ((i41 / 2.0f) - this.mArrowTopRightRadius) + i39, -i40, (i41 / 2.0f) + i39);
            } else {
                this.mPath.moveTo(this.mLeft - this.mLookLength, (this.mLookWidth / 2.0f) + iMax);
            }
            int i42 = this.mLookWidth + iMax;
            int ldr = this.mBottom - getLDR();
            int i43 = this.mArrowDownLeftRadius;
            if (i42 < ldr - i43) {
                Path path10 = this.mPath;
                float f11 = this.mArrowTopLeftRadius;
                int i44 = this.mLookLength;
                int i45 = this.mLookWidth;
                path10.rCubicTo(0.0f, f11, i44, i45 / 2.0f, i44, (i45 / 2.0f) + i43);
                this.mPath.lineTo(this.mLeft, this.mBottom - getLDR());
            }
            this.mPath.quadTo(this.mLeft, this.mBottom, getLDR() + r2, this.mBottom);
            this.mPath.lineTo(this.mRight - getRDR(), this.mBottom);
            Path path11 = this.mPath;
            int i46 = this.mRight;
            path11.quadTo(i46, this.mBottom, i46, r4 - getRDR());
            this.mPath.lineTo(this.mRight, getRTR() + this.mTop);
            this.mPath.quadTo(this.mRight, this.mTop, r2 - getRTR(), this.mTop);
            this.mPath.lineTo(getLTR() + this.mLeft, this.mTop);
            if (iMax >= getLTR() + this.mArrowDownRightRadius) {
                Path path12 = this.mPath;
                int i47 = this.mLeft;
                path12.quadTo(i47, this.mTop, i47, getLTR() + r3);
            } else {
                this.mPath.quadTo(this.mLeft, this.mTop, r2 - this.mLookLength, (this.mLookWidth / 2.0f) + iMax);
            }
        } else if (i20 == 4) {
            if (iMax >= getRTR() + this.mArrowDownLeftRadius) {
                this.mPath.moveTo(this.mRight, iMax - r2);
                Path path13 = this.mPath;
                int i48 = this.mArrowDownLeftRadius;
                int i49 = this.mLookLength;
                int i50 = this.mLookWidth;
                path13.rCubicTo(0.0f, i48, i49, ((i50 / 2.0f) - this.mArrowTopLeftRadius) + i48, i49, (i50 / 2.0f) + i48);
            } else {
                this.mPath.moveTo(this.mRight + this.mLookLength, (this.mLookWidth / 2.0f) + iMax);
            }
            int i51 = this.mLookWidth + iMax;
            int rdr2 = this.mBottom - getRDR();
            int i52 = this.mArrowDownRightRadius;
            if (i51 < rdr2 - i52) {
                Path path14 = this.mPath;
                float f12 = this.mArrowTopRightRadius;
                int i53 = this.mLookLength;
                int i54 = this.mLookWidth;
                path14.rCubicTo(0.0f, f12, -i53, i54 / 2.0f, -i53, (i54 / 2.0f) + i52);
                this.mPath.lineTo(this.mRight, this.mBottom - getRDR());
            }
            this.mPath.quadTo(this.mRight, this.mBottom, r2 - getRDR(), this.mBottom);
            this.mPath.lineTo(getLDR() + this.mLeft, this.mBottom);
            Path path15 = this.mPath;
            int i55 = this.mLeft;
            path15.quadTo(i55, this.mBottom, i55, r4 - getLDR());
            this.mPath.lineTo(this.mLeft, getLTR() + this.mTop);
            this.mPath.quadTo(this.mLeft, this.mTop, getLTR() + r2, this.mTop);
            this.mPath.lineTo(this.mRight - getRTR(), this.mTop);
            if (iMax >= getRTR() + this.mArrowDownLeftRadius) {
                Path path16 = this.mPath;
                int i56 = this.mRight;
                path16.quadTo(i56, this.mTop, i56, getRTR() + r3);
            } else {
                this.mPath.quadTo(this.mRight, this.mTop, r2 + this.mLookLength, (this.mLookWidth / 2.0f) + iMax);
            }
        }
        this.mPath.close();
    }

    public int getArrowDownLeftRadius() {
        return this.mArrowDownLeftRadius;
    }

    public int getArrowDownRightRadius() {
        return this.mArrowDownRightRadius;
    }

    public int getArrowTopLeftRadius() {
        return this.mArrowTopLeftRadius;
    }

    public int getArrowTopRightRadius() {
        return this.mArrowTopRightRadius;
    }

    public int getBubbleColor() {
        return this.mBubbleColor;
    }

    public int getBubbleRadius() {
        return this.mBubbleRadius;
    }

    public int getLDR() {
        int i7 = this.mLDR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getLTR() {
        int i7 = this.mLTR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public Look getLook() {
        return this.mLook;
    }

    public int getLookLength() {
        return this.mLookLength;
    }

    public int getLookPosition() {
        return this.mLookPosition;
    }

    public int getLookWidth() {
        return this.mLookWidth;
    }

    public Paint getPaint() {
        return this.mPaint;
    }

    public Path getPath() {
        return this.mPath;
    }

    public int getRDR() {
        int i7 = this.mRDR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getRTR() {
        int i7 = this.mRTR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public int getShadowRadius() {
        return this.mShadowRadius;
    }

    public int getShadowX() {
        return this.mShadowX;
    }

    public int getShadowY() {
        return this.mShadowY;
    }

    public void initPadding() {
        int i7 = this.mBubblePadding + this.mShadowRadius;
        int i9 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
        if (i9 == 1) {
            setPadding(i7, i7, this.mShadowX + i7, this.mLookLength + i7 + this.mShadowY);
            return;
        }
        if (i9 == 2) {
            setPadding(i7, this.mLookLength + i7, this.mShadowX + i7, this.mShadowY + i7);
        } else if (i9 == 3) {
            setPadding(this.mLookLength + i7, i7, this.mShadowX + i7, this.mShadowY + i7);
        } else {
            if (i9 != 4) {
                return;
            }
            setPadding(i7, i7, this.mLookLength + i7 + this.mShadowX, this.mShadowY + i7);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        initData();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
        if (this.mBubbleImageBg != null) {
            this.mPath.computeBounds(this.mBubbleImageBgDstRectF, true);
            int iSaveLayer = canvas.saveLayer(this.mBubbleImageBgDstRectF, null, 31);
            canvas.drawPath(this.mPath, this.mBubbleImageBgBeforePaint);
            float fWidth = this.mBubbleImageBgDstRectF.width() / this.mBubbleImageBgDstRectF.height();
            if (fWidth > (this.mBubbleImageBg.getWidth() * 1.0f) / this.mBubbleImageBg.getHeight()) {
                int height = (int) ((this.mBubbleImageBg.getHeight() - (this.mBubbleImageBg.getWidth() / fWidth)) / 2.0f);
                this.mBubbleImageBgSrcRect.set(0, height, this.mBubbleImageBg.getWidth(), ((int) (this.mBubbleImageBg.getWidth() / fWidth)) + height);
            } else {
                int width = (int) ((this.mBubbleImageBg.getWidth() - (this.mBubbleImageBg.getHeight() * fWidth)) / 2.0f);
                this.mBubbleImageBgSrcRect.set(width, 0, ((int) (this.mBubbleImageBg.getHeight() * fWidth)) + width, this.mBubbleImageBg.getHeight());
            }
            canvas.drawBitmap(this.mBubbleImageBg, this.mBubbleImageBgSrcRect, this.mBubbleImageBgDstRectF, this.mBubbleImageBgPaint);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.mBubbleBorderSize != 0) {
            canvas.drawPath(this.mPath, this.mBubbleBorderPaint);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.mLookPosition = bundle.getInt("mLookPosition");
        this.mLookWidth = bundle.getInt("mLookWidth");
        this.mLookLength = bundle.getInt("mLookLength");
        this.mShadowColor = bundle.getInt("mShadowColor");
        this.mShadowRadius = bundle.getInt("mShadowRadius");
        this.mShadowX = bundle.getInt("mShadowX");
        this.mShadowY = bundle.getInt("mShadowY");
        this.mBubbleRadius = bundle.getInt("mBubbleRadius");
        this.mLTR = bundle.getInt("mLTR");
        this.mRTR = bundle.getInt("mRTR");
        this.mRDR = bundle.getInt("mRDR");
        this.mLDR = bundle.getInt("mLDR");
        this.mBubblePadding = bundle.getInt("mBubblePadding");
        this.mArrowTopLeftRadius = bundle.getInt("mArrowTopLeftRadius");
        this.mArrowTopRightRadius = bundle.getInt("mArrowTopRightRadius");
        this.mArrowDownLeftRadius = bundle.getInt("mArrowDownLeftRadius");
        this.mArrowDownRightRadius = bundle.getInt("mArrowDownRightRadius");
        this.mWidth = bundle.getInt("mWidth");
        this.mHeight = bundle.getInt("mHeight");
        this.mLeft = bundle.getInt("mLeft");
        this.mTop = bundle.getInt("mTop");
        this.mRight = bundle.getInt("mRight");
        this.mBottom = bundle.getInt("mBottom");
        int i7 = bundle.getInt("mBubbleBgRes");
        this.mBubbleBgRes = i7;
        if (i7 != -1) {
            this.mBubbleImageBg = BitmapFactory.decodeResource(getResources(), this.mBubbleBgRes);
        }
        this.mBubbleBorderSize = bundle.getInt("mBubbleBorderSize");
        this.mBubbleBorderColor = bundle.getInt("mBubbleBorderColor");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.mLookPosition);
        bundle.putInt("mLookWidth", this.mLookWidth);
        bundle.putInt("mLookLength", this.mLookLength);
        bundle.putInt("mShadowColor", this.mShadowColor);
        bundle.putInt("mShadowRadius", this.mShadowRadius);
        bundle.putInt("mShadowX", this.mShadowX);
        bundle.putInt("mShadowY", this.mShadowY);
        bundle.putInt("mBubbleRadius", this.mBubbleRadius);
        bundle.putInt("mLTR", this.mLTR);
        bundle.putInt("mRTR", this.mRTR);
        bundle.putInt("mRDR", this.mRDR);
        bundle.putInt("mLDR", this.mLDR);
        bundle.putInt("mBubblePadding", this.mBubblePadding);
        bundle.putInt("mArrowTopLeftRadius", this.mArrowTopLeftRadius);
        bundle.putInt("mArrowTopRightRadius", this.mArrowTopRightRadius);
        bundle.putInt("mArrowDownLeftRadius", this.mArrowDownLeftRadius);
        bundle.putInt("mArrowDownRightRadius", this.mArrowDownRightRadius);
        bundle.putInt("mWidth", this.mWidth);
        bundle.putInt("mHeight", this.mHeight);
        bundle.putInt("mLeft", this.mLeft);
        bundle.putInt("mTop", this.mTop);
        bundle.putInt("mRight", this.mRight);
        bundle.putInt("mBottom", this.mBottom);
        bundle.putInt("mBubbleBgRes", this.mBubbleBgRes);
        bundle.putInt("mBubbleBorderColor", this.mBubbleBorderColor);
        bundle.putInt("mBubbleBorderSize", this.mBubbleBorderSize);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.mWidth = i7;
        this.mHeight = i9;
        initData();
    }

    @Override // android.view.View
    public void postInvalidate() {
        initData();
        super.postInvalidate();
    }

    public void setArrowDownLeftRadius(int i7) {
        this.mArrowDownLeftRadius = i7;
    }

    public void setArrowDownRightRadius(int i7) {
        this.mArrowDownRightRadius = i7;
    }

    public void setArrowRadius(int i7) {
        setArrowDownLeftRadius(i7);
        setArrowDownRightRadius(i7);
        setArrowTopLeftRadius(i7);
        setArrowTopRightRadius(i7);
    }

    public void setArrowTopLeftRadius(int i7) {
        this.mArrowTopLeftRadius = i7;
    }

    public void setArrowTopRightRadius(int i7) {
        this.mArrowTopRightRadius = i7;
    }

    public void setBubbleBorderColor(int i7) {
        this.mBubbleBorderColor = i7;
    }

    public void setBubbleBorderSize(int i7) {
        this.mBubbleBorderSize = i7;
    }

    public void setBubbleColor(int i7) {
        this.mBubbleColor = i7;
    }

    public void setBubbleImageBg(Bitmap bitmap) {
        this.mBubbleImageBg = bitmap;
    }

    public void setBubbleImageBgRes(int i7) {
        this.mBubbleImageBg = BitmapFactory.decodeResource(getResources(), i7);
    }

    public void setBubblePadding(int i7) {
        this.mBubblePadding = i7;
    }

    public void setBubbleRadius(int i7) {
        this.mBubbleRadius = i7;
    }

    public void setLDR(int i7) {
        this.mLDR = i7;
    }

    public void setLTR(int i7) {
        this.mLTR = i7;
    }

    public void setLook(Look look) {
        this.mLook = look;
        initPadding();
    }

    public void setLookLength(int i7) {
        this.mLookLength = i7;
        initPadding();
    }

    public void setLookPosition(int i7) {
        this.mLookPosition = i7;
    }

    public void setLookPositionCenter(boolean z3) {
        this.isLookPositionCenter = z3;
    }

    public void setLookWidth(int i7) {
        this.mLookWidth = i7;
    }

    public void setRDR(int i7) {
        this.mRDR = i7;
    }

    public void setRTR(int i7) {
        this.mRTR = i7;
    }

    public void setShadowColor(int i7) {
        this.mShadowColor = i7;
    }

    public void setShadowRadius(int i7) {
        this.mShadowRadius = i7;
    }

    public void setShadowX(int i7) {
        this.mShadowX = i7;
    }

    public void setShadowY(int i7) {
        this.mShadowY = i7;
    }

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mLDR = -1;
        this.mBubbleBgRes = -1;
        this.mBubbleImageBg = null;
        this.mBubbleImageBgDstRectF = new RectF();
        this.mBubbleImageBgSrcRect = new Rect();
        this.mBubbleImageBgPaint = new Paint(5);
        this.mBubbleImageBgBeforePaint = new Paint(5);
        this.mBubbleBorderColor = -16777216;
        this.mBubbleBorderSize = 0;
        this.mBubbleBorderPaint = new Paint(5);
        this.arrowOffset = 0;
        setLayerType(1, null);
        setWillNotDraw(false);
        initAttr();
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPath = new Path();
        this.mBubbleImageBgPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }
}
