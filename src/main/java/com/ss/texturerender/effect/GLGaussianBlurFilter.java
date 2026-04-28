package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* JADX INFO: loaded from: classes3.dex */
public class GLGaussianBlurFilter extends GLDefaultFilter {
    private static final int BASE_RESOLUTION = 172800;
    private static final float DEFAULT_SIGMA = 2.0f;
    private static final String LOG_TAG = "TR_GLGaussianBlurFilter";
    private static final float MAX_SIGMA = 26.0f;
    private int mBlurRadius;
    private int mBlurRadiusLoc;
    private float mGaussianAlpha;
    private int mGaussianAlphaLoc;
    private float[] mGaussianWeights;
    private int mGaussianWeightsLoc;
    private boolean mIsGaussianWeightsSet;
    protected int mProcessStage;
    private float mScaleRatio;
    protected float mSigma;
    private int mTexH;
    private int mTexW;
    private float mTexelHeightOffset;
    private int mTexelOffsetLoc;
    private float mTexelWidthOffset;
    private final String vertexDefaultShader;

    public GLGaussianBlurFilter(int i7) {
        super(i7, 10);
        this.vertexDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
        this.mSigma = 2.0f;
        this.mIsGaussianWeightsSet = false;
        this.mGaussianWeightsLoc = -1;
        this.mTexelOffsetLoc = -1;
        this.mBlurRadiusLoc = -1;
        this.mGaussianAlphaLoc = -1;
        this.mTexelWidthOffset = 0.0f;
        this.mTexelHeightOffset = 0.0f;
        this.mGaussianAlpha = 1.0f;
        this.mProcessStage = -1;
        this.mOrder = 6;
        TextureRenderLog.i(this.mTexType, LOG_TAG, "new GLGaussianBlurFilter,this:" + this);
    }

    private double getGaussianWeight(float f5, int i7) {
        double d9 = f5;
        return Math.exp((-Math.pow(i7, 2.0d)) / (Math.pow(d9, 2.0d) * 2.0d)) * (1.0d / Math.sqrt(Math.pow(d9, 2.0d) * 6.283185307179586d));
    }

