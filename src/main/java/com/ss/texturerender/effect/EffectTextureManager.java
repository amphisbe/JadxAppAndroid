package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class EffectTextureManager {
    private static final String LOG_TAG = "TR_EffectTextureManager";
    private int mTexType;
    private boolean useGLForsr;
    private LinkedList<EffectTexture> mTextureList = new LinkedList<>();
    private int mMaxSize = 4;

    public EffectTextureManager(int i7) {
        this.useGLForsr = false;
        this.mTexType = -1;
        if (DeviceManager.isVRDevice()) {
            this.useGLForsr = true;
        }
        this.mTexType = i7;
    }

    public EffectTexture genTexture(int i7, int i9) {
        return genTexture(i7, i9, 6408, 6408, 5121);
    }

    public void onTextureReturn(EffectTexture effectTexture) {
        Iterator<EffectTexture> it = this.mTextureList.iterator();
        while (it.hasNext()) {
            if (effectTexture.isEqualTo(it.next())) {
                return;
            }
        }
        this.mTextureList.offer(effectTexture);
        while (this.mTextureList.size() > this.mMaxSize) {
            EffectTexture effectTexturePoll = this.mTextureList.poll();
            TexGLUtils.deleteTexture(effectTexturePoll.getTexID());
            TextureRenderLog.i(this.mTexType, LOG_TAG, "onTextureReturn delTex:" + effectTexturePoll);
        }
    }

    public void release() {
        while (!this.mTextureList.isEmpty()) {
            EffectTexture effectTexturePoll = this.mTextureList.poll();
            TexGLUtils.deleteTexture(effectTexturePoll.getTexID());
            TextureRenderLog.i(this.mTexType, LOG_TAG, "release delTex:" + effectTexturePoll);
        }
    }

    public EffectTexture genTexture(int i7, int i9, int i10) {
        return i10 >= 10 ? genTexture(i7, i9, 32857, 6408, 33640) : genTexture(i7, i9);
    }

    public EffectTexture genTexture(int i7, int i9, int i10, int i11, int i12) {
        int iGenTexture;
        Iterator<EffectTexture> it = this.mTextureList.iterator();
        EffectTexture effectTexturePoll = null;
        while (it.hasNext()) {
            effectTexturePoll = it.next();
            if (i7 == effectTexturePoll.getWidth() && i9 == effectTexturePoll.getHeight()) {
                if (i10 == effectTexturePoll.getInternalFormat()) {
                    if (i11 == effectTexturePoll.getFormat()) {
                        if (i12 == effectTexturePoll.getType()) {
                            it.remove();
                            return effectTexturePoll;
                        }
                    }
                }
            }
        }
        if (!this.useGLForsr) {
            effectTexturePoll = this.mTextureList.poll();
        }
        if (effectTexturePoll != null && !this.useGLForsr) {
            iGenTexture = effectTexturePoll.getTexID();
        } else {
            iGenTexture = TexGLUtils.genTexture(3553);
        }
        int i13 = iGenTexture;
        GLES20.glBindTexture(3553, i13);
        if (this.useGLForsr) {
            GLES30.glTexStorage2D(3553, 1, 32856, i7, i9);
        } else {
            GLES20.glTexImage2D(3553, 0, i10, i7, i9, 0, i11, i12, null);
        }
        EffectTexture effectTexture = new EffectTexture(this, i13, i7, i9, 3553, i10, i11, i12);
        TextureRenderLog.i(this.mTexType, LOG_TAG, "genTexture:" + effectTexture.toString());
        return effectTexture;
    }
}
