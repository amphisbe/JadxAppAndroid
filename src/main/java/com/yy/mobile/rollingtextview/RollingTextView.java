package com.yy.mobile.rollingtextview;

import Cb.j;
import K9.AbstractC0528l;
import K9.w;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kwai.network.a.B;
import com.kwai.network.a.H;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.yy.mobile.rollingtextview.strategy.CharOrderStrategy;
import com.yy.mobile.rollingtextview.strategy.Strategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\u001c\u0010\"J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010(J\u001d\u0010%\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020#¢\u0006\u0004\b%\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00101J\u0015\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\u001a¢\u0006\u0004\b4\u0010\u001dJ\u001b\u00104\u001a\u00020\r2\f\u00103\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b4\u00107J\u001b\u00104\u001a\u00020\r2\f\u00103\u001a\b\u0012\u0004\u0012\u00020608¢\u0006\u0004\b4\u00109J\u000f\u0010:\u001a\u00020 H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010-J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010-J\u0017\u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010\u000fJ\u000f\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010O\u001a\n N*\u0004\u0018\u00010M0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u0016\u0010U\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\"\u0010a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010B\u001a\u0004\bb\u0010-\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR*\u0010m\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010B\u001a\u0004\bn\u0010-\"\u0004\bo\u0010dR(\u0010v\u001a\u0004\u0018\u00010p2\b\u0010q\u001a\u0004\u0018\u00010p8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0011\u0010z\u001a\u00020w8F¢\u0006\u0006\u001a\u0004\bx\u0010yR$\u0010}\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010-\"\u0004\b|\u0010dR(\u0010\u0083\u0001\u001a\u00020~2\u0006\u0010q\u001a\u00020~8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, d2 = {"Lcom/yy/mobile/rollingtextview/RollingTextView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "canvas", "LJ9/A;", "onDraw", "(Landroid/graphics/Canvas;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "width", "height", "oldw", "oldh", "onSizeChanged", "(IIII)V", "", MimeTypes.BASE_TYPE_TEXT, "setText", "(Ljava/lang/CharSequence;)V", "getText", "()Ljava/lang/CharSequence;", "", "animate", "(Ljava/lang/CharSequence;Z)V", "", "textSize", "setTextSize", "(F)V", "getTextSize", "()F", "unit", "size", "(IF)V", "getBaseline", "()I", "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addAnimatorListener", "(Landroid/animation/Animator$AnimatorListener;)V", "removeAnimatorListener", "orderList", "addCharOrder", "", "", "(Ljava/lang/Iterable;)V", "", "([Ljava/lang/Character;)V", "checkForReLayout", "()Z", "computeDesiredWidth", "computeDesiredHeight", "realignAndClipCanvasForGravity", "onTextPaintMeasurementChanged", "()V", "lastMeasuredDesiredWidth", "I", "lastMeasuredDesiredHeight", "Landroid/graphics/Paint;", "textPaint", "Landroid/graphics/Paint;", "Lcom/yy/mobile/rollingtextview/CharOrderManager;", "charOrderManager", "Lcom/yy/mobile/rollingtextview/CharOrderManager;", "Lcom/yy/mobile/rollingtextview/TextManager;", "textManager", "Lcom/yy/mobile/rollingtextview/TextManager;", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "animator", "Landroid/animation/ValueAnimator;", "Landroid/graphics/Rect;", "viewBounds", "Landroid/graphics/Rect;", "textStyle", "targetText", "Ljava/lang/CharSequence;", "", "animationDuration", "J", "getAnimationDuration", "()J", "setAnimationDuration", "(J)V", "viewWidthLargerThanTextWidth", "Z", "viewHeightLargerThanTextHeight", "gravity", "getGravity", "setGravity", "(I)V", "Landroid/view/animation/Interpolator;", "animationInterpolator", "Landroid/view/animation/Interpolator;", "getAnimationInterpolator", "()Landroid/view/animation/Interpolator;", "setAnimationInterpolator", "(Landroid/view/animation/Interpolator;)V", TtmlNode.ATTR_TTS_COLOR, "textColor", "getTextColor", "setTextColor", "Landroid/graphics/Typeface;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "getTypeface", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "typeface", "", "getCurrentText", "()[C", "currentText", "getLetterSpacingExtra", "setLetterSpacingExtra", "letterSpacingExtra", "Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "getCharStrategy", "()Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;", "setCharStrategy", "(Lcom/yy/mobile/rollingtextview/strategy/CharOrderStrategy;)V", "charStrategy", "ShortSky.rollingtextview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class RollingTextView extends View {
    private long animationDuration;
    private Interpolator animationInterpolator;
    private ValueAnimator animator;
    private final CharOrderManager charOrderManager;
    private int gravity;
    private int lastMeasuredDesiredHeight;
    private int lastMeasuredDesiredWidth;
    private CharSequence targetText;
    private int textColor;
    private final TextManager textManager;
    private final Paint textPaint;
    private int textStyle;
    private final Rect viewBounds;
    private boolean viewHeightLargerThanTextHeight;
    private boolean viewWidthLargerThanTextWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void _init_$applyTypedArray(RollingTextView rollingTextView, Ref.IntRef intRef, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, Ref.ObjectRef<String> objectRef, Ref.FloatRef floatRef4, TypedArray typedArray) {
        rollingTextView.gravity = typedArray.getInt(R.styleable.RollingTextView_android_gravity, rollingTextView.gravity);
        intRef.element = typedArray.getColor(R.styleable.RollingTextView_android_shadowColor, intRef.element);
        floatRef.element = typedArray.getFloat(R.styleable.RollingTextView_android_shadowDx, floatRef.element);
        floatRef2.element = typedArray.getFloat(R.styleable.RollingTextView_android_shadowDy, floatRef2.element);
        floatRef3.element = typedArray.getFloat(R.styleable.RollingTextView_android_shadowRadius, floatRef3.element);
        String string = typedArray.getString(R.styleable.RollingTextView_android_text);
        T t10 = string;
        if (string == null) {
            t10 = "";
        }
        objectRef.element = t10;
        rollingTextView.setTextColor(typedArray.getColor(R.styleable.RollingTextView_android_textColor, rollingTextView.textColor));
        floatRef4.element = typedArray.getDimension(R.styleable.RollingTextView_android_textSize, floatRef4.element);
        rollingTextView.textStyle = typedArray.getInt(R.styleable.RollingTextView_android_textStyle, rollingTextView.textStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(RollingTextView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.textManager.updateAnimation(it.getAnimatedFraction());
        this$0.checkForReLayout();
        this$0.invalidate();
    }

    private final boolean checkForReLayout() {
        boolean z3 = this.lastMeasuredDesiredWidth != computeDesiredWidth();
        boolean z7 = this.lastMeasuredDesiredHeight != computeDesiredHeight();
        if (!z3 && !z7) {
            return false;
        }
        requestLayout();
        return true;
    }

    private final int computeDesiredHeight() {
        return getPaddingBottom() + getPaddingTop() + ((int) this.textManager.getTextHeight());
    }

    private final int computeDesiredWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) this.textManager.getCurrentTextWidth());
    }

    private final void onTextPaintMeasurementChanged() {
        this.textManager.updateFontMetrics();
        checkForReLayout();
        invalidate();
    }

    private final void realignAndClipCanvasForGravity(Canvas canvas) {
        float currentTextWidth = this.textManager.getCurrentTextWidth();
        float textHeight = this.textManager.getTextHeight();
        int iWidth = this.viewBounds.width();
        int iHeight = this.viewBounds.height();
        Rect rect = this.viewBounds;
        int i7 = rect.left;
        float f5 = i7;
        int i9 = rect.top;
        float f10 = i9;
        if (this.viewWidthLargerThanTextWidth) {
            int i10 = this.gravity;
            if ((i10 & 1) == 1) {
                f5 = i7 + ((iWidth - currentTextWidth) / 2.0f);
            }
            if ((i10 & 8388613) == 8388613) {
                f5 = (iWidth - currentTextWidth) + i7;
            }
        }
        if (this.viewHeightLargerThanTextHeight) {
            int i11 = this.gravity;
            if ((i11 & 16) == 16) {
                f10 = ((iHeight - textHeight) / 2.0f) + i9;
            }
            if ((i11 & 80) == 80) {
                f10 = (iHeight - textHeight) + i9;
            }
        }
        canvas.translate(f5, f10);
        canvas.clipRect(0.0f, 0.0f, currentTextWidth, textHeight);
    }

    public final void addAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.animator.addListener(listener);
    }

    public final void addCharOrder(CharSequence orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        CharOrderManager charOrderManager = this.charOrderManager;
        Intrinsics.checkNotNullParameter(orderList, "<this>");
        charOrderManager.addCharOrder(((orderList instanceof String) && ((String) orderList).length() == 0) ? w.f4882a : new j(orderList, 4));
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final Interpolator getAnimationInterpolator() {
        return this.animationInterpolator;
    }

    @Override // android.view.View
    public int getBaseline() {
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f5 = 2;
        float textHeight = this.textManager.getTextHeight() / f5;
        float f10 = fontMetrics.descent;
        return (int) ((((f10 - fontMetrics.ascent) / f5) - f10) + textHeight);
    }

    public final CharOrderStrategy getCharStrategy() {
        return this.charOrderManager.getCharStrategy();
    }

    public final char[] getCurrentText() {
        return this.textManager.getCurrentText();
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getLetterSpacingExtra() {
        return this.textManager.getLetterSpacingExtra();
    }

    /* JADX INFO: renamed from: getText, reason: from getter */
    public final CharSequence getTargetText() {
        return this.targetText;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textPaint.getTextSize();
    }

    public final Typeface getTypeface() {
        return this.textPaint.getTypeface();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        realignAndClipCanvasForGravity(canvas);
        canvas.translate(0.0f, this.textManager.getTextBaseline());
        this.textManager.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.lastMeasuredDesiredWidth = computeDesiredWidth();
        this.lastMeasuredDesiredHeight = computeDesiredHeight();
        setMeasuredDimension(View.resolveSize(this.lastMeasuredDesiredWidth, widthMeasureSpec), View.resolveSize(this.lastMeasuredDesiredHeight, heightMeasureSpec));
    }

    @Override // android.view.View
    public void onSizeChanged(int width, int height, int oldw, int oldh) {
        super.onSizeChanged(width, height, oldw, oldh);
        this.viewBounds.set(getPaddingLeft(), getPaddingTop(), width - getPaddingRight(), height - getPaddingBottom());
        this.viewWidthLargerThanTextWidth = this.viewBounds.width() > computeDesiredWidth();
        this.viewHeightLargerThanTextHeight = this.viewBounds.height() > computeDesiredHeight();
    }

    public final void removeAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.animator.removeListener(listener);
    }

    public final void setAnimationDuration(long j) {
        this.animationDuration = j;
    }

    public final void setAnimationInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.animationInterpolator = interpolator;
    }

    public final void setCharStrategy(CharOrderStrategy value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.charOrderManager.setCharStrategy(value);
    }

    public final void setGravity(int i7) {
        this.gravity = i7;
    }

    public final void setLetterSpacingExtra(int i7) {
        this.textManager.setLetterSpacingExtra(i7);
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setText(text, !TextUtils.isEmpty(this.targetText));
    }

    public final void setTextColor(int i7) {
        if (this.textColor != i7) {
            this.textColor = i7;
            this.textPaint.setColor(i7);
            invalidate();
        }
    }

    public final void setTextSize(float textSize) {
        setTextSize(2, textSize);
    }

    public final void setTypeface(Typeface typeface) {
        Paint paint = this.textPaint;
        int i7 = this.textStyle;
        if (i7 == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i7 == 2) {
            typeface = Typeface.create(typeface, 2);
        } else if (i7 == 3) {
            typeface = Typeface.create(typeface, 3);
        }
        paint.setTypeface(typeface);
        onTextPaintMeasurementChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setText(CharSequence text, boolean animate) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.targetText = text;
        if (animate) {
            this.textManager.setText(text);
            ValueAnimator valueAnimator = this.animator;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setDuration(this.animationDuration);
            valueAnimator.setInterpolator(this.animationInterpolator);
            post(new B(valueAnimator, 25));
            return;
        }
        CharOrderStrategy charStrategy = getCharStrategy();
        setCharStrategy(Strategy.NoAnimation());
        this.textManager.setText(text);
        setCharStrategy(charStrategy);
        this.textManager.onAnimationEnd();
        checkForReLayout();
        invalidate();
    }

    public final void setTextSize(int unit, float size) {
        Resources system;
        Context context = getContext();
        if (context == null || (system = context.getResources()) == null) {
            system = Resources.getSystem();
            Intrinsics.checkNotNullExpressionValue(system, "getSystem(...)");
        }
        this.textPaint.setTextSize(TypedValue.applyDimension(unit, size, system.getDisplayMetrics()));
        onTextPaintMeasurementChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RollingTextView(Context context, AttributeSet attributeSet, int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i7, (i10 & 8) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet, int i7, int i9) {
        TypedArray typedArray;
        Ref.FloatRef floatRef;
        Ref.ObjectRef objectRef;
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.textPaint = paint;
        CharOrderManager charOrderManager = new CharOrderManager();
        this.charOrderManager = charOrderManager;
        this.textManager = new TextManager(paint, charOrderManager);
        int i10 = 1;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.viewBounds = new Rect();
        this.targetText = "";
        this.animationDuration = 750L;
        this.gravity = 8388613;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Ref.FloatRef floatRef3 = new Ref.FloatRef();
        Ref.FloatRef floatRef4 = new Ref.FloatRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Ref.FloatRef floatRef5 = new Ref.FloatRef();
        floatRef5.element = TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics());
        int[] iArr = R.styleable.RollingTextView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, i9);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RollingTextView_android_textAppearance, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, iArr);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            typedArray = typedArrayObtainStyledAttributes;
            floatRef = floatRef5;
            objectRef = objectRef2;
            _init_$applyTypedArray(this, intRef, floatRef2, floatRef3, floatRef4, objectRef2, floatRef5, typedArrayObtainStyledAttributes2);
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            typedArray = typedArrayObtainStyledAttributes;
            floatRef = floatRef5;
            objectRef = objectRef2;
        }
        _init_$applyTypedArray(this, intRef, floatRef2, floatRef3, floatRef4, objectRef, floatRef, typedArray);
        TypedArray typedArray2 = typedArray;
        this.animationDuration = typedArray2.getInt(R.styleable.RollingTextView_duration, (int) this.animationDuration);
        paint.setAntiAlias(true);
        int i11 = intRef.element;
        if (i11 != 0) {
            paint.setShadowLayer(floatRef4.element, floatRef2.element, floatRef3.element, i11);
        }
        if (this.textStyle != 0) {
            setTypeface(paint.getTypeface());
        }
        setTextSize(0, floatRef.element);
        setText((CharSequence) objectRef.element, false);
        typedArray2.recycle();
        this.animator.addUpdateListener(new H(this, i10));
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.yy.mobile.rollingtextview.RollingTextView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RollingTextView.this.textManager.onAnimationEnd();
            }
        });
        this.animationInterpolator = new LinearInterpolator();
        this.textColor = -16777216;
    }

    public final void addCharOrder(Iterable<Character> orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.charOrderManager.addCharOrder(orderList);
    }

    public final void addCharOrder(Character[] orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.charOrderManager.addCharOrder(AbstractC0528l.m0(orderList));
    }
}