    private void updateGaussianWeights(float f5) {
        float fMax = Math.max(Math.min(f5, MAX_SIGMA), 1.0f);
        this.mSigma = fMax;
        this.mBlurRadius = (int) Math.floor(Math.sqrt(Math.log(Math.sqrt(Math.pow(this.mSigma, 2.0d) * 6.283185307179586d) * ((double) 0.00390625f)) * Math.pow(fMax, 2.0d) * (-2.0d)));
        TextureRenderLog.i(this.mTexType, LOG_TAG, "updateGaussianWeights sigma:" + this.mSigma + ",mBlurRadius:" + this.mBlurRadius);
        this.mGaussianWeights = new float[this.mBlurRadius + 1];
        for (int i7 = 0; i7 <= this.mBlurRadius; i7++) {
            this.mGaussianWeights[i7] = (float) getGaussianWeight(this.mSigma, i7);
        }
        float f10 = this.mGaussianWeights[0];
        for (int i9 = 1; i9 <= this.mBlurRadius; i9++) {
            f10 += this.mGaussianWeights[i9] * 2.0f;
        }
        for (int i10 = 0; i10 <= this.mBlurRadius; i10++) {
            float[] fArr = this.mGaussianWeights;
            fArr[i10] = fArr[i10] / f10;
        }
        this.mIsGaussianWeightsSet = false;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i7) {
        return i7 != 11001 ? super.getStringOption(i7) : "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture == null) {
                return -1;
            }
            videoSurfaceTexture.notifyError(10, this.mEffectType, "super.init(bundle) != TR_OK");
            return -1;
        }
        this.mGaussianWeightsLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianWeights");
        this.mTexelOffsetLoc = GLES20.glGetUniformLocation(this.mProgram, "texelOffset");
        this.mBlurRadiusLoc = GLES20.glGetUniformLocation(this.mProgram, "radius");
        this.mGaussianAlphaLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianAlpha");
        float f5 = bundle.getFloat(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT, -1.0f);
        if (f5 > 1.0f) {
            updateGaussianWeights(f5);
        } else {
            updateGaussianWeights(2.0f);
        }
        this.mGaussianAlpha = bundle.getFloat(TextureRenderKeys.KEY_IS_ALPHA, 1.0f);
        TextureRenderLog.i(this.mTexType, LOG_TAG, "GLGaussianBlurFilter init,this:" + this);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        if (this.mGaussianAlpha >= 1.0f) {
            return 0;
        }
        GLES20.glDisable(3042);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        if (!this.mIsGaussianWeightsSet) {
            int i7 = this.mGaussianWeightsLoc;
            if (i7 >= 0) {
                GLES20.glUniform1fv(i7, this.mBlurRadius + 1, this.mGaussianWeights, 0);
            }
            int i9 = this.mBlurRadiusLoc;
            if (i9 >= 0) {
                GLES20.glUniform1i(i9, this.mBlurRadius);
            }
            this.mIsGaussianWeightsSet = true;
        }
        int i10 = this.mBlurRadiusLoc;
        if (i10 >= 0) {
            GLES20.glUniform1i(i10, this.mBlurRadius);
        }
        int i11 = this.mTexelOffsetLoc;
        if (i11 >= 0) {
            GLES20.glUniform2f(i11, this.mTexelWidthOffset, this.mTexelHeightOffset);
        }
        float f5 = this.mGaussianAlpha;
        if (f5 < 1.0f) {
            int i12 = this.mGaussianAlphaLoc;
            if (i12 >= 0) {
                GLES20.glUniform1f(i12, f5);
            }
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mSigma == 1.0f) {
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        }
        EffectTexture effectTextureProcessWithTwoPass = processWithTwoPass(effectTexture, frameBuffer, true, false, true);
        VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
        if (videoSurfaceTexture2 != null) {
            videoSurfaceTexture2.currentEffectProcessEnd(this.mEffectType);
        }
        return effectTextureProcessWithTwoPass;
    }

    public EffectTexture processWithTwoPass(EffectTexture effectTexture, FrameBuffer frameBuffer, boolean z3, boolean z7, boolean z10) {
        if (this.mTexH != effectTexture.getHeight() || this.mTexW != effectTexture.getWidth()) {
            this.mTexW = effectTexture.getWidth();
            this.mTexH = effectTexture.getHeight();
            float fSqrt = (float) Math.sqrt(((this.mTexW * 1.0f) * r0) / 172800.0f);
            this.mScaleRatio = fSqrt;
            this.mScaleRatio = Math.max(fSqrt, 1.0f);
            TextureRenderLog.d(this.mTexType, LOG_TAG, "tex w:" + this.mTexW + ",h:" + this.mTexH + ",ratio:" + this.mScaleRatio);
        }
        int i7 = this.mProcessStage;
        if (i7 == -1 || i7 == 0) {
            this.mTexelWidthOffset = (1.0f / effectTexture.getWidth()) * this.mScaleRatio;
            this.mTexelHeightOffset = 0.0f;
        } else {
            this.mTexelWidthOffset = 0.0f;
            this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
        }
        EffectTexture effectTextureProcess = super.process(effectTexture, frameBuffer, Boolean.valueOf(z10));
        if (!z3) {
            return effectTextureProcess;
        }
        this.mTexelWidthOffset = 0.0f;
        this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
        if (!z7) {
            return super.process(effectTextureProcess, frameBuffer, Boolean.valueOf(z10));
        }
        super.process(effectTextureProcess, null, Boolean.valueOf(z10));
        return null;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, float f5) {
        if (i7 == 20 && f5 != this.mSigma) {
            updateGaussianWeights(f5);
            TextureRenderLog.i(this.mTexType, LOG_TAG, "set strength:" + this.mSigma + ",this:" + this);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null || this.mEffectType != bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
            return;
        }
        TextureRenderLog.i(this.mTexType, LOG_TAG, "setOption:" + bundle.toString() + ",this:" + this);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) != 20) {
            return;
        }
        float f5 = bundle.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE, -1.0f);
        if (f5 == this.mSigma || f5 <= 0.0f) {
            return;
        }
        updateGaussianWeights(f5);
        TextureRenderLog.i(this.mTexType, LOG_TAG, "set strength:" + this.mSigma + ",this:" + this);
    }
}
