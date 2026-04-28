package com.ss.texturerender;

import android.content.Context;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.view.Surface;
import com.ss.texturerender.effect.EffectConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class TextureRenderManager {
    private static final String TAG = "TextureRenderManager";
    public static final int TEX_EXT = 2;
    public static final int TEX_LIVE = 1;
    public static final int TEX_OVERLAY = 4;
    public static final int TEX_PICOVR = 8;
    public static final int TEX_VOD = 0;
    private static TextureRenderManager mManager;
    private Context mContext;
    private List<TextureRenderer> mRenderers = new ArrayList();
    private ReentrantLock mListLock = new ReentrantLock();
    private String mTextureError = null;

    private TextureRenderManager() {
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i7) {
        return genRenderSurface(effectConfig, i7, null, null, false);
    }

    public static synchronized TextureRenderManager getManager() {
        try {
            if (mManager == null) {
                mManager = new TextureRenderManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mManager;
    }

    private TextureRenderer getRenderer(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig) {
        TextureRenderer textureRenderer;
        TextureRenderer next;
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            textureRenderer = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.texType() == i7) {
                if (next.getState() >= 1) {
                    break;
                }
                TextureRenderLog.i(next.texType(), TAG, "remove render =" + next + " state = " + next.getState());
                next.release();
                it.remove();
            }
        }
        if (next == null) {
            TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i7, eGLContext, eGLConfig, false);
            if (textureRendererCreateRender.getState() != -1) {
                this.mRenderers.add(textureRendererCreateRender);
                TextureRenderLog.i(textureRendererCreateRender.texType(), TAG, "add render = " + textureRendererCreateRender + ", effectconfig= " + effectConfig + ", texType =" + i7 + ",size = " + this.mRenderers.size());
                textureRenderer = textureRendererCreateRender;
            } else {
                this.mTextureError = textureRendererCreateRender.getErrorReason();
                textureRendererCreateRender.release();
            }
        } else {
            textureRenderer = next;
        }
        this.mListLock.unlock();
        return textureRenderer;
    }

    private void releaseRenderers() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (it.hasNext()) {
            TextureRenderer next = it.next();
            int iTexType = next.texType();
            TextureRenderLog.i(iTexType, TAG, "render = " + next + ", call release");
            next.release();
            it.remove();
            TextureRenderLog.i(iTexType, TAG, "release : remove render =" + next + "size = " + this.mRenderers.size());
        }
        this.mListLock.unlock();
    }

    public synchronized void asyncInitSR(int i7, int i9, String str, String str2, String str3) {
        if (isSRRenderAvaiable(i7)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i7);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i9, str, str2, str3);
            videoSurfaceGenAvaiableSurface.release();
        }
    }

    public boolean clearSurface(Surface surface, boolean z3) {
        return clearSurface(surface, z3, null, null);
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i7) {
        return genAvaiableSurface(effectConfig, i7, (EGLContext) null, (EGLConfig) null);
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getTextureError() {
        return this.mTextureError;
    }

    public synchronized boolean isEffectAvailable(EffectConfig effectConfig, int i7) {
        try {
            boolean z3 = false;
            if (this.mRenderers.size() == 0) {
                return false;
            }
            this.mListLock.lock();
            Iterator<TextureRenderer> it = this.mRenderers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TextureRenderer next = it.next();
                if (next.getEffectConfig().isSubSet(effectConfig) && next.texType() == i7 && (next.texType() & 4) == 0) {
                    z3 = true;
                    break;
                }
            }
            this.mListLock.unlock();
            return z3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean isSRRenderAvaiable(int i7) {
        try {
            boolean z3 = false;
            if (this.mRenderers.size() == 0) {
                return false;
            }
            this.mListLock.lock();
            Iterator<TextureRenderer> it = this.mRenderers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TextureRenderer next = it.next();
                if (next.getEffectConfig().isOpenSR() && next.texType() == i7 && (next.texType() & 4) == 0) {
                    z3 = true;
                    break;
                }
            }
            this.mListLock.unlock();
            return z3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void release() {
        releaseRenderers();
        mManager = null;
    }

    public void releaseAllEffectNodes() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        Bundle bundle = new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 32);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 24);
        TextureRenderer next = null;
        while (it.hasNext()) {
            next = it.next();
            TextureRenderLog.i(next.texType(), TAG, "render = " + next + ", call release nodes");
            next.sendMessage(36, bundle);
        }
        TextureRenderLog.i(-1, TAG, "releaseAllEffectNodes end," + next + "size = " + this.mRenderers.size());
        this.mListLock.unlock();
    }

    public void setContext(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genRenderSurface(effectConfig, i7, null, null, false);
    }

    public boolean clearSurface(Surface surface, boolean z3, EGLContext eGLContext, EGLConfig eGLConfig) {
        if (surface == null) {
            TextureRenderLog.e(-1, TAG, "invalid parameter");
            return false;
        }
        TextureRenderer renderer = getRenderer(new EffectConfig(2), 2, eGLContext, eGLConfig);
        if (renderer != null) {
            return renderer.clearSurface(surface, z3);
        }
        TextureRenderLog.e(-1, TAG, "couldn't get a renderer return");
        return false;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genAvaiableSurface(effectConfig, i7, null, null, false);
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig, boolean z3) {
        TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i7, eGLContext, eGLConfig, z3);
        TextureRenderLog.i(textureRendererCreateRender.texType(), TAG, "new TextureRenderer use:" + textureRendererCreateRender);
        if (textureRendererCreateRender.getState() != -1) {
            VideoSurface videoSurfaceGenOffscreenSurface = textureRendererCreateRender.genOffscreenSurface();
            if (videoSurfaceGenOffscreenSurface == null) {
                this.mTextureError = textureRendererCreateRender.getErrorReason();
                textureRendererCreateRender.release();
                return null;
            }
            this.mListLock.lock();
            this.mRenderers.add(textureRendererCreateRender);
            TextureRenderLog.i(textureRendererCreateRender.texType(), TAG, "add render = " + textureRendererCreateRender + ", effectconfig= " + effectConfig + ", texType =" + i7 + ",size = " + this.mRenderers.size());
            this.mListLock.unlock();
            return videoSurfaceGenOffscreenSurface;
        }
        this.mTextureError = textureRendererCreateRender.getErrorReason();
        textureRendererCreateRender.release();
        return null;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig, boolean z3) {
        if (this.mRenderers.size() == 0) {
            return genRenderSurface(effectConfig, i7, eGLContext, eGLConfig, z3);
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        VideoSurface videoSurfaceGenOffscreenSurface = null;
        while (it.hasNext()) {
            TextureRenderer next = it.next();
            EffectConfig effectConfig2 = next.getEffectConfig();
            TextureRenderLog.i(next.texType(), TAG, "tmpConfig: " + effectConfig2 + ", config: " + effectConfig);
            if (!effectConfig2.isSubSet(effectConfig)) {
                TextureRenderLog.i(next.texType(), TAG, "render type is mis match = " + effectConfig2 + ", " + effectConfig);
            } else if (next.texType() != i7) {
                TextureRenderLog.i(next.texType(), TAG, "tex type is mis match = " + next.texType() + ", " + i7);
            } else if ((i7 & 4) == (next.texType() & 4)) {
                TextureRenderLog.i(next.texType(), TAG, "TextureRenderer use:" + next);
                videoSurfaceGenOffscreenSurface = next.genOffscreenSurface();
                if (videoSurfaceGenOffscreenSurface == null && next.getState() < 1) {
                    TextureRenderLog.i(next.texType(), TAG, "remove render =" + next + " state = " + next.getState());
                    next.release();
                    it.remove();
                } else if (videoSurfaceGenOffscreenSurface != null) {
                    this.mListLock.unlock();
                    return videoSurfaceGenOffscreenSurface;
                }
            }
        }
        this.mListLock.unlock();
        if (videoSurfaceGenOffscreenSurface != null) {
            return null;
        }
        return genRenderSurface(effectConfig, i7, eGLContext, eGLConfig, z3);
    }

    public synchronized void asyncInitSR(int i7, int i9, String str, String str2, String str3, int i10, int i11) {
        asyncInitSR(i7, i9, str, str2, str3, i10, i11, null);
    }

    public synchronized void asyncInitSR(int i7, int i9, String str, String str2, String str3, int i10, int i11, String str4) {
        if (isSRRenderAvaiable(i7)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i7);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i9, str, str2, str3, i10, i11, str4);
            videoSurfaceGenAvaiableSurface.release();
        }
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z3, int i7) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i7);
        effectConfig.setOpenSR(z3);
        return genAvaiableSurface(effectConfig, i7);
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z3, int i7, EGLContext eGLContext, EGLConfig eGLConfig) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i7);
        effectConfig.setOpenSR(z3);
        return genAvaiableSurface(effectConfig, i7, eGLContext, eGLConfig);
    }
}
