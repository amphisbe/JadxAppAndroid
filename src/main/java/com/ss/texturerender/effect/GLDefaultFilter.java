package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class GLDefaultFilter extends AbsEffect {
    private static final String LOG_TAG = "TR_GLDefaultFilter";
    public static final int OPTION_FILTER_CALL_GLFINISH = 20006;
    public static final int OPTION_FILTER_INT_GL_ERROR = 20005;
    public static final int OPTION_FILTER_INT_PORT_HEIGHT = 20002;
    public static final int OPTION_FILTER_INT_PORT_WIDTH = 20001;
    public static final int OPTION_FILTER_INT_PORT_X = 20003;
    public static final int OPTION_FILTER_INT_PORT_Y = 20004;
    int FLOAT_SIZE_BYTES;
    protected int TEXTURE_VERTICES_DATA_STRIDE_BYTES;
    protected int TRIANGLE_VERTICES_DATA_POS_OFFSET;
    protected int TRIANGLE_VERTICES_DATA_STRIDE_BYTES;
    protected int TRIANGLE_VERTICES_DATA_UV_OFFSET;
    private final String fragmentDefaultShader;
    protected boolean isMirrorHorizontal;
    protected boolean isMirrorVertical;
    protected float mCropHeightNormalize;
    protected float[] mCropTextureCoord;
    protected float mCropWidthNormalize;
    protected float mCropXNormalize;
    protected float mCropYNormalize;
    protected int mGLError;
    protected ShortBuffer mIndexBuffers;
    protected int mInputTextureHandle;
    protected int mIsCallGLfinish;
    protected float mLayoutAspectRatio;
    protected int mLayoutMode;
    protected boolean mNeedClear;
    protected int mOutTexHeight;
    protected int mOutTexWidth;
    protected int mProgram;
    protected int mRotation;
    protected int mTextureMagFilter;
    protected int mTextureMinFilter;
    protected FloatBuffer mTextureVertices;
    protected FloatBuffer mTriangleVertices;
    protected int mViewPortHeight;
    protected int mViewPortWidth;
    protected int mViewPortX;
    protected int mViewPortY;
    protected int maPositionHandle;
    protected int maTextureHandle;
    private final String vertexDefaultShader;
    public static float[] mTriangleVerticesData = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    public static float[] mTextureVerticesData = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    public GLDefaultFilter(int i7) {
        this(i7, 7);
    }

    private void mirror(int i7, FloatBuffer floatBuffer) {
        if (this.mTextureVertices == null) {
            return;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        if (floatBuffer != null) {
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.put(floatBuffer);
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.flip();
        } else {
            floatBufferAsFloatBuffer.put(mTextureVerticesData);
        }
        if (i7 == 30) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(5));
        } else if (i7 == 31) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(3));
        } else {
            this.mTextureVertices.put(floatBufferAsFloatBuffer).position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        floatBufferAsFloatBuffer.clear();
    }

    private void reTransformIfNeeded() {
        int i7;
        int i9;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(146) == 0 && (i9 = this.mRotation) != 0) {
            rotate(this.mTextureVertices, i9);
        }
        if (this.isMirrorHorizontal) {
            mirror(30, this.mTextureVertices);
        }
        if (this.isMirrorVertical) {
            mirror(31, this.mTextureVertices);
        }
        VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
        if (videoSurfaceTexture2 == null || videoSurfaceTexture2.getIntOption(146) != 1 || (i7 = this.mRotation) == 0) {
            return;
        }
        rotate(this.mTextureVertices, i7);
    }

    private void rotate(FloatBuffer floatBuffer, int i7) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        if (floatBuffer != null) {
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.put(floatBuffer);
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.flip();
        } else {
            floatBufferAsFloatBuffer.put(mTextureVerticesData);
        }
        if (i7 < 0) {
            i7 += 360;
        }
        if (i7 == 90) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(5));
        } else if (i7 == 180) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(1));
        } else if (i7 == 270) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(3));
        } else {
            this.mTextureVertices.put(floatBufferAsFloatBuffer).position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        floatBufferAsFloatBuffer.clear();
    }

    @Nullable
    public EffectTexture genTexture() {
        TextureRenderer textureRenderer = this.mParentRender;
        if (textureRenderer == null || textureRenderer.getEffectTextureManager() == null) {
            return null;
        }
        return this.mSurfaceTexture != null ? this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, this.mSurfaceTexture.getIntOption(130)) : this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i7) {
        switch (i7) {
            case 20001:
                return this.mViewPortWidth;
            case OPTION_FILTER_INT_PORT_HEIGHT /* 20002 */:
                return this.mViewPortHeight;
            case OPTION_FILTER_INT_PORT_X /* 20003 */:
                return this.mViewPortX;
            case OPTION_FILTER_INT_PORT_Y /* 20004 */:
                return this.mViewPortY;
            case OPTION_FILTER_INT_GL_ERROR /* 20005 */:
                return this.mGLError;
            default:
                return super.getIntOption(i7);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i7) {
        return i7 != 11000 ? i7 != 11001 ? super.getStringOption(i7) : "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n" : "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        int iCompileShader = ShaderHelper.compileShader(35633, getStringOption(11000));
        int iCompileShader2 = ShaderHelper.compileShader(35632, getStringOption(11001));
        if (iCompileShader == 0 || iCompileShader2 == 0) {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(8, this.mEffectType, "compile shader error");
            }
            return -1;
        }
        int iCreateAndLinkProgram = ShaderHelper.createAndLinkProgram(iCompileShader, iCompileShader2, null);
        this.mProgram = iCreateAndLinkProgram;
        if (iCreateAndLinkProgram != 0) {
            this.mInputTextureHandle = GLES20.glGetUniformLocation(iCreateAndLinkProgram, "sTexture");
            this.maPositionHandle = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
            this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
            initParam();
            this.mGLError = 0;
            return 0;
        }
        TextureRenderLog.i(this.mTexType, LOG_TAG, "create program error,filter:" + this.mEffectType);
        this.mGLError = -1;
        VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
        if (videoSurfaceTexture3 != null) {
            videoSurfaceTexture3.notifyError(9, this.mEffectType, "create program error");
        }
        return -1;
    }

    public void initParam() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(mTextureVerticesData).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(mTriangleVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(mTriangleVerticesData).position(0);
    }

    public int onDrawFrameAfter() {
        return 0;
    }

    public int onDrawFrameBefore() {
        return 0;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return process(effectTexture, frameBuffer, Boolean.TRUE);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        int i7 = this.mProgram;
        if (i7 > 0) {
            GLES20.glDeleteProgram(i7);
        }
        return super.release();
    }

    public void resetCropParams() {
        Bundle bundle = new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 11);
        bundle.putFloat("width", 1.0f);
        bundle.putFloat("height", 1.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
        setOption(bundle);
    }

    public void resetRotationMirrorParams() {
        FloatBuffer floatBuffer = this.mTextureVertices;
        if (floatBuffer != null) {
            floatBuffer.position(0);
            this.mTextureVertices.put(mTextureVerticesData).position(0);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, int i9) {
        boolean z3;
        if (i7 == 26) {
            if (this.mLayoutMode != i9) {
                FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.mTextureVertices = floatBufferAsFloatBuffer;
                if (floatBufferAsFloatBuffer != null) {
                    floatBufferAsFloatBuffer.put(mTextureVerticesData).position(0);
                }
                this.mLayoutMode = i9;
                reTransformIfNeeded();
            }
            return;
        }
        if (i7 == 20006) {
            this.mIsCallGLfinish = i9;
            return;
        }
        if (i7 == 158) {
            this.mTextureMinFilter = i9;
            return;
        }
        if (i7 == 159) {
            this.mTextureMagFilter = i9;
            return;
        }
        switch (i7) {
            case 29:
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture == null || videoSurfaceTexture.getIntOption(144) != 1) {
                    int i10 = this.mRotation;
                    if (i10 != i9) {
                        rotate(this.mTextureVertices, i9 - i10);
                        this.mRotation = i9;
                    }
                } else if (this.mRotation != i9 || i9 != 0) {
                    this.mRotation = i9;
                    if (i9 == 0) {
                        resetRotationMirrorParams();
                    } else if (this.isMirrorVertical || this.isMirrorHorizontal) {
                        rotate(this.mTextureVertices, i9);
                    } else {
                        rotate(null, i9);
                    }
                }
                break;
            case 30:
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null && videoSurfaceTexture2.getIntOption(144) == 1) {
                    boolean z7 = this.isMirrorHorizontal;
                    if (z7 != (i9 > 0) || z7) {
                        z3 = i9 > 0;
                        this.isMirrorHorizontal = z3;
                        if (!z3) {
                            resetRotationMirrorParams();
                        } else {
                            mirror(30, null);
                        }
                    }
                } else if (this.isMirrorHorizontal != (i9 > 0)) {
                    this.isMirrorHorizontal = i9 > 0;
                    mirror(30, this.mTextureVertices);
                }
                break;
            case 31:
                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                if (videoSurfaceTexture3 != null && videoSurfaceTexture3.getIntOption(144) == 1) {
                    boolean z10 = this.isMirrorVertical;
                    if (z10 != (i9 > 0) || z10) {
                        z3 = i9 > 0;
                        this.isMirrorVertical = z3;
                        if (!z3) {
                            resetRotationMirrorParams();
                        } else {
                            mirror(31, null);
                        }
                    }
                } else if (this.isMirrorVertical != (i9 > 0)) {
                    this.isMirrorVertical = i9 > 0;
                    mirror(31, this.mTextureVertices);
                }
                break;
            default:
                switch (i7) {
                    case 10006:
                        this.mViewPortWidth = i9;
                        break;
                    case 10007:
                        this.mViewPortHeight = i9;
                        break;
                    case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X /* 10008 */:
                        this.mViewPortX = i9;
                        break;
                    case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y /* 10009 */:
                        this.mViewPortY = i9;
                        break;
                    case AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW /* 10010 */:
                        this.mNeedClear = i9 == 1;
                        break;
                    default:
                        super.setOption(i7, i9);
                        break;
                }
                break;
        }
    }

    public int updateDefaultRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int iRound = Math.round(effectTexture.getWidth() * this.mCropWidthNormalize);
        int iRound2 = Math.round(effectTexture.getHeight() * this.mCropHeightNormalize);
        if (frameBuffer != null) {
            this.mOutTexWidth = iRound;
            this.mOutTexHeight = iRound2;
            this.mViewPortWidth = iRound;
            this.mViewPortHeight = iRound2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
        } else {
            int i7 = this.mViewPortWidth;
            int i9 = this.mViewPortHeight;
            float f5 = iRound2;
            float f10 = iRound;
            float f11 = (f5 * 1.0f) / f10;
            float f12 = i9 * 1.0f;
            float f13 = i7;
            float f14 = f12 / f13;
            int i10 = this.mLayoutMode;
            if (i10 == 0) {
                if (f14 > f11) {
                    int i11 = this.mRotation;
                    if (i11 == 90 || i11 == 270) {
                        int iMin = Math.min((int) (f12 * f11), i7);
                        this.mViewPortWidth = iMin;
                        this.mViewPortHeight = (int) ((iMin * 1.0f) / f11);
                        float f15 = i7 - iMin;
                        float f16 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) (f15 * f16);
                        this.mViewPortY = (int) ((i9 - r0) * f16);
                    } else {
                        this.mViewPortWidth = i7;
                        this.mViewPortHeight = (int) (f13 * 1.0f * f11);
                        this.mViewPortX = 0;
                        this.mViewPortY = (int) ((i9 - r13) * this.mLayoutAspectRatio);
                    }
                } else {
                    int i12 = this.mRotation;
                    if (i12 == 90 || i12 == 270) {
                        int iMin2 = Math.min((int) ((f13 * 1.0f) / f11), i9);
                        this.mViewPortHeight = iMin2;
                        int i13 = (int) (iMin2 * 1.0f * f11);
                        this.mViewPortWidth = i13;
                        float f17 = i7 - i13;
                        float f18 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) (f17 * f18);
                        this.mViewPortY = (int) ((i9 - iMin2) * f18);
                    } else {
                        this.mViewPortWidth = (int) (f12 / f11);
                        this.mViewPortHeight = i9;
                        this.mViewPortX = (int) ((i7 - r13) * this.mLayoutAspectRatio);
                        this.mViewPortY = 0;
                    }
                }
                setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
            } else if (i10 == 2) {
                this.mViewPortWidth = i7;
                this.mViewPortHeight = i9;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                int i14 = this.mRotation;
                if (i14 == 90 || i14 == 270) {
                    float f19 = (f10 * 1.0f) / f5;
                    if (f14 > f19) {
                        float f20 = 1.0f - (f19 / f14);
                        this.mTextureVertices.put(0, this.mCropXNormalize);
                        this.mTextureVertices.put(1, (this.mCropHeightNormalize * f20 * this.mLayoutAspectRatio) + this.mCropYNormalize);
                        this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                        this.mTextureVertices.put(5, ((1.0f - ((1.0f - this.mLayoutAspectRatio) * f20)) * this.mCropHeightNormalize) + this.mCropYNormalize);
                    } else {
                        float f21 = 1.0f - (f14 / f19);
                        this.mTextureVertices.put(0, (this.mCropWidthNormalize * f21 * this.mLayoutAspectRatio) + this.mCropXNormalize);
                        this.mTextureVertices.put(1, this.mCropYNormalize);
                        this.mTextureVertices.put(2, ((1.0f - (f21 * this.mLayoutAspectRatio)) * this.mCropWidthNormalize) + this.mCropXNormalize);
                        this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                    }
                } else if (f14 > f11) {
                    float f22 = 1.0f - (f11 / f14);
                    this.mTextureVertices.put(0, (this.mCropWidthNormalize * f22 * this.mLayoutAspectRatio) + this.mCropXNormalize);
                    this.mTextureVertices.put(1, this.mCropYNormalize);
                    this.mTextureVertices.put(2, ((1.0f - ((1.0f - this.mLayoutAspectRatio) * f22)) * this.mCropWidthNormalize) + this.mCropXNormalize);
                    this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                } else {
                    float f23 = 1.0f - (f14 / f11);
                    this.mTextureVertices.put(0, this.mCropXNormalize);
                    this.mTextureVertices.put(1, (this.mCropHeightNormalize * f23 * this.mLayoutAspectRatio) + this.mCropYNormalize);
                    this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                    this.mTextureVertices.put(5, ((1.0f - ((1.0f - this.mLayoutAspectRatio) * f23)) * this.mCropHeightNormalize) + this.mCropYNormalize);
                }
                FloatBuffer floatBuffer = this.mTextureVertices;
                floatBuffer.put(3, floatBuffer.get(1));
                FloatBuffer floatBuffer2 = this.mTextureVertices;
                floatBuffer2.put(4, floatBuffer2.get(0));
                FloatBuffer floatBuffer3 = this.mTextureVertices;
                floatBuffer3.put(6, floatBuffer3.get(2));
                FloatBuffer floatBuffer4 = this.mTextureVertices;
                floatBuffer4.put(7, floatBuffer4.get(5));
                reTransformIfNeeded();
            } else {
                this.mViewPortWidth = i7;
                this.mViewPortHeight = i9;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                setOption(AbsEffect.OPTION_EFFECT_FLOATARRAY_TEXTURE_VERTICES, this.mCropTextureCoord);
            }
        }
        return 0;
    }

    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return -1;
    }

    public GLDefaultFilter(int i7, int i9) {
        super(i7, i9);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.fragmentDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 12;
        this.TEXTURE_VERTICES_DATA_STRIDE_BYTES = 8;
        this.TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
        this.TRIANGLE_VERTICES_DATA_UV_OFFSET = 0;
        this.FLOAT_SIZE_BYTES = 4;
        this.mViewPortWidth = -1;
        this.mViewPortHeight = -1;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mNeedClear = true;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        this.mCropXNormalize = 0.0f;
        this.mCropYNormalize = 0.0f;
        this.mCropWidthNormalize = 1.0f;
        this.mCropHeightNormalize = 1.0f;
        this.mCropTextureCoord = null;
        this.mTextureMinFilter = 9729;
        this.mTextureMagFilter = 9729;
        this.mRotation = 0;
        this.isMirrorHorizontal = false;
        this.isMirrorVertical = false;
        this.mGLError = 0;
        this.mIsCallGLfinish = 1;
        this.mInTextureTarget = 3553;
        this.mOrder = 0;
    }

    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer, Boolean bool) {
        EffectTexture effectTextureGenTexture;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            TextureRenderLog.e(this.mTexType, getClass().getSimpleName(), "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(12, this.mEffectType, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
            }
            return effectTexture;
        }
        if (this.mProgram == 0) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "program error,don't process,filter:" + this.mEffectType);
            VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
            if (videoSurfaceTexture3 != null) {
                videoSurfaceTexture3.notifyError(13, this.mEffectType, "program error,don't process,filter:" + this.mEffectType);
            }
            return effectTexture;
        }
        int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "filter process start,type:" + this.mEffectType);
        if (iCheckGLError != 0) {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
            if (videoSurfaceTexture4 != null) {
                videoSurfaceTexture4.notifyError(iCheckGLError, this.mEffectType, "");
            }
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
        if (videoSurfaceTexture5 != null) {
            videoSurfaceTexture5.currentEffectProcessBegin(this.mEffectType);
        }
        if (updateRenderParam(effectTexture, frameBuffer) == -1) {
            updateDefaultRenderParam(effectTexture, frameBuffer);
        }
        if (frameBuffer != null) {
            if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                TextureRenderLog.e(this.mTexType, LOG_TAG, "error width or height, w:" + this.mOutTexWidth + " h:" + this.mOutTexHeight);
                VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
                if (videoSurfaceTexture6 != null) {
                    videoSurfaceTexture6.notifyError(14, this.mEffectType, "error width or height, w:" + this.mOutTexWidth + " h:" + this.mOutTexHeight);
                }
            }
            effectTextureGenTexture = genTexture();
            if (effectTextureGenTexture == null) {
                return effectTexture;
            }
            frameBuffer.bindTexture2D(effectTextureGenTexture.getTexID());
        } else {
            effectTextureGenTexture = null;
        }
        GLES20.glUseProgram(this.mProgram);
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
        GLES20.glTexParameteri(this.mInTextureTarget, 10241, this.mTextureMinFilter);
        GLES20.glTexParameteri(this.mInTextureTarget, 10240, this.mTextureMagFilter);
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        onDrawFrameBefore();
        int iCheckGLError2 = TexGLUtils.checkGLError(this.mTexType, "filter glDrawArrays before,type:" + this.mEffectType);
        if (iCheckGLError2 == 0) {
            GLES20.glDrawArrays(5, 0, 4);
            this.mGLError = 0;
        } else {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
            if (videoSurfaceTexture7 != null) {
                videoSurfaceTexture7.notifyError(iCheckGLError2, this.mEffectType, "filter glDrawArrays before,type:" + this.mEffectType);
            }
        }
        onDrawFrameAfter();
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        if (this.mIsCallGLfinish == 1) {
            GLES20.glFinish();
        }
        if (frameBuffer != null) {
            frameBuffer.unbindTexture2D();
        }
        VideoSurfaceTexture videoSurfaceTexture8 = this.mSurfaceTexture;
        if (videoSurfaceTexture8 != null) {
            videoSurfaceTexture8.currentEffectProcessEnd(this.mEffectType);
        }
        int iCheckGLError3 = TexGLUtils.checkGLError(this.mTexType, "filter glDrawArrays after,type:" + this.mEffectType);
        if (this.mGLError == 0 && iCheckGLError3 == 0) {
            VideoSurfaceTexture videoSurfaceTexture9 = this.mSurfaceTexture;
            if (videoSurfaceTexture9 != null) {
                videoSurfaceTexture9.setOption(19, this.mEffectType, 1);
            }
            if (bool.booleanValue()) {
                effectTexture.giveBack();
            }
            return effectTextureGenTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture10 = this.mSurfaceTexture;
        if (videoSurfaceTexture10 != null) {
            videoSurfaceTexture10.notifyError(iCheckGLError3, this.mEffectType, "filter glDrawArrays after,type:" + this.mEffectType);
        }
        if (effectTextureGenTexture != null) {
            effectTextureGenTexture.giveBack();
        }
        this.mGLError = -1;
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, float f5) {
        if (i7 != 27) {
            return;
        }
        this.mLayoutAspectRatio = f5;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i7, float[] fArr) {
        if (i7 != 13000) {
            super.setOption(i7, fArr);
        } else if (fArr != null) {
            this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
            this.mTextureVertices.put(fArr);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i7 = bundle.getInt(TextureRenderKeys.KEY_IS_ACTION, -1);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, -1) == 11) {
            if (i7 == 21 || i7 == 28 || i7 == 35) {
                float f5 = bundle.getFloat("width", 1.0f);
                float f10 = bundle.getFloat("height", 1.0f);
                float f11 = bundle.getFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
                float f12 = bundle.getFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
                if (f11 > 1.0f || f11 < 0.0f || f12 > 1.0f || f12 < 0.0f || f5 <= 0.0f || f10 <= 0.0f) {
                    return;
                }
                if (f12 == this.mCropYNormalize && f11 == this.mCropXNormalize && f5 == this.mCropWidthNormalize && f10 == this.mCropHeightNormalize) {
                    return;
                }
                this.mCropWidthNormalize = f5;
                this.mCropHeightNormalize = f10;
                this.mCropXNormalize = f11;
                this.mCropYNormalize = f12;
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                this.mCropXNormalize = f11;
                float f13 = f12 >= 0.0f ? f12 : 0.0f;
                this.mCropYNormalize = f13;
                if (f11 + f5 > 1.0f) {
                    f5 = 1.0f - f11;
                }
                this.mCropWidthNormalize = f5;
                if (f13 + f10 > 1.0f) {
                    f10 = 1.0f - f13;
                }
                this.mCropHeightNormalize = f10;
                this.mCropTextureCoord = new float[]{f11, f13, f11 + f5, f13, f11, f13 + f10, f5 + f11, f10 + f13};
                TextureRenderLog.i(this.mTexType, LOG_TAG, "param set success, bundle:" + bundle);
            }
        }
    }
}
