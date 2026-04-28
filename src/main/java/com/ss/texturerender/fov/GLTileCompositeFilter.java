package com.ss.texturerender.fov;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import java.nio.Buffer;
import java.util.Arrays;
import java.util.LinkedList;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class GLTileCompositeFilter extends GLDefaultFilter {
    private static final String LOG_TAG = "GLTileCompositeFilter";
    private final String fragmentShader;
    private int mAntiColorHandle;
    private TileInfo mBackgroundTileInfos;
    private TileInfo[] mCurrTileInfos;
    private int mDecodedBackgroundTexHeight;
    private int mDecodedBackgroundTexWidth;
    private int mDepthZHandle;
    private int mGlobalClampHandle;
    private int mScaleOffsetHandle;
    private int mVertexScaleOffsetHandle;
    private final String vertexShader;

    public GLTileCompositeFilter(int i7) {
        super(i7, 18);
        this.vertexShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform float DepthZ;\nuniform vec2 globalClamp;\nuniform vec4 vertexScaleOffset;\nvoid main() {\n  vec2 positionXY = (vec2(aPosition.x, aPosition.y) / 2.0 + 0.5) * vertexScaleOffset.xy + vertexScaleOffset.zw;\n  positionXY = (positionXY - 0.5) * 2.0;\n  gl_Position = vec4(positionXY.x, positionXY.y, DepthZ, 1.0);\n  vTextureCoord = clamp(aTextureCoord.xy, vec2(globalClamp.x), vec2(globalClamp.y));\n}\n";
        this.fragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform vec4 scaleOffset;\nuniform int antiColor;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord * scaleOffset.xy + scaleOffset.zw);\n  if (antiColor == 1) {\n      gl_FragColor.rgba = gl_FragColor.bgra;\n  }\n}\n";
        this.mBackgroundTileInfos = null;
        this.mCurrTileInfos = null;
        this.mDecodedBackgroundTexWidth = 0;
        this.mDecodedBackgroundTexHeight = 0;
        this.mOrder = 99;
    }

    private void drawBackground(TileInfo tileInfo) {
        int i7;
        int i9;
        int i10;
        TileInfo tileInfo2 = tileInfo;
        GLES20.glUniform1f(this.mDepthZHandle, 0.9f);
        GLES20.glUniform2f(this.mGlobalClampHandle, 3.0f / this.mDecodedBackgroundTexWidth, 1.0f - (3.0f / this.mDecodedBackgroundTexHeight));
        int i11 = 0;
        GLES20.glUniform1i(this.mAntiColorHandle, 0);
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i15 < tileInfo2.backgroundTileHeightCount) {
            int i16 = i12;
            int i17 = i13;
            int i18 = i14;
            int i19 = i11;
            int i20 = i19;
            while (true) {
                int i21 = tileInfo2.backgroundTileWidthCount;
                if (i19 < i21) {
                    if (i18 == i21 - 1) {
                        int i22 = tileInfo2.backgroundTileHeightCount;
                        int i23 = i18;
                        int i24 = i19;
                        i7 = i15;
                        i9 = i11;
                        drawTile(i21, i22, i21, i22, i17, i23, i16, i16, i20, i24, i7, i7, tileInfo2.tileWidth, tileInfo2.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo2.paddingY, tileInfo.is3DInput());
                        i16++;
                        i20 = i24 + 1;
                        i10 = i24;
                        i17 = i9;
                    } else {
                        int i25 = i19;
                        i7 = i15;
                        i9 = i11;
                        if (i25 == i21 - 1) {
                            int i26 = tileInfo.backgroundTileHeightCount;
                            i10 = i25;
                            drawTile(i21, i26, i21, i26, i17, i18, i16, i16, i20, i25, i7, i7, tileInfo.tileWidth, tileInfo.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo.paddingY, tileInfo.is3DInput());
                            i17 = i18 + 1;
                        } else {
                            i10 = i25;
                            i18++;
                            i19 = i10 + 1;
                            tileInfo2 = tileInfo;
                            i15 = i7;
                            i11 = i9;
                        }
                    }
                    i18 = i17;
                    i19 = i10 + 1;
                    tileInfo2 = tileInfo;
                    i15 = i7;
                    i11 = i9;
                }
            }
            i15++;
            tileInfo2 = tileInfo;
            i13 = i17;
            i12 = i16;
            i14 = i18;
        }
    }

    private void drawOverlay(TileInfo tileInfo) {
        int i7;
        int i9;
        int[] iArr;
        int i10;
        TileInfo tileInfo2 = tileInfo;
        GLES20.glUniform1f(this.mDepthZHandle, 0.1f);
        GLES20.glUniform2f(this.mGlobalClampHandle, 0.0f, 1.0f);
        GLES20.glUniform1i(this.mAntiColorHandle, 1);
        int length = tileInfo2.visibleArray.length();
        int[] iArr2 = new int[length];
        int i11 = 0;
        while (true) {
            i7 = -1;
            if (i11 >= tileInfo2.visibleArray.length()) {
                break;
            }
            try {
                iArr2[i11] = tileInfo2.visibleArray.getInt(i11);
            } catch (JSONException e2) {
                iArr2[i11] = -1;
                e2.printStackTrace();
            }
            i11++;
        }
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr2[i12];
            if (i13 == i7) {
                iArr = iArr2;
                i9 = i7;
                i10 = length;
            } else {
                int i14 = tileInfo2.srcTileWidthCount;
                int i15 = i12 / i14;
                int i16 = i12 % i14;
                int i17 = tileInfo2.dstTileWidthCount;
                int i18 = i13 / i17;
                int i19 = i13 % i17;
                i9 = i7;
                iArr = iArr2;
                i10 = length;
                drawTile(i14, tileInfo2.srcTileHeightCount, i17, tileInfo2.dstTileHeightCount, i16, i16, i15, i15, i19, i19, i18, i18, tileInfo2.tileWidth, tileInfo2.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo2.paddingY, tileInfo.is3DInput());
            }
            i12++;
            tileInfo2 = tileInfo;
            i7 = i9;
            iArr2 = iArr;
            length = i10;
        }
    }

    private void drawTile(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z3) {
        float f5 = i7;
        float f10 = ((i13 - i12) + 1) / f5;
        float f11 = i9;
        float f12 = ((i15 - i14) + 1) / f11;
        float f13 = i12 / f5;
        float f14 = i14 / f11;
        float f15 = i10;
        float f16 = ((i17 - i16) + 1) / f15;
        float f17 = i11;
        float f18 = ((i19 - i18) + 1) / f17;
        float f19 = i16 / f15;
        float f20 = ((i11 - i18) - 1) / f17;
        if (!z3) {
            float f21 = i24;
            GLES20.glUniform4f(this.mScaleOffsetHandle, f10, (1.0f - (f21 / i21)) * f12, f13, ((f21 / 2.0f) / i23) + f14);
            GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f16, -f18, f19, f20 + f18);
            GLES20.glDrawArrays(5, 0, 4);
            return;
        }
        float f22 = i24;
        float f23 = ((1.0f - (f22 / i21)) * f12) / 2.0f;
        float f24 = f22 / 4.0f;
        float f25 = i23;
        GLES20.glUniform4f(this.mScaleOffsetHandle, f10, f23, f13, (f24 / f25) + f14);
        float f26 = (-f18) / 2.0f;
        float f27 = f20 / 2.0f;
        float f28 = f18 / 2.0f;
        GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f16, f26, f19, f27 + 0.5f + f28);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glUniform4f(this.mScaleOffsetHandle, f10, f23, f13, ((f24 * 3.0f) / f25) + f14 + f23);
        GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f16, f28, f19, f27);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void updateMappingInfo(long j) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        LinkedList<VideoSurfaceTexture.FrameMetaData> frameMetaData = videoSurfaceTexture.getFrameMetaData(videoSurfaceTexture.getTimestamp(), j);
        if (frameMetaData == null) {
            updateTileInfo(null);
            TextureRenderLog.d(this.mTexType, LOG_TAG, "debug -> frameMetaData not found, ts " + this.mSurfaceTexture.getTimestamp());
            return;
        }
        for (int i7 = 0; i7 < frameMetaData.size(); i7++) {
            String stringifiedTileInfo = frameMetaData.get(i7).getStringifiedTileInfo();
            TileInfo tileInfoUpdateTileInfo = updateTileInfo(stringifiedTileInfo);
            int i9 = tileInfoUpdateTileInfo.streamIndex;
            if (i9 == 0) {
                this.mBackgroundTileInfos = tileInfoUpdateTileInfo;
            } else {
                this.mCurrTileInfos[i9 - 1] = tileInfoUpdateTileInfo;
            }
            TextureRenderLog.d(this.mTexType, LOG_TAG, "debug -> tile info " + stringifiedTileInfo);
        }
    }

    private TileInfo updateTileInfo(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return TileInfo.create(str);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i7) {
        return i7 != 11000 ? i7 != 11001 ? super.getStringOption(i7) : "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform vec4 scaleOffset;\nuniform int antiColor;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord * scaleOffset.xy + scaleOffset.zw);\n  if (antiColor == 1) {\n      gl_FragColor.rgba = gl_FragColor.bgra;\n  }\n}\n" : "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform float DepthZ;\nuniform vec2 globalClamp;\nuniform vec4 vertexScaleOffset;\nvoid main() {\n  vec2 positionXY = (vec2(aPosition.x, aPosition.y) / 2.0 + 0.5) * vertexScaleOffset.xy + vertexScaleOffset.zw;\n  positionXY = (positionXY - 0.5) * 2.0;\n  gl_Position = vec4(positionXY.x, positionXY.y, DepthZ, 1.0);\n  vTextureCoord = clamp(aTextureCoord.xy, vec2(globalClamp.x), vec2(globalClamp.y));\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        this.mInTextureTarget = 36197;
        this.mVertexScaleOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "vertexScaleOffset");
        this.mDepthZHandle = GLES20.glGetUniformLocation(this.mProgram, "DepthZ");
        this.mScaleOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "scaleOffset");
        this.mGlobalClampHandle = GLES20.glGetUniformLocation(this.mProgram, "globalClamp");
        this.mAntiColorHandle = GLES20.glGetUniformLocation(this.mProgram, "antiColor");
        this.mLayoutMode = 0;
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int length = effectTexture.getExtraEffectTexture().length;
        TileInfo[] tileInfoArr = this.mCurrTileInfos;
        if (tileInfoArr == null || tileInfoArr.length != length) {
            this.mCurrTileInfos = new TileInfo[length];
        }
        this.mBackgroundTileInfos = null;
        Arrays.fill(this.mCurrTileInfos, (Object) null);
        updateMappingInfo(length + 1);
        TileInfo tileInfo = this.mBackgroundTileInfos;
        if (tileInfo != null && (this.mDecodedBackgroundTexWidth != tileInfo.getBackgroundTexWidth() || this.mDecodedBackgroundTexHeight != this.mBackgroundTileInfos.getBackgroundTexHeight())) {
            this.mDecodedBackgroundTexWidth = this.mBackgroundTileInfos.getBackgroundTexWidth();
            this.mDecodedBackgroundTexHeight = this.mBackgroundTileInfos.getBackgroundTexHeight();
        }
        this.mOutTexWidth = this.mSurfaceTexture.getTexWidth();
        this.mOutTexHeight = this.mSurfaceTexture.getTexHeight();
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            TextureRenderLog.d(this.mTexType, getClass().getSimpleName(), "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
            return effectTexture;
        }
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        if (updateRenderParam(effectTexture, null) == -1) {
            updateDefaultRenderParam(effectTexture, null);
        }
        GLES20.glUseProgram(this.mProgram);
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        onDrawFrameBefore();
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        if (this.mBackgroundTileInfos != null) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
            GLES20.glUniform1i(this.mInputTextureHandle, 0);
            GLES20.glTexParameteri(this.mInTextureTarget, 10241, 9729);
            GLES20.glTexParameteri(this.mInTextureTarget, 10240, 9729);
            drawBackground(this.mBackgroundTileInfos);
        }
        int i7 = 0;
        while (true) {
            TileInfo[] tileInfoArr2 = this.mCurrTileInfos;
            if (i7 >= tileInfoArr2.length) {
                onDrawFrameAfter();
                GLES20.glBindTexture(this.mInTextureTarget, 0);
                GLES20.glDisableVertexAttribArray(this.maPositionHandle);
                GLES20.glDisableVertexAttribArray(this.maTextureHandle);
                this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
                effectTexture.giveBack();
                GLES20.glFinish();
                this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
                return null;
            }
            if (tileInfoArr2[i7] != null) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getExtraEffectTexture()[i7].getTexID());
                GLES20.glUniform1i(this.mInputTextureHandle, 0);
                GLES20.glTexParameteri(this.mInTextureTarget, 10241, 9728);
                GLES20.glTexParameteri(this.mInTextureTarget, 10240, 9728);
                drawOverlay(this.mCurrTileInfos[i7]);
            }
            i7++;
        }
    }
}
