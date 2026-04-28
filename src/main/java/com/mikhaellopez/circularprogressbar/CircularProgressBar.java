package com.mikhaellopez.circularprogressbar;

import C1.p;
import W9.l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.formal.shortsky.R;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import y8.EnumC4721a;
import y8.b;
import y8.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u00023WB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R*\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R*\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R*\u0010'\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\fR.\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00102\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u0010:\u001a\u0002032\u0006\u0010\u000e\u001a\u0002038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010>\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010#\u001a\u0004\b<\u0010%\"\u0004\b=\u0010\fR.\u0010B\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010)\u001a\u0004\b@\u0010+\"\u0004\bA\u0010-R.\u0010F\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010)\u001a\u0004\bD\u0010+\"\u0004\bE\u0010-R*\u0010J\u001a\u0002032\u0006\u0010\u000e\u001a\u0002038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00105\u001a\u0004\bH\u00107\"\u0004\bI\u00109R*\u0010R\u001a\u00020K2\u0006\u0010\u000e\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010V\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0010\u001a\u0004\bT\u0010\u0012\"\u0004\bU\u0010\u0014R*\u0010^\u001a\u00020W2\u0006\u0010\u000e\u001a\u00020W8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010b\u001a\u00020K2\u0006\u0010\u000e\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010M\u001a\u0004\b`\u0010O\"\u0004\ba\u0010QR0\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR0\u0010n\u001a\u0010\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\n\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010e\u001a\u0004\bl\u0010g\"\u0004\bm\u0010iR$\u0010q\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bo\u0010\u0010\"\u0004\bp\u0010\u0014R$\u0010t\u001a\u00020W2\u0006\u0010\u000e\u001a\u00020W8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\br\u0010Y\"\u0004\bs\u0010]R$\u0010w\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bu\u0010\u0010\"\u0004\bv\u0010\u0014¨\u0006x"}, d2 = {"Lcom/mikhaellopez/circularprogressbar/CircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "LJ9/A;", "setBackgroundColor", "(I)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "f", "F", "getProgress", "()F", "setProgress", "(F)V", NotificationCompat.CATEGORY_PROGRESS, "g", "getProgressMax", "setProgressMax", "progressMax", "h", "getProgressBarWidth", "setProgressBarWidth", "progressBarWidth", t.f21488e, "getBackgroundProgressBarWidth", "setBackgroundProgressBarWidth", "backgroundProgressBarWidth", "j", "I", "getProgressBarColor", "()I", "setProgressBarColor", "progressBarColor", "k", "Ljava/lang/Integer;", "getProgressBarColorStart", "()Ljava/lang/Integer;", "setProgressBarColorStart", "(Ljava/lang/Integer;)V", "progressBarColorStart", t.f21487d, "getProgressBarColorEnd", "setProgressBarColorEnd", "progressBarColorEnd", "Ly8/a;", t.f21494m, "Ly8/a;", "getProgressBarColorDirection", "()Ly8/a;", "setProgressBarColorDirection", "(Ly8/a;)V", "progressBarColorDirection", t.f21491h, "getBackgroundProgressBarColor", "setBackgroundProgressBarColor", "backgroundProgressBarColor", "o", "getBackgroundProgressBarColorStart", "setBackgroundProgressBarColorStart", "backgroundProgressBarColorStart", "p", "getBackgroundProgressBarColorEnd", "setBackgroundProgressBarColorEnd", "backgroundProgressBarColorEnd", CampaignEx.JSON_KEY_AD_Q, "getBackgroundProgressBarColorDirection", "setBackgroundProgressBarColorDirection", "backgroundProgressBarColorDirection", "", "r", "Z", "getRoundBorder", "()Z", "setRoundBorder", "(Z)V", "roundBorder", t.f21490g, "getStartAngle", "setStartAngle", "startAngle", "Ly8/b;", IVideoEventLogger.LOG_CALLBACK_TIME, "Ly8/b;", "getProgressDirection", "()Ly8/b;", "setProgressDirection", "(Ly8/b;)V", "progressDirection", t.f21492i, "getIndeterminateMode", "setIndeterminateMode", "indeterminateMode", "Lkotlin/Function1;", t.f21486c, "LW9/l;", "getOnProgressChangeListener", "()LW9/l;", "setOnProgressChangeListener", "(LW9/l;)V", "onProgressChangeListener", SRStrategy.MEDIAINFO_KEY_WIDTH, "getOnIndeterminateModeChangeListener", "setOnIndeterminateModeChangeListener", "onIndeterminateModeChangeListener", TextureRenderKeys.KEY_IS_X, "setProgressIndeterminateMode", "progressIndeterminateMode", TextureRenderKeys.KEY_IS_Y, "setProgressDirectionIndeterminateMode", "progressDirectionIndeterminateMode", "z", "setStartAngleIndeterminateMode", "startAngleIndeterminateMode", "circularprogressbar_release"}, k = 1, mv = {1, 4, 0})
public final class CircularProgressBar extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f30551A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f30552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f30553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f30554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f30555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f30556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public float progressMax;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public float progressBarWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public float backgroundProgressBarWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int progressBarColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Integer progressBarColorStart;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public Integer progressBarColorEnd;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public EnumC4721a progressBarColorDirection;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int backgroundProgressBarColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public Integer backgroundProgressBarColorStart;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public Integer backgroundProgressBarColorEnd;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public EnumC4721a backgroundProgressBarColorDirection;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public boolean roundBorder;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public float startAngle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public b progressDirection;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public boolean indeterminateMode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public l onProgressChangeListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public l onIndeterminateModeChangeListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public float progressIndeterminateMode;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public b progressDirectionIndeterminateMode;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public float startAngleIndeterminateMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30554c = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f30555d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        this.f30556e = paint2;
        this.progressMax = 100.0f;
        this.progressBarWidth = getResources().getDimension(R.dimen.default_stroke_width);
        this.backgroundProgressBarWidth = getResources().getDimension(R.dimen.default_background_stroke_width);
        this.progressBarColor = -16777216;
        EnumC4721a enumC4721a = EnumC4721a.LEFT_TO_RIGHT;
        this.progressBarColorDirection = enumC4721a;
        this.backgroundProgressBarColor = -7829368;
        this.backgroundProgressBarColorDirection = enumC4721a;
        this.startAngle = 270.0f;
        b bVar = b.TO_RIGHT;
        this.progressDirection = bVar;
        this.progressDirectionIndeterminateMode = bVar;
        this.startAngleIndeterminateMode = 270.0f;
        this.f30551A = new p(this, 29);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.f39801a, 0, 0);
        Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…ircularProgressBar, 0, 0)");
        setProgress(typedArrayObtainStyledAttributes.getFloat(6, this.progress));
        setProgressMax(typedArrayObtainStyledAttributes.getFloat(8, this.progressMax));
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, this.progressBarWidth);
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        setProgressBarWidth(dimension / system.getDisplayMetrics().density);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, this.backgroundProgressBarWidth);
        Resources system2 = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system2, "Resources.getSystem()");
        setBackgroundProgressBarWidth(dimension2 / system2.getDisplayMetrics().density);
        setProgressBarColor(typedArrayObtainStyledAttributes.getInt(9, this.progressBarColor));
        int color = typedArrayObtainStyledAttributes.getColor(12, 0);
        if (color != 0) {
            setProgressBarColorStart(Integer.valueOf(color));
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(11, 0);
        if (color2 != 0) {
            setProgressBarColorEnd(Integer.valueOf(color2));
        }
        setProgressBarColorDirection(i(typedArrayObtainStyledAttributes.getInteger(10, this.progressBarColorDirection.f39796a)));
        setBackgroundProgressBarColor(typedArrayObtainStyledAttributes.getInt(0, this.backgroundProgressBarColor));
        int color3 = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color3 != 0) {
            setBackgroundProgressBarColorStart(Integer.valueOf(color3));
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(2, 0);
        if (color4 != 0) {
            setBackgroundProgressBarColorEnd(Integer.valueOf(color4));
        }
        setBackgroundProgressBarColorDirection(i(typedArrayObtainStyledAttributes.getInteger(1, this.backgroundProgressBarColorDirection.f39796a)));
        int integer = typedArrayObtainStyledAttributes.getInteger(7, this.progressDirection.f39800a);
        if (integer != 1) {
            if (integer != 2) {
                throw new IllegalArgumentException(AbstractC3879d.k(integer, "This value is not supported for ProgressDirection: "));
            }
            bVar = b.TO_LEFT;
        }
        setProgressDirection(bVar);
        setRoundBorder(typedArrayObtainStyledAttributes.getBoolean(14, this.roundBorder));
        setStartAngle(typedArrayObtainStyledAttributes.getFloat(15, 0.0f));
        setIndeterminateMode(typedArrayObtainStyledAttributes.getBoolean(5, this.indeterminateMode));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static boolean e(b bVar) {
        return bVar == b.TO_RIGHT;
    }

    public static void h(CircularProgressBar circularProgressBar, float f5, Long l9, int i7) {
        if ((i7 & 2) != 0) {
            l9 = null;
        }
        ValueAnimator valueAnimator = circularProgressBar.f30552a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        circularProgressBar.f30552a = ValueAnimator.ofFloat(circularProgressBar.indeterminateMode ? circularProgressBar.progressIndeterminateMode : circularProgressBar.progress, f5);
        if (l9 != null) {
            long jLongValue = l9.longValue();
            ValueAnimator valueAnimator2 = circularProgressBar.f30552a;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(jLongValue);
            }
        }
        ValueAnimator valueAnimator3 = circularProgressBar.f30552a;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new I5.b(circularProgressBar, 5));
        }
        ValueAnimator valueAnimator4 = circularProgressBar.f30552a;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public static EnumC4721a i(int i7) {
        if (i7 == 1) {
            return EnumC4721a.LEFT_TO_RIGHT;
        }
        if (i7 == 2) {
            return EnumC4721a.RIGHT_TO_LEFT;
        }
        if (i7 == 3) {
            return EnumC4721a.TOP_TO_BOTTOM;
        }
        if (i7 == 4) {
            return EnumC4721a.BOTTOM_TO_END;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i7, "This value is not supported for GradientDirection: "));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgressDirectionIndeterminateMode(b bVar) {
        this.progressDirectionIndeterminateMode = bVar;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgressIndeterminateMode(float f5) {
        this.progressIndeterminateMode = f5;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStartAngleIndeterminateMode(float f5) {
        this.startAngleIndeterminateMode = f5;
        invalidate();
    }

    public final LinearGradient d(int i7, int i9, EnumC4721a enumC4721a) {
        float width;
        float width2;
        float height;
        float height2;
        int iOrdinal = enumC4721a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                width2 = getWidth();
                height = 0.0f;
            } else if (iOrdinal == 2) {
                height2 = getHeight();
                width2 = 0.0f;
                height = 0.0f;
                width = 0.0f;
            } else if (iOrdinal != 3) {
                width2 = 0.0f;
                height = 0.0f;
            } else {
                height = getHeight();
                width2 = 0.0f;
                width = 0.0f;
                height2 = width;
            }
            width = height;
            height2 = width;
        } else {
            width = getWidth();
            width2 = 0.0f;
            height = 0.0f;
            height2 = 0.0f;
        }
        return new LinearGradient(width2, height, width, height2, i7, i9, Shader.TileMode.CLAMP);
    }

    public final void f() {
        Paint paint = this.f30555d;
        Integer num = this.backgroundProgressBarColorStart;
        int iIntValue = num != null ? num.intValue() : this.backgroundProgressBarColor;
        Integer num2 = this.backgroundProgressBarColorEnd;
        paint.setShader(d(iIntValue, num2 != null ? num2.intValue() : this.backgroundProgressBarColor, this.backgroundProgressBarColorDirection));
    }

    public final void g() {
        Paint paint = this.f30556e;
        Integer num = this.progressBarColorStart;
        int iIntValue = num != null ? num.intValue() : this.progressBarColor;
        Integer num2 = this.progressBarColorEnd;
        paint.setShader(d(iIntValue, num2 != null ? num2.intValue() : this.progressBarColor, this.progressBarColorDirection));
    }

    public final int getBackgroundProgressBarColor() {
        return this.backgroundProgressBarColor;
    }

    public final EnumC4721a getBackgroundProgressBarColorDirection() {
        return this.backgroundProgressBarColorDirection;
    }

    public final Integer getBackgroundProgressBarColorEnd() {
        return this.backgroundProgressBarColorEnd;
    }

    public final Integer getBackgroundProgressBarColorStart() {
        return this.backgroundProgressBarColorStart;
    }

    public final float getBackgroundProgressBarWidth() {
        return this.backgroundProgressBarWidth;
    }

    public final boolean getIndeterminateMode() {
        return this.indeterminateMode;
    }

    public final l getOnIndeterminateModeChangeListener() {
        return this.onIndeterminateModeChangeListener;
    }

    public final l getOnProgressChangeListener() {
        return this.onProgressChangeListener;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getProgressBarColor() {
        return this.progressBarColor;
    }

    public final EnumC4721a getProgressBarColorDirection() {
        return this.progressBarColorDirection;
    }

    public final Integer getProgressBarColorEnd() {
        return this.progressBarColorEnd;
    }

    public final Integer getProgressBarColorStart() {
        return this.progressBarColorStart;
    }

    public final float getProgressBarWidth() {
        return this.progressBarWidth;
    }

    public final b getProgressDirection() {
        return this.progressDirection;
    }

    public final float getProgressMax() {
        return this.progressMax;
    }

    public final boolean getRoundBorder() {
        return this.roundBorder;
    }

    public final float getStartAngle() {
        return this.startAngle;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f30552a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler = this.f30553b;
        if (handler != null) {
            handler.removeCallbacks(this.f30551A);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f30554c;
        canvas.drawOval(rectF, this.f30555d);
        boolean z3 = this.indeterminateMode;
        float f5 = ((z3 ? this.progressIndeterminateMode : this.progress) * 100.0f) / this.progressMax;
        boolean z7 = false;
        boolean z10 = z3 && e(this.progressDirectionIndeterminateMode);
        if (!this.indeterminateMode && e(this.progressDirection)) {
            z7 = true;
        }
        canvas.drawArc(rectF, this.indeterminateMode ? this.startAngleIndeterminateMode : this.startAngle, (((z10 || z7) ? 360 : -360) * f5) / 100, false, this.f30556e);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i7), View.getDefaultSize(getSuggestedMinimumHeight(), i9));
        setMeasuredDimension(iMin, iMin);
        float f5 = this.progressBarWidth;
        float f10 = this.backgroundProgressBarWidth;
        if (f5 <= f10) {
            f5 = f10;
        }
        float f11 = f5 / 2;
        float f12 = 0 + f11;
        float f13 = iMin - f11;
        this.f30554c.set(f12, f12, f13, f13);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        g();
        f();
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int backgroundColor) {
        setBackgroundProgressBarColor(backgroundColor);
    }

    public final void setBackgroundProgressBarColor(int i7) {
        this.backgroundProgressBarColor = i7;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorDirection(EnumC4721a value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.backgroundProgressBarColorDirection = value;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorEnd(Integer num) {
        this.backgroundProgressBarColorEnd = num;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorStart(Integer num) {
        this.backgroundProgressBarColorStart = num;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarWidth(float f5) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        float f10 = f5 * system.getDisplayMetrics().density;
        this.backgroundProgressBarWidth = f10;
        this.f30555d.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public final void setIndeterminateMode(boolean z3) {
        this.indeterminateMode = z3;
        l lVar = this.onIndeterminateModeChangeListener;
        if (lVar != null) {
        }
        setProgressIndeterminateMode(0.0f);
        setProgressDirectionIndeterminateMode(b.TO_RIGHT);
        setStartAngleIndeterminateMode(270.0f);
        Handler handler = this.f30553b;
        p pVar = this.f30551A;
        if (handler != null) {
            handler.removeCallbacks(pVar);
        }
        ValueAnimator valueAnimator = this.f30552a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler2 = new Handler();
        this.f30553b = handler2;
        if (this.indeterminateMode) {
            handler2.post(pVar);
        }
    }

    public final void setOnIndeterminateModeChangeListener(l lVar) {
        this.onIndeterminateModeChangeListener = lVar;
    }

    public final void setOnProgressChangeListener(l lVar) {
        this.onProgressChangeListener = lVar;
    }

    public final void setProgress(float f5) {
        float f10 = this.progress;
        float f11 = this.progressMax;
        if (f10 > f11) {
            f5 = f11;
        }
        this.progress = f5;
        l lVar = this.onProgressChangeListener;
        if (lVar != null) {
        }
        invalidate();
    }

    public final void setProgressBarColor(int i7) {
        this.progressBarColor = i7;
        g();
        invalidate();
    }

    public final void setProgressBarColorDirection(EnumC4721a value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.progressBarColorDirection = value;
        g();
        invalidate();
    }

    public final void setProgressBarColorEnd(Integer num) {
        this.progressBarColorEnd = num;
        g();
        invalidate();
    }

    public final void setProgressBarColorStart(Integer num) {
        this.progressBarColorStart = num;
        g();
        invalidate();
    }

    public final void setProgressBarWidth(float f5) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        float f10 = f5 * system.getDisplayMetrics().density;
        this.progressBarWidth = f10;
        this.f30556e.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public final void setProgressDirection(b value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.progressDirection = value;
        invalidate();
    }

    public final void setProgressMax(float f5) {
        if (this.progressMax < 0) {
            f5 = 100.0f;
        }
        this.progressMax = f5;
        invalidate();
    }

    public final void setProgressWithAnimation(float f5) {
        h(this, f5, null, 14);
    }

    public final void setRoundBorder(boolean z3) {
        this.roundBorder = z3;
        this.f30556e.setStrokeCap(z3 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        invalidate();
    }

    public final void setStartAngle(float f5) {
        float f10;
        float f11 = f5 + 270.0f;
        while (true) {
            f10 = 360;
            if (f11 <= f10) {
                break;
            } else {
                f11 -= f10;
            }
        }
        if (f11 < 0) {
            f11 = 0.0f;
        } else if (f11 > f10) {
            f11 = 360.0f;
        }
        this.startAngle = f11;
        invalidate();
    }
}
