package com.ss.ttvideoengine;

import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class TextureRenderStrategy {
    private HashMap<Integer, TextureRenderStrategyInterface> strategyMap = new HashMap<>();

    public void didInitTextureRender(VideoSurface videoSurface) {
        Iterator<TextureRenderStrategyInterface> it = this.strategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().didInitTextureRender(videoSurface);
        }
    }

    public boolean getAsyncEffect(EffectConfig effectConfig) {
        Iterator<TextureRenderStrategyInterface> it = this.strategyMap.values().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            boolean zIsNeedAsyncEffect = it.next().isNeedAsyncEffect(effectConfig);
            if (zIsNeedAsyncEffect) {
                z3 = zIsNeedAsyncEffect;
            }
        }
        return z3;
    }

    public boolean isInitForEffect(int i7) {
        TextureRenderStrategyInterface textureRenderStrategyInterface = this.strategyMap.get(Integer.valueOf(i7));
        if (textureRenderStrategyInterface != null) {
            return textureRenderStrategyInterface.isInitEffect();
        }
        return false;
    }

    public boolean isPlaybackUseForEffect(int i7) {
        TextureRenderStrategyInterface textureRenderStrategyInterface = this.strategyMap.get(Integer.valueOf(i7));
        if (textureRenderStrategyInterface != null) {
            return textureRenderStrategyInterface.isPlaybackUse();
        }
        return false;
    }

    public void onRenderStart(float f5, VideoSurface videoSurface, boolean z3) {
        Iterator<TextureRenderStrategyInterface> it = this.strategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().onRenderStart(f5, videoSurface, z3);
        }
    }

    public void reset(VideoSurface videoSurface, boolean z3) {
        Iterator<TextureRenderStrategyInterface> it = this.strategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().reset(videoSurface, z3);
        }
    }

    public void setEffect(Bundle bundle, VideoSurface videoSurface) {
        int i7 = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
        TextureRenderStrategyInterface textureRenderStrategySharpen = this.strategyMap.get(Integer.valueOf(i7));
        if (textureRenderStrategySharpen == null && bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) == 21 && i7 == 1) {
            textureRenderStrategySharpen = new TextureRenderStrategySharpen();
            this.strategyMap.put(1, textureRenderStrategySharpen);
        }
        if (textureRenderStrategySharpen != null) {
            textureRenderStrategySharpen.setEffect(bundle, videoSurface);
        }
    }

    public void setIsInitForEffect(int i7, boolean z3) {
        TextureRenderStrategyInterface textureRenderStrategyInterface = this.strategyMap.get(Integer.valueOf(i7));
        if (textureRenderStrategyInterface != null) {
            textureRenderStrategyInterface.setIsInitEffect(z3);
        }
    }
}
