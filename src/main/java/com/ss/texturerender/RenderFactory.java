package com.ss.texturerender;

import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.overlay.OverlayVideoTextureRenderer;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes3.dex */
class RenderFactory {
    public static final String PICO_VIDEO_VR = "com.ss.texturerenderpicovr.PicoVRVideoTextureRender";

    public static TextureRenderer createRender(EffectConfig effectConfig, int i7, EGLContext eGLContext, EGLConfig eGLConfig, boolean z3) {
        if ((i7 & 4) > 0) {
            return new OverlayVideoTextureRenderer(effectConfig, i7, eGLContext, eGLConfig);
        }
        if ((i7 & 8) <= 0) {
            return new VideoTextureRenderer(effectConfig, i7, eGLContext, eGLConfig, z3);
        }
        TextureRenderer textureRenderer = null;
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(0, PICO_VIDEO_VR);
            if (clzUsingPluginLoader != null) {
                Constructor<?> constructor = clzUsingPluginLoader.getConstructor(EffectConfig.class, Integer.TYPE);
                if (constructor != null) {
                    textureRenderer = (TextureRenderer) constructor.newInstance(effectConfig, Integer.valueOf(i7));
                } else {
                    TextureRenderLog.e(i7, "PicoTextureRender", "PicoTextureCreate fail constructor is null");
                }
            } else {
                TextureRenderLog.e(i7, "PicoTextureRender", "PicoTextureCreate fail srClz is null");
            }
        } catch (Exception e2) {
            TextureRenderLog.e(i7, "PicoTextureRender", "PicoTextureCreate fail:" + e2.toString());
        }
        return textureRenderer;
    }
}
