package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearGradient f24843e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public int textSize = 40;
        public float shadowRadius = 3.0f;
        public float shadowDx = 1.5f;
        public float shadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.f24839a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f24840b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f24841c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f24842d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.f24842d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f24843e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f24839a, this.f24840b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f24841c);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f24843e);
        super.onDraw(canvas);
    }

    public MBGradientAndShadowTextView(Context context, GradientAndShadowParameters gradientAndShadowParameters) {
        super(context);
        this.f24839a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f24840b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f24841c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f24842d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (gradientAndShadowParameters != null) {
            this.f24839a = gradientAndShadowParameters.gradientStartColor;
            this.f24840b = gradientAndShadowParameters.gradientEndColor;
            this.f24841c = gradientAndShadowParameters.shadowColor;
            this.f24842d = gradientAndShadowParameters.textSize;
            this.mShadowRadius = gradientAndShadowParameters.shadowRadius;
            this.mShadowDx = gradientAndShadowParameters.shadowDx;
            this.mShadowDy = gradientAndShadowParameters.shadowDy;
        }
        a();
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24839a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f24840b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f24841c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f24842d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24839a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f24840b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f24841c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f24842d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f24839a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f24840b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f24841c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f24842d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
