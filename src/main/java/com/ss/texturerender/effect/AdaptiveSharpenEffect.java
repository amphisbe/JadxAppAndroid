package com.ss.texturerender.effect;

import android.os.Bundle;
import android.os.SystemClock;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.ttm.player.MediaPlayer;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class AdaptiveSharpenEffect extends AbsEffect {
    private static final String LOG_TAG = "TR_AdaptiveSharpenEffect";
    private float mAmount;
    private float[] mCm;
    private float[] mCo;
    private int mDiffImgSmoothEnable;
    private float mEdgeWeightGamma;
    private boolean mEnableBMF;
    private boolean mInitSharpenError;
    private int mMaxHeight;
    private int mMaxWidth;
    private float mOverRatio;
    private int mPowerLevel;
    private int mProcessSuccess;
    private float[] mSTMatrix;
    private int mSceneMode;
    private SharpenBaseWrapper mWrapper;

    public AdaptiveSharpenEffect(int i7) {
        super(i7, 1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = MediaPlayer.MEDIA_PLAYER_OPTION_CERT_VERIFY_DETAIL;
        this.mPowerLevel = 0;
        this.mSceneMode = 0;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mEnableBMF = false;
        this.mCm = new float[0];
        this.mCo = new float[0];
        TextureRenderLog.i(this.mTexType, LOG_TAG, "new AdaptiveSharpenEffect");
        this.mOrder = 10;
        this.mIsSupportOes = 1;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i7) {
        switch (i7) {
            case 10001:
                return this.mMaxWidth;
            case 10002:
                return this.mMaxHeight;
            case 10003:
                return this.mPowerLevel;
            case 10004:
                return this.mInTextureTarget;
            default:
                return super.getIntOption(i7);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        int i7 = 0;
        this.mEnableBMF = bundle.getInt(TextureRenderKeys.KEY_IS_ENABLE_BMF) == 1;
        int i9 = bundle.getInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE);
        if ((this.mPowerLevel != bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL) || this.mInTextureTarget != i9) && this.mWrapper != null) {
            TextureRenderLog.i(this.mTexType, LOG_TAG, "release prev sharpen instance");
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
        }
        if (this.mWrapper == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.mEnableBMF) {
                this.mInTextureTarget = i9;
                TextureRenderLog.i(this.mTexType, LOG_TAG, "init sharpen mInTextureTarget: " + this.mInTextureTarget);
                if (this.mInTextureTarget == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_WIDTH);
                this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT);
                int i10 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ALG_TYPE);
                int i11 = bundle.getInt("pool_size");
                float f5 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_WEIGHT_THRESHOLD);
                float f10 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_GLOBAL_THRESHOLD);
                float f11 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_OVERFLOW_RATIO);
                boolean z3 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARPEN_ENABLE_ADAPTIVE) == 1;
                float f12 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_INITIAL_WEIGHT);
                float f13 = bundle.getFloat(TextureRenderKeys.KEY_IS_BMF_SHARPEN_LOW_WEIGHT_THRESHOLD);
                String string = bundle.getString(TextureRenderKeys.KEY_IS_BMF_SHARPEN_PROGRAME_CACHE_DIR, "");
                BMFAdaptiveSharpenWrapper bMFAdaptiveSharpenWrapper = new BMFAdaptiveSharpenWrapper(this.mTexType);
                this.mWrapper = bMFAdaptiveSharpenWrapper;
                int iInitAdaptiveSharpen = bMFAdaptiveSharpenWrapper.InitAdaptiveSharpen(i10, this.mMaxWidth, this.mMaxHeight, i11, string, f5, f10, f11, z3, f12, f13);
                e.o(i10, this.mTexType, "init sharpen, algType: ", LOG_TAG);
                i7 = iInitAdaptiveSharpen;
            } else {
                this.mInTextureTarget = i9;
                if (i9 == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_WIDTH);
                this.mMaxHeight = bundle.getInt(TextureRenderKeys.KEY_IS_MAX_HEIGHT);
                this.mPowerLevel = bundle.getInt(TextureRenderKeys.KEY_IS_POWER_LEVEL);
                AdaptiveSharpenWrapper adaptiveSharpenWrapper = new AdaptiveSharpenWrapper(this.mTexType);
                this.mWrapper = adaptiveSharpenWrapper;
                if (!adaptiveSharpenWrapper.InitAdaptiveSharpen(this.mInTextureTarget == 36197, this.mMaxWidth, this.mMaxHeight, this.mPowerLevel)) {
                    i7 = -1;
                }
            }
            int i12 = this.mTexType;
            StringBuilder sbQ = AbstractC3879d.q(i7, "init sharpen, ret:", ",cost:");
            sbQ.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            TextureRenderLog.i(i12, LOG_TAG, sbQ.toString());
        }
        if (i7 != 0) {
            this.mInitSharpenError = true;
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyError(3, this.mEffectType, "init sharpen fail, release");
            }
            TextureRenderLog.i(this.mTexType, LOG_TAG, "init sharpen fail, release");
        }
        return i7;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i7;
        int iAdaptiveSharpenProcess;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return effectTexture;
        }
        if (this.mWrapper == null) {
            if (this.mInitSharpenError) {
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.notifyError(4, this.mEffectType, "");
                }
                this.mInitSharpenError = false;
            }
            TextureRenderLog.d(this.mTexType, LOG_TAG, "sharpen empty");
            this.mSurfaceTexture.setOption(15, 0);
            return effectTexture;
        }
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        if (!supportProcessResolution(width, height)) {
            return effectTexture;
        }
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        if (this.mSurfaceTexture.getIntOption(16, -1) == 1) {
            if (this.mEnableBMF) {
                i7 = -1;
                if (this.mInTextureTarget == 36197) {
                    this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                    iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, this.mCm, this.mCo, this.mSTMatrix);
                } else {
                    iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height);
                }
            } else if (this.mInTextureTarget == 36197) {
                this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                i7 = -1;
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, this.mSTMatrix, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            } else {
                i7 = -1;
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
            }
            if (iAdaptiveSharpenProcess == 0) {
                int iGetAdaptiveSharpenOutput = this.mWrapper.GetAdaptiveSharpenOutput();
                if (this.mProcessSuccess != 0) {
                    int i9 = this.mTexType;
                    StringBuilder sbS = AbstractC3879d.s("process success,texid:", iGetAdaptiveSharpenOutput, ",width:", width, ",height:");
                    sbS.append(height);
                    sbS.append(",texTarget:");
                    sbS.append(this.mInTextureTarget);
                    TextureRenderLog.d(i9, LOG_TAG, sbS.toString());
                    this.mProcessSuccess = 0;
                }
                this.mSurfaceTexture.setOption(15, 1);
                effectTexture.giveBack();
                this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
                return new EffectTexture((EffectTextureManager) null, iGetAdaptiveSharpenOutput, width, height, 3553);
            }
            if (this.mProcessSuccess != i7) {
                int i10 = this.mTexType;
                StringBuilder sbS2 = AbstractC3879d.s("process error,ret:", iAdaptiveSharpenProcess, ",width:", width, ",height:");
                sbS2.append(height);
                sbS2.append(",texTarget:");
                sbS2.append(this.mInTextureTarget);
                TextureRenderLog.e(i10, LOG_TAG, sbS2.toString());
                this.mProcessSuccess = i7;
            }
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(4, this.mEffectType, "");
            }
        }
        this.mSurfaceTexture.setOption(15, 0);
        this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        SharpenBaseWrapper sharpenBaseWrapper = this.mWrapper;
        if (sharpenBaseWrapper != null) {
            sharpenBaseWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
            TextureRenderLog.i(this.mTexType, LOG_TAG, "sharpen released");
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, int i9) {
        if (i7 == 14) {
            this.mDiffImgSmoothEnable = i9;
            e.o(i9, this.mTexType, "set DiffImgSmoothEnable:", LOG_TAG);
        } else if (i7 != 17) {
            super.setOption(i7, i9);
        } else {
            this.mSceneMode = i9;
            e.o(i9, this.mTexType, "set SceneMode:", LOG_TAG);
        }
    }

    public boolean supportProcessResolution(int i7, int i9) {
        if (this.mMaxWidth <= 0 || this.mMaxHeight <= 0) {
            return true;
        }
        int iMax = Math.max(i7, i9);
        int iMin = Math.min(i7, i9);
        int iMax2 = Math.max(this.mMaxWidth, this.mMaxHeight);
        int iMin2 = Math.min(this.mMaxWidth, this.mMaxHeight);
        if (iMax <= iMax2 && iMin <= iMin2) {
            return true;
        }
        TextureRenderLog.e(this.mTexType, LOG_TAG, "width/height out of range");
        return false;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, float f5) {
        switch (i7) {
            case 11:
                this.mAmount = f5;
                break;
            case 12:
                this.mOverRatio = f5;
                break;
            case 13:
                this.mEdgeWeightGamma = f5;
                break;
            default:
                super.setOption(i7, f5);
                break;
        }
        TextureRenderLog.i(this.mTexType, LOG_TAG, "setOption float, key:" + i7 + ",value:" + f5);
    }
}
